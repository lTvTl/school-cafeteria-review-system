import java.nio.file.*;
import java.nio.charset.StandardCharsets;
import java.util.*;
import javax.tools.*;
import com.sun.source.tree.*;
import com.sun.source.util.*;

/** 문서 생성에 필요한 Java 구문 트리와 원본 위치를 읽는다. 형식 검사는 수행하지 않는다. */
public class Inspect {
    static final List<Object> classes = new ArrayList<>();
    static SourcePositions positions;
    static CompilationUnitTree unit;
    static String source, file;
    static Map<String,Object> obj(Object... kv) {
        Map<String,Object> m = new LinkedHashMap<>();
        for(int i=0;i<kv.length;i+=2) m.put(kv[i].toString(),kv[i+1]);
        return m;
    }
    static long start(Tree t) { return positions.getStartPosition(unit,t); }
    static long end(Tree t) { return positions.getEndPosition(unit,t); }
    static String raw(Tree t) { if(t==null)return ""; long a=start(t),b=end(t); return a<0||b<a? t.toString():source.substring((int)a,(int)b); }
    static String json(Object o) {
        if(o==null)return "null";
        if(o instanceof Number || o instanceof Boolean)return o.toString();
        if(o instanceof Map){ List<String> s=new ArrayList<>(); ((Map<?,?>)o).forEach((k,v)->s.add(json(k)+":"+json(v))); return "{"+String.join(",",s)+"}"; }
        if(o instanceof Iterable){ List<String>s=new ArrayList<>();for(Object v:(Iterable<?>)o)s.add(json(v));return "["+String.join(",",s)+"]"; }
        StringBuilder s=new StringBuilder("\"");
        for(char c:o.toString().toCharArray()) { switch(c){case '"':s.append("\\\"");break;case '\\':s.append("\\\\");break;case '\n':s.append("\\n");break;case '\r':s.append("\\r");break;case '\t':s.append("\\t");break;default:if(c<32)s.append(String.format("\\u%04x",(int)c));else s.append(c);} }
        return s.append('"').toString();
    }
    static Map<String,Object> base(Tree t) { return obj("start",start(t),"end",end(t),"line",unit.getLineMap().getLineNumber(start(t))); }
    static void scanClass(ClassTree c,String parent) {
        String name=c.getSimpleName().toString(); boolean anonymous=name.isEmpty();
        if(anonymous) name="anonymous_"+unit.getLineMap().getLineNumber(start(c));
        String pkg=unit.getPackageName()==null?"":unit.getPackageName().toString();
        String full=parent.isEmpty()?pkg+"."+name:parent+"."+name;
        Map<String,Object> cl=base(c);
        List<Object> methods=new ArrayList<>(),fields=new ArrayList<>();
        List<String> imports=new ArrayList<>();unit.getImports().forEach(i->imports.add(i.getQualifiedIdentifier().toString()));
        cl.putAll(obj("name",name,"qualified",full,"package",pkg,"file",file,"kind",c.getKind().toString(),"modifiers",c.getModifiers().toString(),"extends",raw(c.getExtendsClause()),"implements",c.getImplementsClause().stream().map(Object::toString).toArray(),"imports",imports,"methods",methods,"fields",fields));
        // 배열도 JSON 목록으로 출력한다.
        cl.put("implements",new ArrayList<>(c.getImplementsClause().stream().map(Object::toString).toList()));
        cl.put("anonymous",anonymous);
        classes.add(cl);
        for(Tree t:c.getMembers()) {
            if(t instanceof ClassTree){scanClass((ClassTree)t,full);continue;}
            if(t instanceof VariableTree) {
                VariableTree v=(VariableTree)t;Map<String,Object> f=base(v);
                f.putAll(obj("name",v.getName().toString(),"type",raw(v.getType()),"modifiers",v.getModifiers().toString(),"initializer",raw(v.getInitializer())));fields.add(f);
                new TreeScanner<Void,Void>() { public Void visitClass(ClassTree n,Void p){scanClass(n,full);return null;} }.scan(v.getInitializer(),null);
            }
            if(!(t instanceof MethodTree))continue;
            MethodTree m=(MethodTree)t;Map<String,Object> method=base(m);
            List<Object> params=new ArrayList<>(),calls=new ArrayList<>(),returns=new ArrayList<>(),conditions=new ArrayList<>(),thrown=new ArrayList<>(),locals=new ArrayList<>();
            m.getParameters().forEach(p->params.add(obj("name",p.getName().toString(),"type",raw(p.getType()),"annotations",p.getModifiers().toString())));
            method.putAll(obj("name",m.getName().contentEquals("<init>")?name:m.getName().toString(),"constructor",m.getReturnType()==null,"returnType",raw(m.getReturnType()),"modifiers",m.getModifiers().toString(),"params",params,"throws",m.getThrows().stream().map(Object::toString).toList(),"body",raw(m.getBody()),"calls",calls,"returns",returns,"conditions",conditions,"thrown",thrown,"locals",locals,"signature",source.substring((int)start(m),(int)(m.getBody()==null?end(m):start(m.getBody()))).trim()));
            methods.add(method);
            new TreeScanner<Void,Void>() {
                public Void visitClass(ClassTree n,Void p){scanClass(n,full);return null;}
                public Void visitMethodInvocation(MethodInvocationTree n,Void p){calls.add(obj("select",n.getMethodSelect().toString(),"args",n.getArguments().stream().map(Inspect::raw).toList(),"line",unit.getLineMap().getLineNumber(start(n))));return super.visitMethodInvocation(n,p);}
                public Void visitNewClass(NewClassTree n,Void p){calls.add(obj("select","new "+n.getIdentifier(),"args",n.getArguments().stream().map(Inspect::raw).toList(),"line",unit.getLineMap().getLineNumber(start(n))));return super.visitNewClass(n,p);}
                public Void visitReturn(ReturnTree n,Void p){returns.add(raw(n.getExpression()));return super.visitReturn(n,p);}
                public Void visitIf(IfTree n,Void p){conditions.add(obj("condition",raw(n.getCondition()),"then",raw(n.getThenStatement()),"else",raw(n.getElseStatement())));return super.visitIf(n,p);}
                public Void visitThrow(ThrowTree n,Void p){thrown.add(raw(n.getExpression()));return super.visitThrow(n,p);}
                public Void visitVariable(VariableTree n,Void p){locals.add(obj("name",n.getName().toString(),"type",raw(n.getType())));return super.visitVariable(n,p);}
            }.scan(m.getBody(),null);
        }
    }
    /** 전달된 루트의 Java 파일을 구문 분석하여 지정한 JSON 파일에 기록한다. */
    public static void main(String[] args) throws Exception {
        Path root=Paths.get(args[0]).toAbsolutePath();List<Path> paths;
        try(var walk=Files.walk(root.resolve("src"))){paths=walk.filter(p->p.toString().endsWith(".java")).sorted().toList();}
        JavaCompiler compiler=ToolProvider.getSystemJavaCompiler();
        DiagnosticCollector<JavaFileObject> diagnostics=new DiagnosticCollector<>();
        try(StandardJavaFileManager manager=compiler.getStandardFileManager(diagnostics,null,StandardCharsets.UTF_8)) {
            JavacTask task=(JavacTask)compiler.getTask(null,manager,diagnostics,List.of("-proc:none","-encoding","UTF-8"),null,manager.getJavaFileObjectsFromPaths(paths));
            var units=task.parse();positions=Trees.instance(task).getSourcePositions();
            for(CompilationUnitTree u:units){unit=u;Path p=Paths.get(u.getSourceFile().toUri());file=root.relativize(p).toString().replace('\\','/');source=Files.readString(p);for(Tree t:u.getTypeDecls())if(t instanceof ClassTree)scanClass((ClassTree)t,"");}
        }
        List<Object> errors=new ArrayList<>();for(var d:diagnostics.getDiagnostics())if(d.getKind()==Diagnostic.Kind.ERROR)errors.add(obj("line",d.getLineNumber(),"message",d.getMessage(Locale.KOREAN)));
        Files.writeString(Paths.get(args[1]),json(obj("classes",classes,"errors",errors)),StandardCharsets.UTF_8);
        System.out.println("classes="+classes.size()+", parseErrors="+errors.size());
        if(!errors.isEmpty())System.exit(1);
    }
}
