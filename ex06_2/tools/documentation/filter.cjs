/* Doxygen 입력/소스 보기 공통 필터. 운영 코드는 수정하지 않는다. */
'use strict';
const fs=require('node:fs');
const file=process.argv[2];
if(!file)process.exit(1);
let s=fs.readFileSync(file,'utf8');
// Doxygen Java 파서는 익명 구현체의 Javadoc을 바깥 메서드에 잘못 연결한다.
// 해당 문서 주석만 일반 주석으로 제공하고 정확한 설명은 보충 HTML에 유지한다.
const rangeFile=require('node:path').join(__dirname,'anonymous-ranges.json');
if(fs.existsSync(rangeFile)){
 const normalized=file.replace(/\\/g,'/');
 for(const r of JSON.parse(fs.readFileSync(rangeFile,'utf8')).filter(r=>normalized.endsWith(r.file)).sort((a,b)=>b.start-a.start)){
  s=s.slice(0,r.start)+s.slice(r.start,r.end).replace(/\/\*\*/g,'/* ')+s.slice(r.end);
 }
}
s=s.replace(/\buser00\b/g,'[기본 계정값 비공개]');
if(/[/\\]test[/\\]/.test(file))s=s.replace(/"(?:\\.|[^"\\])*"/g,'"[비공개 테스트 값]"');
s=s.replace(/[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\.[A-Za-z]{2,}/g,'[이메일 비공개]');
s=s.replace(/jdbc:[^\s"'<>]+/gi,'[DB 연결정보 비공개]');
s=s.replace(/((?:password|userpw|secret|api[_-]?key|access[_-]?token)\s*[=:]\s*)["'][^"'\r\n]*["']/gi,'$1"[비공개]"');
s=s.replace(/((?:setPassword|setUserpw|setUsername|setUserid|setUserName)\s*\(\s*)"(?:\\.|[^"\\])*"/g,'$1"[비공개]"');
process.stdout.write(s);
