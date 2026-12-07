/* Java 외 소스의 역할, 화면 연결, SQL 스키마와 JS 선언을 문서화한다. */
'use strict';
module.exports=function({files,read,write,esc,slug,page,table,list,linkSource,searchIndex,stats}){
 const roles={
 'actual-menu.js':'관리자 실제 메뉴 수정 대화상자, 입력 검색 지연 처리, 선택 후보와 낙관적 경합 검사값 전송, CSRF 헤더 및 저장 실패 처리',
 'admin-status.js':'상태 API 주기 조회, 중복 요청 방지, 인증/통신 오류 표시, 최근 60초 메모리·세션 수 그래프',
 'daily-review.js':'끼니 탭 전환과 리뷰 삭제 확인',
 'home-menu.js':'식단 카드 접기/펼치기, 빠른 연속 클릭 및 동작 감소 환경 처리',
 'menu-category.js':'메뉴 팝업 열기·재사용, 출처와 발신 창 검사 후 통계 갱신, 북마크 CSRF 요청 및 성공 응답 반영',
 'menu-popup.js':'팝업 닫기·삭제 확인, 저장 후 부모 창 통계 갱신 알림',
 'reply.js':'댓글 목록·단건 조회·등록·수정·삭제 AJAX 및 작성 시각 표시',
 'star-rating.js':'별점 선택·호버·키보드·초기화 반영 및 리뷰 입력 검증',
 'web.xml':'DispatcherServlet, Spring 루트/보안 컨텍스트, 인코딩 필터, 보안 필터, SessionListener 및 멀티파트 크기 설정',
 'security-context.xml':'DB 회원 조회·BCrypt 인증, URL 인가, 관리자 권한 갱신 필터, 로그인·로그아웃·remember-me 설정',
 'servlet-context.xml':'Controller 스캔, JSP 뷰 리졸버, 정적 리소스, 표준 멀티파트 리졸버와 메서드 보안',
 'pom.xml':'WAR 빌드, Java 8 소스/타깃, 의존성 버전, JUnit·Surefire·JaCoCo 설정',
 'starRating.tag':'별점 표시·입력을 재사용하는 JSP 커스텀 태그'
 };
 const fnRoles={clearList:'메뉴 검색 후보 목록과 선택 상태를 비운다',save:'선택 메뉴 또는 입력 이름을 서버에 저장하고 화면을 갱신한다',drawChart:'최근 수집값의 경로와 축을 계산하여 그래프를 그린다',closeSegment:'통신 오류로 끊어진 그래프 구간의 경로를 마감한다',record:'최신 상태를 기록하고 시간 범위 밖 표본을 제거한다',unavailable:'연결 오류 상태를 표시하고 그래프에 빈 구간을 반영한다',refresh:'상태 요청의 중복 실행을 막고 응답/실패 후 다음 요청을 예약한다',message:'북마크 결과 또는 로그인 안내 메시지를 표시한다',finish:'북마크 요청 중 상태를 해제한다',failed:'북마크 실패 안내를 표시하고 버튼 상태를 복원한다',readSelection:'선택한 별점 라디오 값을 읽는다',paint:'선택/호버 별점에 맞춰 별 모양을 갱신한다',restore:'호버 점수를 지우고 선택된 별점을 표시한다',add:'댓글 데이터를 등록하고 성공/실패 콜백을 호출한다',getList:'게시글과 페이지로 댓글 개수·목록을 조회한다',remove:'댓글 삭제 요청과 작성자 데이터를 보낸다',update:'댓글 수정 JSON을 전송한다',get:'댓글 식별번호로 단건 데이터를 조회한다',displayTime:'같은 날의 시각 또는 날짜 표시 문자열을 만든다'};
 const functions=[];
 // 주석과 리터럴을 같은 길이 공백으로 바꾸어 비실행 코드의 선언을 집계하지 않는다.
 const mask=s=>s.replace(/\/\*[\s\S]*?\*\/|\/\/[^\r\n]*|"(?:\\.|[^"\\])*"|'(?:\\.|[^'\\])*'|`(?:\\.|[^`\\])*`/g,m=>m.replace(/[^\r\n]/g,' '));
 for(const file of files.filter(p=>/\.(js|jsp|tag)$/.test(p))){
  let s=read(file),code=mask(s);
  for(const match of code.matchAll(/\b(?:async\s+)?function\s+([A-Za-z_$][\w$]*)\s*\(([^)]*)\)\s*\{/g)){
   const opening=match.index+match[0].lastIndexOf('{');let depth=1,end=opening+1;
   for(;end<code.length&&depth;end++){if(code[end]==='{')depth++;else if(code[end]==='}')depth--;}
   const name=match[1],line=s.slice(0,match.index).split('\n').length;
   const signature=s.slice(match.index,opening).trim(),body=code.slice(opening,end);
   functions.push({file,name,line,signature,id:slug(file+'_'+name+'_'+line),brief:fnRoles[name]||`${name}의 화면 또는 테스트 보조 처리를 수행한다`,calls:[...body.matchAll(/\b([A-Za-z_$][\w$]*)\s*\(/g)].map(m=>m[1])});
  }
 }
 for(const f of functions)searchIndex.push({label:f.file+' '+f.signature+' '+f.brief,url:'javascript.html#'+f.id});
 page('javascript.html','JavaScript 및 JSP 함수', '<p>주석·문자열을 제외하고 명시적으로 이름을 가진 function 선언을 추출했다. 익명 이벤트 콜백, 화살표 함수, 동적 속성 호출은 원문과 이벤트 목록으로 확인한다. 호출 연결은 같은 파일의 이름 일치 후보이며 런타임 스코프·이벤트 실행 순서를 보장하지 않는다.</p>'+table(['선언·소스','역할','호출 후보','피호출 후보'],functions.map(f=>[`<span id="${f.id}"><code>${esc(f.signature)}</code></span><br>${linkSource(f.file,f.line)}`,esc(f.brief),list(functions.filter(t=>t.file===f.file&&f.calls.includes(t.name)&&t!==f).map(t=>`<a href="#${t.id}">${esc(t.name)}</a> (후보)`)),list(functions.filter(t=>t.file===f.file&&t.calls.includes(f.name)&&t!==f).map(t=>`<a href="#${t.id}">${esc(t.name)}</a> (후보)`))])));
 const rows=files.map(file=>{
  const name=file.split('/').pop();let role=roles[name]||'';
  if(!role)role=file.includes('/test/')?'테스트 실행·검증 소스':file.endsWith('.java')?'Java 클래스·인터페이스 선언 및 구현(클래스 상세 참조)':file.endsWith('.jsp')?'JSP 화면: 서버 모델과 태그·폼·스크립트를 이용해 HTML 렌더링':file.endsWith('.sql')?'Oracle 스키마·검증·시드 SQL(이번 작업에서는 실행하지 않음)':file.includes('/mapper/')?'MyBatis namespace, SQL statement, 컬럼 바인딩':file.endsWith('.css')?'화면 스타일·배치·상태 표시 규칙':'로깅 또는 프로젝트 설정';
  return [linkSource(file),esc(role)];
 });
 const events=files.filter(f=>/\.(js|jsp|tag)$/.test(f)).flatMap(file=>read(file).split(/\r?\n/).flatMap((line,i)=>/addEventListener|\$\.ajax|\$\.getJSON|\bxhr\.open|\bfetch\(|data-(?:status-url|url|summary-url|bookmark)/.test(line)?[{file,line:i+1,text:line.trim()}]:[]));
 const sql=files.filter(f=>f.endsWith('.sql')).map(file=>{const text=read(file).replace(/--[^\n]*/g,'');return {file,objects:[...new Set((text.match(/\b(?:tbl|seq|idx|uk|pk|ck)_[a-zA-Z_0-9]+\b/g)||[]))],operations:[...new Set((text.match(/\b(?:CREATE TABLE|CREATE SEQUENCE|CREATE UNIQUE INDEX|CREATE INDEX|ALTER TABLE|INSERT INTO|UPDATE|DELETE FROM|SELECT|MERGE INTO)\b/gi)||[]).map(x=>x.toUpperCase()))],constraints:[...text.matchAll(/\b(?:CHECK|UNIQUE|REFERENCES)\s*[^;\r\n]+/gi)].map(m=>m[0])};});
 const sec=read('src/main/webapp/WEB-INF/spring/security-context.xml');
 page('file-analysis.html','파일별 역할 및 설정',table(['파일','역할'],rows)+'<h2>이벤트 및 요청 위치</h2>'+table(['소스 위치','코드 근거'],events.map(e=>[linkSource(e.file,e.line),'<code>'+esc(e.text)+'</code>']))+'<h2>SQL 설치·검증 스크립트</h2>'+table(['파일','대상 객체','연산','명시 제약'],sql.map(s=>[linkSource(s.file),esc(s.objects.join(', ')),esc(s.operations.join(', ')),esc(s.constraints.join('; '))]))+'<h2>URL 인증·인가 설정</h2><pre>'+esc([...sec.matchAll(/<security:(?:intercept-url|form-login|logout|remember-me|custom-filter)[^>]*>/g)].map(m=>m[0]).join('\n'))+'</pre><p>일치하지 않는 URL의 실제 접근 허용은 필터 설정과 메서드 보안을 함께 판단해야 한다. 구현되어 있지 않은 sample/* Controller를 보안 규칙의 존재만으로 구현 기능으로 분류하지 않는다.</p>');
 write('docs/file-analysis.md','# 파일별 역할\n\n'+files.map(file=>'- '+file+': '+(roles[file.split('/').pop()]||'HTML 파일 분석 및 소스 참조')).join('\n')+'\n\n[파일·설정·SQL·이벤트 분석](doxygen/html/analysis/file-analysis.html)\n\n[JavaScript/JSP 함수](doxygen/html/analysis/javascript.html)\n');
 write('docs/function-reference.md',read('docs/function-reference.md')+'\n## JavaScript/JSP 명명 함수\n\n'+functions.map(f=>'- '+f.file+':'+f.line+' '+f.signature+' — '+f.brief).join('\n')+'\n\n익명 콜백·화살표 함수는 메서드 집계에 포함하지 않으며 소스·이벤트 연결 문서에서 분석한다.\n');
 stats.javascriptNamedFunctions=functions.length;
 return {javascriptNamedFunctions:functions.length,events:events.length,sqlFiles:sql.length};
};
