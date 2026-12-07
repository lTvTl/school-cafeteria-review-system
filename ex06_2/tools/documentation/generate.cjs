/* 로컬 소스만 사용하는 문서 생성기. 외부 패키지와 네트워크 요청을 사용하지 않는다. */
'use strict';
const fs = require('node:fs');
const path = require('node:path');
const crypto = require('node:crypto');
const cp = require('node:child_process');
const ROOT = path.resolve(__dirname, '../..');
process.chdir(ROOT);
const read = p => fs.readFileSync(p, 'utf8');
const write = (p, s) => { fs.mkdirSync(path.dirname(p), {recursive:true}); fs.writeFileSync(p,s,'utf8'); };
const hash = s => crypto.createHash('sha256').update(s).digest('hex');
const esc = s => String(s ?? '').replace(/[&<>"']/g,c=>({'&':'&amp;','<':'&lt;','>':'&gt;','"':'&quot;',"'":'&#39;'}[c]));
const unique = a => [...new Set(a)];
const slug = s => s.replace(/[^a-zA-Z0-9_-]/g,'_');
const run = (exe,args,options={}) => cp.spawnSync(exe,args,{cwd:ROOT,encoding:'utf8',windowsHide:true,maxBuffer:32*1024*1024,...options});
const excludedDirs = new Set(['.git','.idea','.vscode','.metadata','.agents','.codex','node_modules','target','build','dist','vendor','html','latex','doxygen']);
function walk(dir) { return fs.readdirSync(dir,{withFileTypes:true}).flatMap(e=>excludedDirs.has(e.name)?[]:e.isDirectory()?walk(`${dir}/${e.name}`):[`${dir}/${e.name}`]); }
const all = [...walk('src'),...walk('sql'),'pom.xml'];
const sensitive = p => /(?:root-context(?:-sample)?\.xml|(?:secret|credential|application|database|jdbc|mail)[^/]*\.(?:properties|ya?ml|xml|json)|\.env|\.(?:pem|key|p12|jks)$)/i.test(p);
const vendor = p => /resources\/(?:pages|less|data)\/|(?:jquery(?:\.min)?|sb-admin-2)\.js$/.test(p);
const files = all.filter(p=>/\.(java|jsp|tag|js|css|xml|sql|properties)$/.test(p)&&!sensitive(p)&&!vendor(p)).sort();
const mapperEvidence=new Map();
for(const file of files.filter(p=>/\/mapper\/.*\.xml$/.test(p))){
 const xml=read(file),namespace=xml.match(/<mapper\s+namespace="([^"]+)"/)?.[1];
 if(namespace)for(const match of xml.matchAll(/<(select|insert|update|delete)\b[^>]*\bid="([^"]+)"[^>]*>([\s\S]*?)<\/\1>/g))mapperEvidence.set(namespace+'.'+match[2],{file,operation:match[1],tables:unique((match[3].match(/\btbl_[A-Za-z_0-9]+\b/gi)||[]).map(x=>x.toLowerCase()))});
}
// 자바 문자열과 문자 리터럴을 보존하고 주석과 토큰 사이 공백만 제거한다.
function tokens(s) {
  const out=[]; const rx=/\/\*[\s\S]*?\*\/|\/\/[^\r\n]*|"(?:\\.|[^"\\])*"|'(?:\\.|[^'\\])*'|\s+|[A-Za-z_$\u0080-\uffff][\w$\u0080-\uffff]*|\d+(?:\.\d+)?|./g;
  for(const m of s.matchAll(rx)) if(!/^\s+$|^\/\*|^\/\//.test(m[0]))out.push(m[0]);
  return JSON.stringify(out);
}
function sanitize(s,p='') {
  s=s.replace(/\buser00\b/g,'[기본 계정값 비공개]');
  // 테스트 데이터는 실제 계정 여부를 판단하지 않고 모든 문자열 내용을 비공개 처리한다.
  if(p.includes('/test/')&&p.endsWith('.java')) s=s.replace(/"(?:\\.|[^"\\])*"/g,'"[비공개 테스트 값]"');
  if(p.includes('/test/')&&p.endsWith('.js')) s=s.replace(/(["'`])(?:\\.|(?!\1)[\s\S])*?\1/g,'"[비공개 테스트 값]"');
  if(p.endsWith('.sql')) s=s.replace(/'(?:''|[^'])*'/g,"'[문자열 값 생략]'");
  s=s.replace(/[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\.[A-Za-z]{2,}/g,'[이메일 비공개]');
  s=s.replace(/jdbc:[^\s"'<>]+/gi,'[DB 연결정보 비공개]');
  s=s.replace(/((?:password|userpw|secret|api[_-]?key|access[_-]?token)\s*[=:]\s*)["'][^"'\r\n]*["']/gi,'$1"[비공개]"');
  s=s.replace(/((?:setPassword|setUserpw|setUsername|setUserid|setUserName)\s*\(\s*)"(?:\\.|[^"\\])*"/g,'$1"[비공개]"');
  return s;
}
function inspect() {
  const r=run('java',['-Dfile.encoding=UTF-8','tools/documentation/Inspect.java','.', 'tools/documentation/analysis.local.json']);
  if(r.status!==0)throw new Error(r.stderr||r.stdout||String(r.error));
  return JSON.parse(read('tools/documentation/analysis.local.json'));
}
let analysis=inspect(), classes=analysis.classes;
let methods=[];
function index() {
  methods=[];
  for(const c of classes) {
    c.id=slug(c.qualified);c.test=c.file.includes('/test/');
    for(const m of c.methods){m.owner=c;m.key=`${c.qualified}.${m.name}(${m.params.map(p=>p.type).join(',')})`;m.id=slug(m.key);methods.push(m);}
  }
}
index();
const roleNames={ActualMenu:'실제 제공 메뉴 보정',Admin:'관리자 서버 상태',AdminMenuCategory:'수집 메뉴 카테고리 확정',Board:'게시판과 게시판 학식 리뷰',Bookmark:'메뉴 북마크',Category:'음식 카테고리',Common:'로그인·로그아웃 및 접근 거부 화면',ContentReport:'콘텐츠 신고와 원문 조회',DailyReview:'당일 끼니별 학식 리뷰',Home:'오늘·내일 식단과 메인 화면',Member:'회원가입·학생 메일 인증·회원 정보',MenuPopupReview:'메뉴 팝업 리뷰 변경',MenuReview:'음식별 별점과 리뷰',Menu:'음식 메뉴 조회',PreferredMenu:'관리자 선호 메뉴 조회',Reply:'게시판 댓글',Upload:'첨부파일 업로드·다운로드',UserManagement:'회원 권한과 작성 제한',SchoolMenuImport:'수집 식단의 데이터베이스 저장',SchoolMenuWeek:'학교 홈페이지 주간 식단 수집',SessionListener:'애플리케이션별 활성 세션 집계',AdminRoleRefreshFilter:'회수된 관리자 권한의 세션 무효화',CustomAccessDeniedHandler:'인가 실패 리다이렉트',CustomLoginSuccessHandler:'인증 성공 후 권한별 이동',CustomNoOpPasswordEncoder:'원문 비밀번호 인코더',CustomUserDetailsService:'DB 기반 인증 사용자 조회',CustomUser:'회원 정보를 포함하는 인증 사용자',Criteria:'페이지 번호·페이지 크기·검색 조건',PageDTO:'게시판 페이지 범위',AttachFileDTO:'업로드 결과',BoardAttachVO:'게시글 첨부파일',AuthVO:'회원 권한',BookmarkStatus:'북마크 변경 결과',DailyReviewPage:'당일 리뷰 페이지',DailyReviewSummary:'당일 리뷰 별점 집계',MenuReviewPage:'메뉴 리뷰 페이지',MenuReviewSummary:'메뉴 리뷰 별점 집계',MenuCategory:'메뉴 카테고리 코드',PendingMenuVO:'카테고리 미확정 메뉴',PreferredMenuVO:'선호 메뉴와 최근 제공일',ReplyPageDTO:'댓글 개수와 목록',Target:'신고 대상별 SQL 조회 범위',Writing:'작성 제한 종류별 DB 컬럼'};
function subject(c){let base=c.name.replace(/(?:Controller|ServiceImpl|Service|Mapper|VO|DTO)$/,'');return roleNames[c.name]||roleNames[base]||base;}
function classBrief(c){
  if(c.anonymous)return '테스트에서 외부 동작을 대체하는 익명 구현체';
  if(c.test)return `${subject(c).replace(/(?:Tests?|IT)$/,'')} 관련 동작을 검증하는 테스트 또는 테스트 보조 클래스`;
  const role=c.kind==='INTERFACE'?'계약을 선언하는 인터페이스':c.kind==='ENUM'?'값을 정의하는 열거형':/Controller$/.test(c.name)?'요청을 처리하는 컨트롤러':/Mapper$/.test(c.name)?'SQL을 연결하는 Mapper':/Service/.test(c.name)?'처리를 담당하는 서비스':/(?:VO|DTO|Page|Summary|Status)$/.test(c.name)?'데이터를 전달하는 객체':'기능을 담당하는 클래스';
  return `${subject(c)} ${role}`;
}
const meanings={menuId:'음식 메뉴 식별번호',menuName:'음식 메뉴 이름',category:'메뉴 카테고리 코드(MAIN, SIDE, DESSERT, DRINK, ETC)',avgRating:'리뷰에서 계산한 평균 별점',bookmarkCnt:'메뉴의 북마크 개수',bookmarked:'현재 사용자 북마크 여부',regDate:'등록 시각',regdate:'등록 시각',updateDate:'수정 시각',userid:'회원 식별 아이디',userName:'회원 표시 이름',username:'인증 사용자 이름',userpw:'회원 비밀번호 입력 또는 인코딩 값(문서에 값은 노출하지 않음)',password:'인증용 비밀번호(문서에 값은 노출하지 않음)',userpwConfirm:'새 비밀번호 재확인 입력',auth:'회원 권한 코드',authList:'회원 권한 목록',enabled:'계정 활성 상태',reviewId:'음식별 리뷰 식별번호',dailyReviewId:'당일 학식 리뷰 식별번호',review:'처리할 리뷰 데이터',score:'요청 별점(리뷰 서비스에서 1~5 검증)',starScore:'별점(1~5)',text:'입력 리뷰 본문',reviewText:'저장할 리뷰 본문',editable:'작성 당일 여부를 SQL로 계산한 수정 가능 표시',dietId:'식단 행 식별번호',serveDate:'식단 제공 날짜',mealTime:'끼니 코드(BREAKFAST 조식, LUNCH 중식; 조회 필터는 호출자 규약 참조)',plannedMenuId:'공지된 메뉴의 식별번호',actualMenuId:'실제로 제공된 메뉴 식별번호(null이면 공지 메뉴 사용)',isMatched:'공지 메뉴와 실제 메뉴 일치 표시(Y/N)',plannedMenuName:'공지 메뉴 이름',bookmarkId:'북마크 식별번호',bno:'게시글 식별번호',rno:'댓글 식별번호',title:'게시글 제목',content:'게시글 본문',writer:'게시글 작성자 아이디',writerName:'작성자 표시 이름',replyer:'댓글 작성자 아이디',replyerName:'댓글 작성자 표시 이름',replyDate:'댓글 작성 시각',replyCnt:'게시글 댓글 개수',attachList:'게시글 첨부파일 목록',uuid:'첨부파일 충돌 방지 식별자',fileName:'첨부파일 이름 또는 요청 파일 경로',uploadPath:'날짜별 업로드 하위 경로',fileType:'첨부파일 이미지 여부',image:'업로드 파일 이미지 여부',page:'요청 또는 응답 페이지 번호',pageNum:'페이지 번호',requestedPage:'사용자가 요청한 페이지 번호(서비스에서 유효 범위로 보정)',totalPages:'전체 페이지 수',amount:'페이지당 행 수 또는 댓글 수 증감량',total:'조회 대상 전체 행 수',startPage:'페이지 탐색 시작 번호',endPage:'페이지 탐색 마지막 번호',prev:'이전 페이지 묶음 존재 여부',next:'다음 페이지 묶음 존재 여부',cri:'페이징 및 검색 조건',type:'요청 유형 또는 검색 조건 코드',keyword:'검색어',start:'조회 시작 행 번호',end:'조회 마지막 행 번호',dayOffset:'DB 기준 오늘로부터의 날짜 차이(홈에서는 0과 1 사용)',model:'JSP 렌더링에 전달할 모델',principal:'현재 인증 주체',authentication:'현재 인증 상태',request:'현재 HTTP 요청',response:'현재 HTTP 응답',session:'인증 상태와 인증번호를 보관하는 HTTP 세션',rttr:'리다이렉트 일회성 메시지 전달 객체',flash:'리다이렉트 일회성 메시지 전달 객체',redirect:'리다이렉트 속성 전달 객체',locale:'요청 로캘',schoolEmail:'학생 인증 메일 수신 주소',inputCode:'사용자가 입력한 인증번호',savedCode:'세션에 보관한 인증번호',code:'변환 또는 확인할 코드',allowAdmin:'관리자에게 다른 작성자의 데이터 접근을 허용할지 여부',status:'응답 HTTP 상태',message:'오류 설명',mutation:'실행할 변경 작업',add:'북마크 추가 여부(false이면 삭제)',expected:'클라이언트가 알고 있는 현재 메뉴 번호(경합 검사)',selected:'선택한 기존 메뉴 번호(null이면 이름으로 조회·생성)',input:'실제 메뉴 이름 입력',query:'메뉴 검색어',q:'회원 검색어',search:'회원 아이디 또는 이름 검색어',actor:'관리 작업을 수행하는 사용자 아이디',admin:'관리자 권한 부여 여부',board:'게시글 데이터 또는 게시글 작성 제한 값',reply:'댓글 데이터 또는 댓글 작성 제한 값',role:'요청한 회원 권한',kind:'작성 제한 종류(BOARD, REPLY, REVIEW)',column:'작성 제한에 대응하는 DB 컬럼명',source:'주입받는 데이터 소스 또는 조회 SQL 조각',dataSource:'DB 연결을 제공하는 데이터 소스',db:'SQL을 실행하는 JDBC 도우미',jdbc:'SQL을 실행하는 JDBC 도우미',week:'날짜별 수집 식단 목록',today:'주간 식단 계산 기준 날짜',monday:'대상 주의 월요일',doc:'파싱할 학교 식단 HTML 문서',URL:'주간 식단 수집 대상 주소',refreshedDate:'마지막 갱신 시도 기준 날짜',nextFetch:'다음 수집을 허용하는 밀리초 시각',log:'처리 로그 기록기',logger:'처리 로그 기록기',label:'사용자에게 표시할 이름',lastServed:'가장 최근 식단 제공일',firstDay:'해당 주 최초 제공일',servings:'제공 날짜·끼니 요약',REASONS:'허용하는 신고 사유 목록',OPTIONS:'관리자가 확정할 수 있는 카테고리 목록',target:'신고 대상 종류',id:'대상 식별번호',reason:'선택한 신고 사유',detail:'기타 신고 사유 상세 입력',ownerColumn:'신고 대상 작성자 컬럼',reportableSource:'본인 작성물을 제외하는 신고 대상 SQL 조건',band:'평점 구간 필터',ratingBand:'평점 구간 필터',sort:'정렬 기준(recent, name, bookmarks)',size:'한 페이지 표시 개수',uploadFile:'업로드한 멀티파트 파일 배열',file:'검사할 파일',userAgent:'다운로드 파일명 인코딩 판단용 브라우저 정보',context:'세션 집계값을 보관할 서블릿 컨텍스트',event:'서블릿 컨텍스트 또는 세션 수명주기 이벤트',chain:'다음 보안·서블릿 필터 체인',accessException:'인가 실패 예외',rawPassword:'검증할 원문 비밀번호',encodedPassword:'저장된 비교 대상 비밀번호',authorities:'인증 사용자 권한 목록',serialVersionUID:'인증 사용자 직렬화 호환 식별값',reviewCount:'리뷰 전체 개수',summary:'별점 집계 결과',reviews:'리뷰 목록 또는 리뷰 데이터 접근 객체',ownReview:'현재 사용자가 해당 끼니에 작성한 리뷰',menus:'메뉴 데이터 접근 또는 처리 의존 객체',bookmarks:'북마크 데이터 접근 객체',users:'회원 권한 조회·변경 서비스',importer:'수집 식단 저장 서비스',UNIV_EMAIL_REGEX:'학교 메일 도메인(.ac.kr 또는 .edu) 검증 정규식'};
const actionNames={get:'단건 정보를 조회한다',read:'식별 조건으로 단건 정보를 조회한다',list:'조건에 맞는 목록을 조회한다',getList:'목록을 조회한다',getPage:'리뷰 목록과 통계를 페이지 단위로 조회한다',getSummary:'리뷰 별점 통계를 조회한다',register:'데이터를 등록한다',insert:'데이터를 저장한다',modify:'데이터를 수정한다',update:'데이터를 갱신한다',remove:'대상 데이터를 삭제한다',delete:'대상 데이터의 삭제 SQL을 실행한다',search:'이름으로 메뉴 후보를 검색한다',replace:'현재 메뉴 번호를 검사하고 실제 제공 메뉴를 교체한다',validate:'별점과 리뷰 본문을 검증하고 앞뒤 공백을 제거한다',requireMenu:'메뉴의 존재를 확인한다',owned:'대상 리뷰의 소유권과 관리자 허용 조건을 확인한다',authenticatedUser:'로그인 여부를 확인하고 사용자 아이디를 반환한다',currentUser:'로그인 사용자 아이디 또는 null을 반환한다',lock:'변경 경합을 막기 위해 부모 행을 잠근다',refresh:'관련 상태를 갱신한다',failure:'HTTP 상태를 포함하는 예외 객체를 생성한다',status:'현재 상태를 조회한다',getStatus:'메뉴의 현재 북마크 상태를 조회한다',getMyBookmarks:'현재 로그인 사용자의 북마크 목록을 조회한다',change:'전달된 변경 요청을 처리한다',score:'문자열 별점을 정수로 변환한다',getLabel:'표시 이름을 반환한다',getType:'카테고리 코드의 소문자 표기를 반환한다',fromType:'URL 카테고리 값을 정규화하여 열거값으로 변환한다',fromCode:'지원하는 카테고리 코드에 대응하는 열거값을 반환한다',getCategoryLabel:'카테고리 표시 이름을 반환한다',canWrite:'해당 회원의 작성 제한 여부를 DB에서 확인한다',isAdmin:'DB에 관리자 권한이 존재하는지 확인한다',save:'기존 끼니를 보존하면서 수집 식단과 메뉴를 저장한다',targetMonday:'기준일에 이틀을 더한 날짜가 속하는 주의 월요일을 구한다',fetchWeek:'학교 홈페이지에서 대상 주 식단 HTML을 수집한다',parse:'주간 식단 HTML의 날짜와 두 끼니를 검증하여 변환한다',sendSchoolEmailCode:'6자리 인증번호를 생성하여 학교 메일로 전송한다',verifySchoolEmailCode:'입력 인증번호와 저장된 인증번호를 비교한다',isIdDuplicate:'회원 아이디 중복 여부를 조회한다',loadUserByUsername:'아이디로 회원과 권한을 읽어 인증 객체로 변환한다',shouldNotFilter:'정적 리소스 요청의 필터 제외 여부를 반환한다',doFilterInternal:'회수된 관리자 권한을 검사하고 요청을 이어 처리한다',contextInitialized:'컨텍스트의 활성 세션 계수를 준비한다',sessionCreated:'새 세션을 활성 세션 집계에 반영한다',sessionDestroyed:'만료된 세션을 활성 세션 집계에서 제외한다',getActiveUserCnt:'현재 컨텍스트의 활성 세션 개수를 반환한다',counter:'컨텍스트에 보관된 원자적 세션 계수를 얻는다',contextDestroyed:'컨텍스트 종료 콜백을 처리한다',encode:'입력 원문 비밀번호를 문자열로 반환한다',matches:'원문과 저장된 비밀번호의 일치 여부를 비교한다',checkId:'아이디 사용 가능 여부를 조회한다',sendAuthMail:'학교 메일 도메인을 검사하고 인증번호 발송 결과를 반환한다',verifyAuthMail:'세션 인증번호를 확인하고 메일 인증 상태를 변경한다',signupPost:'가입 입력값과 메일 인증 상태를 검사하여 회원을 등록한다',mypage:'회원·북마크·작성 리뷰·게시글·댓글 목록을 조회한다',editMemberForm:'로그인 회원의 정보 수정 화면을 구성한다',updateMember:'이름과 선택적 새 비밀번호를 검증하여 수정한다',home:'서버 시각을 모델에 넣고 메인 경로로 리다이렉트한다',main:'식단을 갱신하고 오늘·내일 식단 및 끼니별 리뷰를 표시한다',signup:'회원가입 화면 이름을 반환한다',popup:'메뉴 팝업에 메뉴·리뷰·통계를 전달한다',summary:'메뉴 리뷰 요약 응답을 생성한다',write:'메뉴 리뷰 쓰기 경로를 팝업으로 연결한다',admin:'서버 상태를 관리자 화면 모델에 전달한다',confirm:'수집 메뉴의 카테고리를 확정한다',form:'신고할 대상과 신고 사유를 화면에 전달한다',submit:'신고 입력을 검증하고 중복을 처리하여 저장한다',original:'신고 원문 위치를 계산하거나 원문 화면을 구성한다',handle:'접근 거부 요청을 오류 화면으로 이동시킨다',onAuthenticationSuccess:'인증 성공 권한에 따라 리다이렉트한다',getFolder:'현재 날짜의 업로드 하위 경로를 만든다',checkImageType:'파일의 MIME 유형이 이미지인지 검사한다',getFile:'파일 내용을 바이트 응답으로 반환한다',downloadFile:'첨부파일 다운로드 응답을 생성한다',deleteFile:'요청한 첨부파일과 이미지 썸네일을 삭제한다',uploadAjaxPost:'업로드 파일과 썸네일을 저장하고 메타데이터를 반환한다',uploadFormPost:'폼에서 업로드한 파일을 저장한다',uploadForm:'일반 업로드 화면을 연결한다',uploadAjax:'비동기 업로드 화면을 연결한다',rejected:'거부된 북마크 요청을 HTTP 오류 응답으로 변환한다',failed:'북마크 처리 실패를 서버 오류 응답으로 변환한다',loginInput:'로그인 실패·로그아웃 안내 메시지를 구성한다',logoutGET:'로그아웃 확인 화면을 연결한다',logoutPost:'로그아웃 POST 처리 지점을 제공한다',accessDenied:'접근 거부 정보를 오류 모델에 전달한다'};
const specials={
 'MenuReviewServiceImpl.register':'로그인 사용자 기준 하루 한 건을 확인하고 리뷰와 메뉴 평균을 트랜잭션으로 저장한다',
 'MenuReviewServiceImpl.modify':'작성자와 당일 수정 가능 여부를 확인하고 리뷰 및 메뉴 평균을 갱신한다',
 'MenuReviewServiceImpl.remove':'작성자 또는 관리자 권한으로 리뷰를 논리 삭제하고 메뉴 평균을 갱신한다',
 'MenuReviewServiceImpl.refresh':'삭제되지 않은 리뷰를 기준으로 메뉴 평균 별점을 다시 저장한다',
 'DailyReviewServiceImpl.register':'끼니·별점·본문을 검사하여 해당 날짜·회원·끼니의 리뷰를 등록한다',
 'DailyReviewServiceImpl.modify':'작성자와 당일 조건을 확인하여 학식 리뷰를 수정한다',
 'DailyReviewServiceImpl.remove':'작성자 또는 관리자가 학식 리뷰를 삭제한다',
 'BookmarkServiceImpl.change':'메뉴 행을 잠그고 북마크를 멱등 변경한 후 실제 개수로 캐시를 갱신한다',
 'SchoolMenuWeek.refresh':'수집 성공 시 15분, 실패 시 1분 뒤 재시도하도록 식단 갱신을 제어한다',
 'AdminController.status':'JVM 메모리 사용률과 활성 세션 수로 관리자 상태 응답을 만든다',
 'UserManagementService.update':'관리자 자격과 자기 권한 해제 금지를 확인하고 회원 권한·작성 제한을 변경한다',
 'MemberServiceImpl.register':'비밀번호를 인코딩하고 회원과 ROLE_USER 권한을 한 트랜잭션으로 등록한다'
};
function meaning(p,c){
 if(p.name==='name'&&/ActualMenu/.test(c.name))return '사용자가 입력하거나 선택한 실제 제공 메뉴 이름';
 if(p.name==='reviewId'&&/DailyReview/.test(c.name))return '당일 끼니별 학식 리뷰 식별번호';
 if(c.name==='UserManagementService'&&['board','reply','review'].includes(p.name))return ({board:'게시글',reply:'댓글',review:'리뷰'}[p.name])+' 작성 제한 여부(true이면 차단)';
 if(c.name==='UserManagementController'&&['board','reply','review'].includes(p.name))return ({board:'게시글',reply:'댓글',review:'리뷰'}[p.name])+' 작성 제한 요청값';
 return meanings[p.name]||(/^star[1-5]$/.test(p.name)?`${p.name.slice(-1)}점 리뷰 개수`:p.type&&/(?:Mapper|Service)$/.test(p.type)?`${p.type} 처리 의존 객체`:`${p.name} ${c.test?'테스트 상태 또는 검증 입력':'처리 데이터'}(${p.type||'선언 참조'})`);
}
function attached(s,pos){const head=s.slice(0,pos);const match=head.match(/\/\*\*((?:(?!\/\*\*)[\s\S])*?)\*\/\s*$/);return match?{start:match.index,end:head.lastIndexOf('*/')+2,text:match[0].trimEnd()}:null;}
function methodBrief(c,m,old='') {
 const known=specials[`${c.name}.${m.name}`];if(known)return known+'.';
 if(m.constructor)return `${subject(c)} 객체의 초기 상태와 의존 객체를 설정한다.`;
 const prior=old.split('문서화 분석:')[0].match(/@brief\s+([^\r\n*]+)/);if(prior&&/[가-힣]/.test(prior[1]))return prior[1].trim();
 if(c.test&&/@Test\b/.test(m.modifiers))return `${m.name} 시나리오의 결과와 예외를 검증한다.`;
 if(actionNames[m.name])return `${subject(c)}: ${actionNames[m.name]}.`;
 const patterns=[[/^(?:getListBy|getListWith|findBy)/,'지정 조건에 맞는 목록을 조회한다'],[/^(?:getCount|getTotal|count|exists|check)/,'조건에 맞는 건수 또는 존재 여부를 조회한다'],[/^(?:insert|add)/,'데이터를 추가한다'],[/^(?:delete|remove)/,'대상 데이터를 삭제한다'],[/^(?:update|modify|refresh)/,'대상 데이터를 갱신한다'],[/^lock/,'조회 대상 행을 잠근다'],[/^(?:get|read|find|pending)/,'대상 정보를 조회한다'],[/^(?:setup|setUp|fixture|connect)/i,'테스트 실행에 필요한 상태와 의존 객체를 준비한다'],[/^(?:clear|cleanup|close)/i,'테스트 실행 후 상태 또는 자원을 정리한다']];
 const found=patterns.find(([rx])=>rx.test(m.name));return `${subject(c)}: ${m.name}에서 ${found?found[1]:'선언된 입력에 대한 처리 절차를 수행한다'}.`;
}
function methodDetails(c,m){
 const lines=[];
 const mapping=m.modifiers.match(/@(?:Get|Post|Put|Delete|Patch|Request)Mapping[\s\S]*?(?=\n@|\n(?:public|private|protected)|$)/);
 if(mapping)lines.push('Spring 요청 매핑: '+mapping[0].replace(/\s+/g,' ')+'.');
 const guard=m.modifiers.match(/@PreAuthorize\(([^\n]+)\)/);if(guard)lines.push('메서드 인가 조건: '+guard[1]+'.');
 if(/@Transactional/.test(m.modifiers))lines.push(/readOnly\s*=\s*true/.test(m.modifiers)?'읽기 전용 트랜잭션에서 실행한다.':'Spring 트랜잭션 경계에서 변경을 수행한다.');
 if(c.kind==='INTERFACE')lines.push(/Mapper$/.test(c.name)?`MyBatis namespace ${c.qualified}의 statement ${m.name}에 연결한다. XML 존재·일치 여부는 DB 매핑 문서에서 확인한다.`:'구현 클래스에서 실행할 서비스 계약이며, 구현별 검증과 예외는 해당 구현을 참조한다.');
 const sql=mapperEvidence.get(c.qualified+'.'+m.name);if(sql)lines.push(`확인된 XML: ${sql.file}. SQL 종류: ${sql.operation}; 참조 테이블: ${sql.tables.join(', ')||'직접 테이블 참조 없음'}.`);
 const invokes=unique(m.calls.map(x=>x.select).filter(x=>!/^log(?:ger)?\.|^new /.test(x)));
 if(invokes.length)lines.push('본문에서 호출하는 주요 처리: '+invokes.slice(0,8).join(', ')+(invokes.length>8?' 등.':'.'));
 if(m.conditions.length)lines.push(`조건 분기 ${m.conditions.length}개가 있으며 분기별 반환식과 예외는 메서드 상세 및 구현 소스를 참조한다.`);
 if(m.body.includes('SecurityContextHolder'))lines.push('현재 스레드의 Spring Security 인증 컨텍스트를 사용한다.');
 if(/\b(?:jdbc|db)\.(?:query|update|execute)/.test(m.body))lines.push('JdbcTemplate을 통해 SQL을 직접 실행한다. MyBatis Mapper를 거치지 않는다.');
 if(c.test)lines.push('테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.');
 if(!lines.length)lines.push(m.body.trim()==='{}'?'현재 구현 본문은 비어 있다.':'선언된 값을 사용하며 구현 소스의 반환·대입 절차를 따른다.');
 return lines.join(' ');
}
function returnText(c,m){
 if(m.constructor||m.returnType==='void')return '';
 if(c.test)return `${m.returnType} 형태의 테스트 보조 결과. 분기별 반환식은 구현 소스를 참조한다.`;
 if(m.name==='requireMenu')return '존재가 확인된 메뉴 객체. 메뉴가 없거나 식별번호가 유효하지 않으면 404 예외를 발생시킨다.';
 if(m.name==='owned')return '존재와 소유권 검사를 통과한 리뷰. 대상이 없으면 404, 허용되지 않은 작성자이면 403 예외를 발생시킨다.';
 if(m.name==='failure')return '전달받은 HTTP 상태와 메시지를 보관하는 ResponseStatusException 객체. 이 메서드 자체는 객체를 반환한다.';
 if(m.name==='getLabel')return '열거값 생성 시 저장한 한국어 표시 이름.';
 if(m.name==='getType')return '카테고리 이름을 Locale.ROOT 기준 소문자로 변환한 URL 코드.';
 if(m.name==='fromType')return '입력값을 정규화한 카테고리. null이면 MAIN을 사용하고 미지원 값은 예외로 거부한다.';
 if(m.name==='fromCode')return '코드와 이름이 일치하는 카테고리. null 또는 미지원 코드는 IllegalArgumentException으로 거부한다.';
 if(m.name==='sendSchoolEmailCode')return '메일로 발송한 6자리 인증번호 문자열. 컨트롤러가 세션에 저장한다.';
 if(m.name==='verifySchoolEmailCode')return '두 값이 null이 아니고 입력 앞뒤 공백을 제거한 값이 저장 코드와 같으면 true, 아니면 false.';
 if(m.name==='isIdDuplicate')return '해당 아이디의 DB 건수가 양수이면 true, 아니면 false.';
 if(m.name==='canWrite')return '회원이 존재하고 해당 작성 제한 컬럼이 N이면 true, 아니면 false.';
 if(m.name==='isAdmin')return '해당 회원의 ROLE_ADMIN 권한 행이 하나 이상이면 true, 아니면 false.';
 if(m.name==='getActiveUserCnt')return '해당 서블릿 컨텍스트에 현재 살아 있는 HTTP 세션 수. 실제 사람 수와 동일하지 않다.';
 if(m.name==='targetMonday')return '기준일에 이틀을 더한 날짜가 속한 주의 월요일.';
 if(m.name==='fetchWeek'||m.name==='parse')return '날짜를 키로 하고 해당 날짜의 조식·중식 메뉴 목록을 값으로 하는 주간 식단 맵.';
 if(m.name==='status'&&c.name==='AdminController')return 'serverStatus(NORMAL/BUSY), memoryUsage(퍼센트), activeUserCnt(활성 세션 수)를 담은 맵.';
 if(m.returnType==='BookmarkStatus')return '메뉴 번호, 현재 사용자 북마크 여부, DB에서 계산한 북마크 개수.';
 if(m.name==='validate')return '앞뒤 공백을 제거한 리뷰 본문. 유효하지 않은 입력은 정상 반환하지 않고 예외를 발생시킨다.';
 if(m.name==='currentUser')return '인증된 회원 아이디. 인증이 없거나 익명 사용자이면 null.';
 if(m.name==='authenticatedUser')return '인증된 회원 아이디. 미인증 요청은 예외로 거부한다.';
 if(m.name==='checkId'&&c.name==='MemberController')return '빈 입력은 empty, 중복 아이디는 duplicate, 사용 가능한 아이디는 available.';
 if(m.name==='getPage')return '조회 대상, 별점 집계, 보정한 페이지 번호 및 해당 페이지 리뷰 목록.';
 if(m.name==='getSummary')return '평균 별점, 리뷰 개수와 별점별 개수를 포함하는 집계 결과.';
 if(/^(?:modify|remove|update)/.test(m.name)&&m.returnType==='boolean')return '데이터 변경 성공 여부. 구현의 영향받은 행 수 또는 성공 조건이 충족되면 true, 아니면 false.';
 if(m.returnType==='boolean')return '본문의 비교·검사 조건을 만족하면 true, 만족하지 않으면 false.';
 if(/Mapper$/.test(c.name)&&/^(?:insert|update|delete|refresh|confirm)/.test(m.name)&&m.returnType==='int')return 'SQL 실행으로 영향받은 행 수(대상 조건에 맞는 행이 없으면 0).';
 if(/^List</.test(m.returnType))return '조건에 해당하는 데이터 목록. 조회 결과가 없을 때의 빈 목록 처리는 구현 및 SQL을 참조한다.';
 if(m.returnType==='String'&&c.name.endsWith('Controller')&&!/@ResponseBody/.test(m.modifiers))return '처리 결과의 JSP 뷰 이름 또는 redirect:로 시작하는 리다이렉트 경로. 조건별 경로는 아래 반환식을 참조한다.';
 if(m.returnType.startsWith('ResponseEntity'))return '처리 상태 코드와 응답 본문을 함께 담는 HTTP 응답.';
 if(m.returnType.endsWith('VO'))return '조회된 대상 데이터. 단건 Mapper 조회에서 대상 행이 없으면 null일 수 있다.';
 return `${meaning({name:m.name.replace(/^get/, '').replace(/^./,x=>x.toLowerCase()),type:m.returnType},c)} 결과. 구체적인 반환식은 메서드 상세에 기록한다.`;
}
function exceptions(m){
 const result=new Set(m.throws);
 for(const t of m.thrown){const n=t.match(/^new\s+([\w.]+)|^failure\(/);if(n){const type=n[1]||'ResponseStatusException';if(!new RegExp('catch\\s*\\(\\s*'+type+'\\b').test(m.body))result.add(type);}}
 return [...result];
}
function enrich() {
 for(const c of classes){
  const s=read(c.file);c.brief=classBrief(c);c.details=`패키지 ${c.package}. ${c.test?'테스트 소스':'운영 소스'}에 선언되어 있다. `+(c.extends?`상위 타입 ${c.extends}. `:'')+(c.implements.length?`구현 인터페이스: ${c.implements.join(', ')}. `:'')+(/@Data|@Getter|@Setter|@AllArgsConstructor/.test(c.modifiers)?'Lombok 생성 멤버는 소스에 명시된 메서드 집계에서 제외한다. ':'');
  for(const m of c.methods){m.old=attached(s,m.start)?.text||'';m.brief=methodBrief(c,m,m.old);m.details=sanitize(methodDetails(c,m),c.file);m.returnDescription=returnText(c,m);m.exceptions=exceptions(m);}
 }
 // 동일 클래스의 확정 가능한 직접 호출로 전파되는 예외를 보충한다.
 for(let pass=0;pass<classes.length;pass++){let changed=false;for(const c of classes)for(const m of c.methods)for(const call of m.calls.filter(x=>!x.select.includes('.'))){
  const targets=c.methods.filter(t=>t.name===call.select&&t.params.length===call.args.length);if(targets.length!==1)continue;
  for(const type of targets[0].exceptions){if(m.exceptions.includes(type)||new RegExp('catch\\s*\\([^)]*\\b(?:'+type+'|Exception|RuntimeException)\\b').test(m.body))continue;m.exceptions.push(type);changed=true;}
 }if(!changed)break;}
}
enrich();
const baselinePath='tools/documentation/baseline.json';
if(process.argv.includes('--annotate')||process.argv.includes('--refresh-comments')) {
 if(!fs.existsSync(baselinePath))write(baselinePath,JSON.stringify(Object.fromEntries(all.map(p=>[p,{sha256:hash(fs.readFileSync(p)),code:p.endsWith('.java')?hash(tokens(read(p))):null}])),null,2));
 const edits=new Map();let counts={classes:0,methods:0,fields:0};
 function add(file,node,lines,kind){
  const s=read(file);let old=attached(s,node.start);
  if(old?.text.includes('문서화 분석:')&&!process.argv.includes('--refresh-comments'))return;
  if(old?.text.includes('문서화 분석:'))old={...old,text:old.text.split('문서화 분석:')[0].replace(/\s*\*?\s*$/,'')+'\n */',refresh:true};
  const indent=s.slice(s.lastIndexOf('\n',node.start-1)+1,node.start).match(/^\s*/)[0].replace(/[\r\n]/g,'');
  const nl=s.includes('\r\n')?'\r\n':'\n';
  const docEscape=x=>x.replace(/(?<!\\)@(?=[A-Z])/g,'\\@').replace(/(?<!\\)#(?=[A-Za-z])/g,'\\#');
  const extra=['문서화 분석: 실제 선언과 본문을 기준으로 작성.',...lines].map(x=>docEscape(x).trimEnd());
  let edit;
  if(old){
    const existing=docEscape(old.text.replace(/@file\s+/g,'소스 파일: '));
    const filtered=extra.filter(x=>!(/^@(brief|param|return|throws)\b/.test(x)&&new RegExp('@'+x.split(/\s+/)[0].slice(1)+(x.startsWith('@param')?'\\s+'+x.split(/\s+/)[1]+'\\b':x.startsWith('@throws')?'\\s+'+x.split(/\s+/)[1]+'\\b':'\\b')).test(existing)));
    if(old.refresh)edit={at:old.start,end:old.end,text:existing.replace(/\s*\*\/$/,'')+nl+filtered.map(x=>indent+' * '+x).join(nl)+nl+indent+' */'};
    else edit={at:old.end-2,text:nl+filtered.map(x=>indent+' * '+x).join(nl)+nl+indent+' '};
  } else edit={at:node.start,text:'/**'+nl+extra.map(x=>indent+' * '+x).join(nl)+nl+indent+' */'+nl+indent};
  if(!edits.has(file))edits.set(file,[]);edits.get(file).push(edit);counts[kind]++;
 }
 for(const c of classes){
  if(!c.anonymous)add(c.file,c,[`@brief ${c.brief}`,`@details ${c.details}`,...unique(c.fields.map(f=>classes.find(x=>!x.test&&x.name===f.type)?.qualified).filter(Boolean)).map(x=>'@see '+x)],'classes');
  const fieldGroups=Object.values(c.fields.reduce((groups,f)=>{(groups[f.start]??=[]).push(f);return groups;},{}));
  for(const group of fieldGroups){const f=group[0];add(c.file,f,[`@brief ${group.map(x=>x.name+': '+meaning(x,c)).join('; ')}.`,...(f.modifiers.includes('final')?['@details 초기화 후 참조를 다시 대입하지 않는 멤버이다.']:[])],'fields');}
  for(const m of c.methods)add(c.file,m,[`@brief ${m.brief}`,`@details ${m.details}`,...m.params.map(p=>`@param ${p.name} ${meaning(p,c)}.`),...(m.returnDescription?['@return '+m.returnDescription]:[]),...m.exceptions.map(x=>`@throws ${x} 본문의 해당 예외 발생 조건 또는 호출한 처리에서 이 예외가 전파될 때.`)],'methods');
 }
 for(const [file,changes] of edits){let s=read(file);for(const e of changes.sort((a,b)=>b.at-a.at))s=s.slice(0,e.at)+e.text.replace(/[ \t]+(?=\r?$)/gm,'')+s.slice(e.end??e.at);if(hash(tokens(s))!==hash(tokens(read(file))))throw new Error('주석 외 변경: '+file);write(file,s);}
 if(process.argv.includes('--annotate')&&Object.values(counts).some(n=>n>0))write('tools/documentation/comment-counts.json',JSON.stringify(counts,null,2));
 console.log(JSON.stringify({comments:counts,changedJavaFiles:edits.size}));
 analysis=inspect();classes=analysis.classes;index();enrich();
}

// 이후 단계는 파일 읽기와 docs/Doxyfile 출력만 수행한다.
const named=classes.filter(c=>!c.anonymous),production=named.filter(c=>!c.test);
const byName=new Map();for(const c of named){if(!byName.has(c.name))byName.set(c.name,[]);byName.get(c.name).push(c);}
function resolveType(type,c){
 if(!type)return null;const simple=type.replace(/<.*>/g,'').replace(/\[\]/g,'').trim();
 const exact=named.find(x=>x.qualified===simple);if(exact)return exact;
 const candidates=byName.get(simple)||[];
 return candidates.find(x=>x.package===c.package)||candidates.find(x=>c.imports.includes(x.qualified))||candidates.find(x=>c.imports.includes(x.package+'.*'))||(candidates.length===1?candidates[0]:null);
}
const edges=[],unresolved=[];
for(const m of methods){
 const c=m.owner,vars=new Map([...c.fields,...m.params,...m.locals].map(x=>[x.name,x.type]));
 for(const call of m.calls){
  const select=call.select.replace(/^this\./,'');let owner=c,name=select,constructor=false;
  if(select.startsWith('new ')){owner=resolveType(select.slice(4),c);name=owner?.name;constructor=true;}
  else if(select.includes('.')){const i=select.lastIndexOf('.'),receiver=select.slice(0,i);name=select.slice(i+1);owner=resolveType(vars.get(receiver)||receiver,c);}
  if(!owner){unresolved.push({from:m.id,select:call.select,line:call.line,reason:'외부 타입·연쇄 호출·람다 수신 객체 또는 동적 대상 확인 불가'});continue;}
  let candidates=owner.methods.filter(x=>x.name===name&&x.params.length===call.args.length&&x.constructor===constructor);
  if(candidates.length>1){const typed=candidates.filter(x=>x.params.every((p,i)=>{const arg=call.args[i];const type=vars.get(arg)||(/^"/.test(arg)?'String':/^-?\d+$/.test(arg)?'int':null);return type&&p.type===type;}));if(typed.length===1)candidates=typed;}
  if(candidates.length===1)edges.push({from:m.id,to:candidates[0].id,line:call.line,kind:owner.kind==='INTERFACE'?'선언 대상 확인; 구현체는 DI/프록시로 결정':'정적 선언 대상 확인'});
  else unresolved.push({from:m.id,select:call.select,line:call.line,reason:candidates.length?'오버로드 대상 확정 불가':'상속·Lombok 생성·외부 메서드 또는 동적 대상 확인 불가'});
 }
}
const classEdges=[];
for(const c of named){
 for(const type of [c.extends,...c.implements].filter(Boolean)){const target=resolveType(type,c);classEdges.push({from:c.id,to:target?.id||slug(type),label:c.extends===type?'상속':'인터페이스 구현',external:!target,targetName:type});}
 for(const f of c.fields){for(const name of unique(f.type.match(/[A-Za-z_$][\w$]*/g)||[])){const target=resolveType(name,c);if(target&&target.id!==c.id)classEdges.push({from:c.id,to:target.id,label:/Autowired|Inject/.test(f.modifiers)?'의존성 주입':c.methods.some(m=>m.constructor&&m.params.some(p=>p.type===f.type))?'생성자 전달':'멤버 연관',field:f.name});}}
}
for(const e of edges){const a=methods.find(m=>m.id===e.from)?.owner,b=methods.find(m=>m.id===e.to)?.owner;if(a&&b&&a!==b&&!classEdges.some(x=>x.from===a.id&&x.to===b.id))classEdges.push({from:a.id,to:b.id,label:'메서드 호출'});}
const attrs=s=>Object.fromEntries([...s.matchAll(/([\w:-]+)\s*=\s*"([^"]*)"/g)].map(m=>[m[1],m[2]]));
const mapperSql=[],resultMaps=[];
for(const file of files.filter(p=>/resources\/org\/zerock\/mapper\/.*\.xml$/.test(p))){
 const xml=read(file),namespace=xml.match(/<mapper\s+namespace="([^"]+)"/)[1];
 const fragments=Object.fromEntries([...xml.matchAll(/<sql\s+id="([^"]+)"[^>]*>([\s\S]*?)<\/sql>/g)].map(m=>[m[1],m[2]]));
 for(const match of xml.matchAll(/<(select|insert|update|delete)\b([^>]*)>([\s\S]*?)<\/\1>/g)){
  const a=attrs(match[2]);let sql=match[3].replace(/<include\s+refid="([^"]+)"\s*\/>/g,(s,id)=>fragments[id]||s);
  const target=methods.find(m=>m.owner.qualified===namespace&&m.name===a.id);
  mapperSql.push({file,namespace,id:a.id,operation:match[1],sql,tables:unique((sql.match(/\btbl_[A-Za-z_0-9]+\b/gi)||[]).map(x=>x.toLowerCase())),method:target?.id||null,params:unique([...sql.matchAll(/[#\$]\{([^},]+)/g)].map(m=>m[1]))});
 }
 for(const match of xml.matchAll(/<resultMap\b([^>]*)>([\s\S]*?)<\/resultMap>/g)){const a=attrs(match[1]);resultMaps.push({file,...a,columns:[...match[2].matchAll(/<(?:id|result)\b([^>]*)\/?\s*>/g)].map(m=>attrs(m[1]))});}
}
function mappings(mod){const result=[];for(const match of mod.matchAll(/@(Get|Post|Put|Delete|Patch|Request)Mapping\(([^\n]*)\)/g)){
 const a=match[2],v=a.match(/(?:value|path)\s*=\s*(\{[^}]*\}|"(?:\\.|[^"\\])*")/)?.[1]||a.match(/^(\{[^}]*\}|"(?:\\.|[^"\\])*")/)?.[1]||'""';
 for(const p of v.matchAll(/"([^"]*)"/g))result.push({verb:match[1]==='Request'?(a.match(/RequestMethod\.(\w+)/)?.[1]||'제한 없음'):match[1].toUpperCase(),path:p[1]});}return result;}
const routes=[];
for(const c of production.filter(x=>/Controller$/.test(x.name))){const bases=mappings(c.modifiers);for(const m of c.methods)for(const route of mappings(m.modifiers))for(const base of bases.length?bases:[{path:''}]){
 routes.push({...route,path:(base.path.replace(/\/\*$/,'')+'/'+route.path).replace(/\/+/g,'/'),method:m.id,controller:c.name,guard:(c.modifiers+'\n'+m.modifiers).match(/@PreAuthorize\([^\n]+/g)?.join(' / ')||'메서드 명시 인가 없음; URL 보안 설정 참조',views:unique(m.returns.filter(x=>/^"[^"\n]+"$/.test(x)).map(x=>x.slice(1,-1)).filter(x=>fs.existsSync('src/main/webapp/WEB-INF/views/'+x+'.jsp')))});
}}
const frontend=[];
for(const file of files.filter(x=>/\.(jsp|js|tag)$/.test(x))){const s=read(file);for(const match of s.matchAll(/(?:action|href|url|src)\s*[:=]\s*['"]([^'"\n]+)['"]|\bfetch\(\s*['"]([^'"\n]+)['"]/g)){
 const raw=match[1]||match[2];if(/^(?:https?:|#|javascript:)/.test(raw))continue;
 const literal=raw.replace(/\$\{(?:pageContext\.request\.contextPath|contextPath)\}/g,'').split('?')[0];
 const matched=routes.filter(r=>{try{return new RegExp('^'+r.path.replace(/[.*+?^$()|[\]\\]/g,'\\$&').replace(/\{[^}]+\}/g,'[^/]+')+'/?$').test(literal);}catch{return false;}});
 frontend.push({file,line:s.slice(0,match.index).split('\n').length,request:raw,methods:unique(matched.map(r=>r.method)),certainty:matched.length?'경로 형태 일치; HTTP 메서드와 실행 분기는 원문 확인':'동적 경로·정적 자원·외부/미구현 경로로 자동 확정 불가'});
}}
const directSql=methods.filter(m=>/\b(?:JdbcTemplate|jdbc|db)\b/.test(m.owner.fields.map(f=>f.type+' '+f.name).join(' '))&&/\btbl_/i.test(m.body)).map(m=>({method:m.id,file:m.owner.file,tables:unique((m.body.match(/\btbl_[A-Za-z_0-9]+\b/gi)||[]).map(x=>x.toLowerCase()))}));
const todo=[];for(const p of files){for(const [i,line] of read(p).split(/\r?\n/).entries())if(/\bTODO\b|\bFIXME\b|@todo\b/i.test(line)&&!/문서화 분석/.test(line))todo.push({file:p,line:i+1,text:line.trim()});}
const bugs=[
 {title:'게시글 수정 인가가 저장된 작성자 대신 요청 writer를 비교함',file:'src/main/java/org/zerock/controller/BoardController.java',method:'modify',detail:'@PreAuthorize는 #board.writer를 비교하고 BoardMapper.update는 bno 조건만 사용한다. 요청 writer를 인증 이름으로 지정하면 다른 bno의 수정이 차단되지 않는 구조다. 실행 검증은 수행하지 않았으며 코드는 수정하지 않았다.'},
 {title:'메일 인증번호와 수신 주소를 로그에 기록함',file:'src/main/java/org/zerock/service/MemberServiceImpl.java',method:'sendSchoolEmailCode',detail:'실제 구현이 생성한 인증번호와 이메일 주소를 info 로그에 출력한다. 문서에는 런타임 값이 없으며 로그를 수집하지 않았다. 코드는 수정하지 않았다.'},
 {title:'존재하지 않는 댓글 삭제 시 null 역참조',file:'src/main/java/org/zerock/service/ReplyServiceImpl.java',method:'remove',detail:'mapper.read(rno)의 null 여부 확인 없이 vo.getBno()를 호출한다. 존재하지 않는 댓글 번호이면 NullPointerException이 발생할 수 있는 분기가 확인된다. 코드는 수정하지 않았다.'}
];
const packages=unique(named.map(c=>c.package)).sort();
const counts=fs.existsSync('tools/documentation/comment-counts.json')?JSON.parse(read('tools/documentation/comment-counts.json')):{};
const stats={sourceFiles:files.length,javaFiles:unique(classes.map(c=>c.file)).length,packages:packages.length,classes:named.filter(c=>c.kind==='CLASS').length,interfaces:named.filter(c=>c.kind==='INTERFACE').length,enums:named.filter(c=>c.kind==='ENUM').length,anonymousClasses:classes.filter(c=>c.anonymous).length,methods:methods.filter(m=>!m.constructor).length,constructors:methods.filter(m=>m.constructor).length,fields:classes.reduce((n,c)=>n+c.fields.length,0),comments:counts,mapperStatements:mapperSql.length,routes:routes.length,staticCallEdges:edges.length,unresolvedCalls:unresolved.length};
const baseline=fs.existsSync(baselinePath)?JSON.parse(read(baselinePath)):{};
const mismatches=[];for(const [p,b]of Object.entries(baseline))if(fs.existsSync(p)&&(b.code?hash(tokens(read(p)))!==b.code:hash(fs.readFileSync(p))!==b.sha256))mismatches.push(p);
if(mismatches.length)throw new Error('기존 실행 코드 또는 비Java 소스 변경: '+mismatches.join(','));
const paramErrors=[];
write('tools/documentation/anonymous-ranges.json',JSON.stringify(classes.filter(c=>c.anonymous).map(c=>({file:c.file,start:c.start,end:c.end})),null,2));
for(const m of methods){const doc=attached(read(m.owner.file),m.start)?.text||'';const names=[...doc.matchAll(/@param\s+(\w+)/g)].map(x=>x[1]);if(names.length!==m.params.length||unique(names).length!==names.length||m.params.some(p=>!names.includes(p.name)))paramErrors.push(m.key);if((m.constructor||m.returnType==='void')&&/@return\b/.test(doc))paramErrors.push(m.key+' void @return');}
write('docs/documentation-metrics.json',JSON.stringify({stats,validation:{javaParseErrors:analysis.errors,codeMismatches:mismatches,paramErrors},scope:{included:files,excluded:all.filter(p=>!files.includes(p))}},null,2));

// Graphviz를 사용할 수 없으면 동일 노드·간선 자료로 SVG를 생성한다.
const dotVersion=run('dot',['-V']);const hasDot=dotVersion.status===0;
const doxyVersion=run('doxygen',['--version']);const hasDoxygen=doxyVersion.status===0;
const graphFiles=[];
function diagram(name,title,nodes,links,uml=false){
 if(uml){const id=nodes[0].id;links=classEdges.filter(e=>e.from===id||e.to===id);for(const other of unique(links.flatMap(e=>[e.from,e.to])).filter(x=>x!==id)){const c=named.find(c=>c.id===other);nodes.push({id:other,label:c?c.qualified:links.find(e=>e.to===other)?.targetName||other});}}
 const base='docs/diagrams/'+name;const ids=new Set(nodes.map(n=>n.id));links=links.filter(e=>ids.has(e.from)&&ids.has(e.to));
 const q=s=>JSON.stringify(String(s));
 let dot='digraph G { graph [rankdir=LR, bgcolor="white", overlap=false]; node [shape=box, fontname="Malgun Gothic", fontsize=11]; edge [fontname="Malgun Gothic", fontsize=9];\n';
 for(const n of nodes)dot+=q(n.id)+' [label='+q(n.label)+'];\n';
 for(const e of links)dot+=`${q(e.from)} -> ${q(e.to)} [label=${q(e.label||'호출')}${e.label?.includes('상속')||e.label?.includes('구현')?',arrowhead=empty':''}];\n`;
 dot+='}\n';const unchanged=fs.existsSync(base+'.dot')&&read(base+'.dot')===dot&&fs.existsSync(base+'.svg');write(base+'.dot',dot);
 let ok=unchanged;if(!ok&&hasDot){const r=run('dot',['-Tsvg',base+'.dot','-o',base+'.svg'],{timeout:45000});ok=r.status===0;}
 if(!ok){const w=1100,h=Math.max(240,nodes.length*92+60);let svg=`<svg xmlns="http://www.w3.org/2000/svg" width="${w}" height="${h}" viewBox="0 0 ${w} ${h}"><title>${esc(title)}</title><style>text{font-family:sans-serif;font-size:12px}</style>`;
 nodes.forEach((n,i)=>{svg+=`<rect x="20" y="${i*92+20}" width="680" height="78" fill="#eef6ff" stroke="#244b75"/><text x="30" y="${i*92+45}">${esc(n.label.split('\n')[0])}</text>`;});
 links.forEach((e,i)=>{const a=nodes.findIndex(n=>n.id===e.from)*92+60,b=nodes.findIndex(n=>n.id===e.to)*92+60;svg+=`<path d="M700 ${a} H${750+i%15*15} V${b} H700" fill="none" stroke="#7d8fa7"/><text x="710" y="${a-8}">${esc(e.label||'호출')}</text>`;});svg+='</svg>';write(base+'.svg',svg);}
 graphFiles.push({name,title,file:base+'.svg',nodes:nodes.length,edges:links.length});return name+'.svg';
}
const prodIds=new Set(production.map(c=>c.id));
const productionEdges=classEdges.filter(e=>prodIds.has(e.from)&&prodIds.has(e.to));
diagram('system','전체 시스템 구조',[
 {id:'browser',label:'브라우저\nJSP · JavaScript'}, {id:'security',label:'Spring Security\n인증 · URL/메서드 인가'},
 {id:'controller',label:'Spring MVC Controller\n요청 바인딩 · 응답'}, {id:'service',label:'Service\n검증 · 트랜잭션'},
 {id:'mapper',label:'MyBatis Mapper\n인터페이스 + XML'}, {id:'jdbc',label:'JdbcTemplate\n직접 SQL'},
 {id:'database',label:'Oracle\n프로젝트 SQL의 tbl_* 테이블'}, {id:'jsp',label:'JSP / JSON\n모델과 처리 결과'},
 {id:'school',label:'학교 홈페이지\nSchoolMenuWeek의 Jsoup 요청'}, {id:'storage',label:'서버 파일시스템\n첨부파일·썸네일'}
], [{from:'browser',to:'security',label:'HTTP 요청'}, {from:'security',to:'controller',label:'필터 통과'}, {from:'controller',to:'service',label:'주입 객체 호출'}, {from:'service',to:'mapper',label:'Mapper 호출'}, {from:'controller',to:'mapper',label:'관리자 분류·선호 메뉴 직접 호출'}, {from:'service',to:'jdbc',label:'식단·권한 SQL'}, {from:'controller',to:'jdbc',label:'신고 SQL'}, {from:'mapper',to:'database',label:'XML SQL'}, {from:'jdbc',to:'database',label:'SQL'}, {from:'controller',to:'jsp',label:'뷰 이름 / 응답 반환'}, {from:'jsp',to:'browser',label:'화면 / JSON'}, {from:'service',to:'school',label:'주간 식단 수집'}, {from:'controller',to:'storage',label:'파일 저장·읽기·삭제'}]);
const packageEdges=unique(productionEdges.map(e=>{const a=named.find(c=>c.id===e.from).package,b=named.find(c=>c.id===e.to).package;return a===b?'':a+'|'+b;}).filter(Boolean)).map(s=>{const [from,to]=s.split('|');return {from,to,label:'사용'};});
diagram('packages','패키지 구조',packages.map(p=>({id:p,label:p})),packageEdges);
const visibility=(mod,c)=>/\bpublic\b/.test(mod)||c.kind==='INTERFACE'?'+':/\bprivate\b/.test(mod)?'-':/\bprotected\b/.test(mod)?'#':'~';
for(const c of named){diagram('uml-'+c.id, c.name+' UML', [{id:c.id,label:[c.package,(c.kind==='INTERFACE'?'«interface» ':c.kind==='ENUM'?'«enum» ':'')+c.name,...c.fields.map(f=>`${visibility(f.modifiers,c)} ${f.name}: ${f.type}${/\bstatic\b/.test(f.modifiers)?' {static}':''}`),...c.methods.map(m=>`${visibility(m.modifiers,c)} ${m.name}(${m.params.map(p=>p.name+': '+p.type).join(', ')}): ${m.returnType||'생성자'}${/\bstatic\b/.test(m.modifiers)?' {static}':''}`)].join('\n')}],[],true);}
const hierarchy=classEdges.filter(e=>/상속|인터페이스 구현/.test(e.label));
const hierarchyNodes=unique(hierarchy.flatMap(e=>[e.from,e.to])).map(id=>({id,label:named.find(c=>c.id===id)?.qualified||hierarchy.find(e=>e.to===id)?.targetName||id}));
diagram('inheritance','상속 및 인터페이스 구현',hierarchyNodes,hierarchy);
diagram('collaboration','클래스 협력',production.map(c=>({id:c.id,label:c.name})),productionEdges);
const fileEdges=productionEdges.map(e=>({from:named.find(c=>c.id===e.from).file,to:named.find(c=>c.id===e.to).file,label:e.label}));
for(const s of mapperSql){const m=methods.find(m=>m.id===s.method);if(m)fileEdges.push({from:m.owner.file,to:s.file,label:s.id});}
for(const r of routes)for(const v of r.views)fileEdges.push({from:methods.find(m=>m.id===r.method).owner.file,to:'src/main/webapp/WEB-INF/views/'+v+'.jsp',label:'뷰 반환'});
diagram('files','파일 의존',unique(fileEdges.flatMap(e=>[e.from,e.to])).map(f=>({id:f,label:f})),fileEdges);
const dirEdges=unique(fileEdges.map(e=>path.posix.dirname(e.from)+'|'+path.posix.dirname(e.to))).map(x=>{const [from,to]=x.split('|');return {from,to,label:'파일 참조'};}).filter(e=>e.from!==e.to);
diagram('directories','디렉터리 의존',unique(dirEdges.flatMap(e=>[e.from,e.to])).map(f=>({id:f,label:f})),dirEdges);
const focus=methods.find(m=>m.key==='org.zerock.service.MenuReviewServiceImpl.register(Long,Integer,String)');
 const focusIds=focus?[focus.id,...edges.filter(e=>e.from===focus.id).map(e=>e.to)]:[];
diagram('calls','함수 호출 관계(리뷰 등록)',unique(focusIds).map(id=>({id,label:methods.find(m=>m.id===id).key})),edges.filter(e=>e.from===focus?.id).map(e=>({...e,label:e.kind})));
const callerFocus=methods.find(m=>m.key==='org.zerock.service.MenuReviewService.register(Long,Integer,String)');
diagram('callers','함수 피호출 관계(리뷰 등록 인터페이스)',unique([callerFocus?.id,...edges.filter(e=>e.to===callerFocus?.id).map(e=>e.from)].filter(Boolean)).map(id=>({id,label:methods.find(m=>m.id===id).key})),edges.filter(e=>e.to===callerFocus?.id).map(e=>({...e,label:'호출자 → 인터페이스 선언'})));
const supplemental='docs/doxygen/html/analysis';fs.mkdirSync(supplemental,{recursive:true});
for(const graph of graphFiles)fs.copyFileSync(graph.file,supplemental+'/'+path.basename(graph.file));
function linkMethod(id){const m=methods.find(x=>x.id===id);return m?`<a href="class-${m.owner.id}.html#${m.id}">${esc(m.key)}</a>`:esc(id);}
function linkSource(file,line=1){return `<a href="source-${slug(file)}.html#L${line}">${esc(file)}:${line}</a>`;}
const nav=`<nav><a class="brand" href="index.html">학교식당 리뷰 시스템</a><input id="search" placeholder="클래스·메서드·변수·파일 검색" aria-label="문서 검색"><div id="results"></div><details open><summary>프로젝트</summary><a href="index.html">프로젝트 개요</a><a href="features.html">기능 및 요청 흐름</a><a href="packages.html">패키지 목록</a><a href="classes.html">클래스 목록</a><a href="hierarchy.html">클래스 계층 구조</a><a href="members.html">클래스 멤버</a><a href="files.html">파일 목록</a><a href="methods.html">메서드 목록</a><a href="database.html">데이터베이스 매핑</a><a href="routes.html">요청·화면 연결</a><a href="graphs.html">관계 다이어그램</a><a href="todos.html">TODO 목록</a><a href="bugs.html">BUG 목록</a><a href="report.html">검증 보고서</a><a href="../index.html">Doxygen 진입점</a></details></nav>`;
const style=`:root{font-family:system-ui,'Malgun Gothic',sans-serif;color:#203148;background:#f5f7fb}body{margin:0}nav{position:fixed;inset:0 auto 0 0;width:270px;overflow:auto;background:#142b45;color:white;padding:22px;box-sizing:border-box}nav a{display:block;color:#dcecff;padding:6px 0;text-decoration:none}nav .brand{font-size:21px;font-weight:700;margin-bottom:18px}nav input{box-sizing:border-box;width:100%;padding:10px;border:0;border-radius:5px;margin-bottom:15px}nav summary{padding:12px 0}main{margin-left:270px;padding:36px;max-width:1400px}h1{font-size:29px}h2{margin-top:32px}a{color:#135d9c}pre{white-space:pre-wrap;overflow-wrap:anywhere;background:#edf1f7;padding:16px;border-radius:6px}code{font-family:Consolas,monospace}table{border-collapse:collapse;width:100%;background:white}td,th{border:1px solid #dce2ec;padding:9px;text-align:left;vertical-align:top;overflow-wrap:anywhere}article,.card{background:white;padding:22px;margin:18px 0;border:1px solid #dce2ec;border-radius:8px}img{max-width:100%;height:auto}.note{padding:15px;background:#e2edf9;border-left:4px solid #135d9c}.source-line{display:block;scroll-margin-top:20px}.source-line:target{background:#fff0af}.line-number{display:inline-block;width:55px;color:#65758c}.muted{color:#64748b}.badge{background:#d7e7f6;padding:3px 8px;border-radius:5px}details{margin:12px 0}#results a{font-size:12px;border-bottom:1px solid #35526f}@media(max-width:850px){nav{position:relative;width:auto;max-height:320px}main{margin-left:0;padding:18px}}`;
write(supplemental+'/style.css',style);
write(supplemental+'/search.js',`'use strict';const input=document.getElementById('search'),box=document.getElementById('results');input.addEventListener('input',()=>{const q=input.value.trim().toLocaleLowerCase();box.replaceChildren();if(!q)return;for(const item of window.DOC_SEARCH.filter(x=>x.label.toLocaleLowerCase().includes(q)).slice(0,60)){const a=document.createElement('a');a.href=item.url;a.textContent=item.label;box.appendChild(a);}});`);
const searchIndex=[];
function page(name,title,body){
 const navigation=nav.replace('<a href="files.html">파일 목록</a>','<a href="files.html">파일 목록</a><a href="file-analysis.html">파일별 역할·설정</a><a href="javascript.html">JavaScript/JSP 함수</a>');
 write(supplemental+'/'+name,`<!doctype html><html lang="ko"><head><meta charset="utf-8"><meta name="viewport" content="width=device-width,initial-scale=1"><title>${esc(title)} · 학교식당 리뷰 시스템</title><link rel="stylesheet" href="style.css"></head><body>${navigation}<main><h1>${esc(title)}</h1>${body}</main><script src="search-index.js"></script><script src="search.js"></script></body></html>`);
}
const table=(heads,rows)=>'<table><thead><tr>'+heads.map(h=>'<th>'+esc(h)+'</th>').join('')+'</tr></thead><tbody>'+rows.map(row=>'<tr>'+row.map(v=>'<td>'+v+'</td>').join('')+'</tr>').join('')+'</tbody></table>';
const list=items=>'<ul>'+items.map(x=>'<li>'+x+'</li>').join('')+'</ul>';
function smallGraph(m,incoming){const ee=edges.filter(e=>incoming?e.to===m.id:e.from===m.id);const ids=unique([m.id,...ee.map(e=>incoming?e.from:e.to)]);const h=Math.max(100,ids.length*44+20);return `<svg role="img" aria-label="${incoming?'피호출':'호출'} 관계" xmlns="http://www.w3.org/2000/svg" viewBox="0 0 1100 ${h}" style="width:100%;max-height:500px"><defs><marker id="arrow-${m.id}-${incoming}" markerWidth="8" markerHeight="8" refX="8" refY="4" orient="auto"><path d="M0,0 L8,4 L0,8" fill="#32669b"/></marker></defs>${ids.map((id,i)=>`<a href="class-${methods.find(x=>x.id===id).owner.id}.html#${id}"><rect x="10" y="${i*44+8}" width="830" height="34" rx="4" fill="${id===m.id?'#c9e4ff':'#edf3fa'}"/><text x="18" y="${i*44+30}" font-size="12">${esc(methods.find(x=>x.id===id).key)}</text></a>`).join('')}${ee.map((e,i)=>`<path d="M840 ${ids.indexOf(e.from)*44+25} H${865+i*7} V${ids.indexOf(e.to)*44+25} H840" fill="none" stroke="#32669b" marker-end="url(#arrow-${m.id}-${incoming})"/>`).join('')}</svg>`;}
for(const file of files){const source=sanitize(read(file),file);page('source-'+slug(file)+'.html',file,`<p>민감한 테스트 문자열·SQL 데이터 값·인증정보는 비공개 처리한다. 원본 코드의 실행 결과를 변경하지 않는다.</p><pre><code>${source.split(/\r?\n/).map((line,i)=>`<span class="source-line" id="L${i+1}"><a class="line-number" href="#L${i+1}">${i+1}</a>${esc(line)}</span>`).join('')}</code></pre>`);searchIndex.push({label:file,url:'source-'+slug(file)+'.html'});}
for(const c of classes){
 searchIndex.push({label:c.qualified+' '+c.brief,url:'class-'+c.id+'.html'});
 let body=`<p class="badge">${esc(c.kind)} · ${esc(c.package)} · ${c.test?'테스트':'운영'}</p><p>${esc(c.brief)}</p><p>${esc(c.details)}</p><p>${linkSource(c.file,c.line)}</p><h2>상속·구현 및 관련 클래스</h2>`+list(classEdges.filter(e=>e.from===c.id).map(e=>{const t=named.find(x=>x.id===e.to);return esc(e.label)+' → '+(t?`<a href="class-${t.id}.html">${esc(t.qualified)}</a>`:esc(e.targetName))+(e.field?' ('+esc(e.field)+')':'');}));
 if(!c.anonymous)body+=`<h2>UML 클래스 다이어그램</h2><p>+ public / - private / # protected / ~ package-private. {static}은 정적 멤버이다.</p><a href="uml-${c.id}.svg"><img loading="lazy" src="uml-${c.id}.svg" alt="${esc(c.name)} UML"></a>`;
 body+='<h2>멤버 변수와 상수</h2>'+table(['접근·속성','변수 : 자료형','역할','DB 매핑'],c.fields.map(f=>{searchIndex.push({label:c.name+'.'+f.name+' '+meaning(f,c),url:'class-'+c.id+'.html#field-'+f.name});return [esc(visibility(f.modifiers,c)+' '+f.modifiers.replace(/\s+/g,' ')),`<span id="field-${f.name}"><code>${esc(f.name+' : '+f.type)}</code></span>`,esc(meaning(f,c)),esc(resultMaps.filter(r=>r.type===c.qualified||r.type===c.name).flatMap(r=>r.columns.filter(x=>x.property===f.name).map(x=>r.id+'.'+x.column)).join(', ')||'직접 resultMap 연결 없음; 별칭·계산·전달 필드일 수 있음')];}));
 body+='<h2>생성자 및 메서드</h2>'+list(c.methods.map(m=>`<a href="#${m.id}">${esc(m.name+'('+m.params.map(p=>p.type).join(', ')+')')}</a> — ${esc(m.brief)}`));
 for(const m of c.methods){searchIndex.push({label:m.key+' '+m.brief,url:'class-'+c.id+'.html#'+m.id});const outgoing=edges.filter(e=>e.from===m.id),incoming=edges.filter(e=>e.to===m.id),unknown=unresolved.filter(e=>e.from===m.id);
 body+=`<article id="${m.id}"><h2>${esc(m.name)}</h2><p>${esc(m.brief)}</p><pre>${esc(sanitize(m.signature,c.file))}</pre><p>접근 제어: ${esc(visibility(m.modifiers,c))} · ${linkSource(c.file,m.line)}</p><p>${esc(m.details)}</p>`+table(['매개변수','자료형','역할'],m.params.map(p=>[esc(p.name),esc(p.type),esc(meaning(p,c))]))+(m.returnDescription?'<h3>반환값</h3><p>'+esc(m.returnDescription)+'</p>':'')+(!c.test&&m.returns.length?'<details><summary>분기별 반환식</summary><pre>'+esc(sanitize(unique(m.returns).join('\n'),c.file))+'</pre></details>':'')+'<h3>예외</h3>'+list(m.exceptions.map(x=>esc(x)+' — 선언 또는 본문의 발생 조건 참조'))+(m.exceptions.length?'':'<p>직접 명시된 전파 예외 없음. 외부 호출의 모든 비검사 예외를 열거한 것은 아니다.</p>')+'<h3>호출하는 메서드</h3>'+list(outgoing.map(e=>linkMethod(e.to)+' — '+esc(e.kind)))+smallGraph(m,false)+'<h3>호출한 메서드</h3>'+list(incoming.map(e=>linkMethod(e.from)+' — '+esc(e.kind)))+smallGraph(m,true)+`<details><summary>확정하지 않은 호출 ${unknown.length}건</summary>`+list(unknown.map(e=>'<code>'+esc(e.select)+'</code> — '+esc(e.reason)))+'</details><details><summary>조건 분기</summary><pre>'+esc(sanitize(m.conditions.map(x=>x.condition).join('\n'),c.file))+'</pre></details><details open><summary>실제 구현 코드</summary><pre><code>'+esc(sanitize(m.body||'// 인터페이스 선언: 본문 없음',c.file))+'</code></pre></details></article>';
 }
 page('class-'+c.id+'.html',c.anonymous?'익명 클래스 ('+c.file+':'+c.line+')':c.qualified,body);
}
page('classes.html','클래스 목록',table(['클래스','분류','책임'],classes.map(c=>[`<a href="class-${c.id}.html">${esc(c.qualified)}</a>`,esc(c.kind+(c.test?' / 테스트':'')),esc(c.brief)])));
page('methods.html','메서드 목록',table(['시그니처','기능','위치'],methods.map(m=>[linkMethod(m.id),esc(m.brief),linkSource(m.owner.file,m.line)])));
page('members.html','클래스 멤버',table(['클래스','변수','자료형','역할'],classes.flatMap(c=>c.fields.map(f=>[`<a href="class-${c.id}.html#field-${f.name}">${esc(c.qualified)}</a>`,esc(f.name),esc(f.type),esc(meaning(f,c))]))));
page('packages.html','패키지 목록',packages.map(p=>{searchIndex.push({label:p,url:'packages.html#'+slug(p)});return `<section id="${slug(p)}"><h2>${esc(p)}</h2>`+list(named.filter(c=>c.package===p).map(c=>`<a href="class-${c.id}.html">${esc(c.name)}</a> — ${esc(c.brief)}`))+'</section>';}).join(''));
page('files.html','파일 목록',list(files.map(p=>linkSource(p))));
page('hierarchy.html','클래스 계층 구조','<p>다이아몬드 집합·합성은 소유권과 수명주기를 증명할 수 없어 사용하지 않았다. 외부 프레임워크 타입도 실제 extends/implements에 있는 경우만 표시한다.</p><a href="inheritance.svg"><img src="inheritance.svg" alt="상속과 인터페이스 구현"></a>');
page('graphs.html','관계 다이어그램','<p>일반 연결은 선언 타입·멤버·호출·매핑에 근거한다. DI 인터페이스 호출의 실행 구현체, 프록시 및 리플렉션 관계는 확정하지 않는다. 메서드별 호출·피호출 SVG는 각 클래스 상세에도 포함한다.</p>'+graphFiles.filter(g=>!g.name.startsWith('uml-')).map(g=>`<article><h2>${esc(g.title)}</h2><p>노드 ${g.nodes}개 · 연결 ${g.edges}개</p><a href="${g.name}.svg"><img loading="lazy" src="${g.name}.svg" alt="${esc(g.title)}"></a></article>`).join(''));
const dbBody='<h2>Mapper namespace · statement · SQL · 테이블</h2>'+table(['Mapper 메서드','XML / 동작','테이블','SQL'],mapperSql.map(s=>[s.method?linkMethod(s.method):esc(s.namespace+'.'+s.id)+' (Java 선언 없음)',linkSource(s.file)+'<br>'+esc(s.operation),esc(s.tables.join(', ')),`<details><summary>SQL / 바인딩 ${esc(s.params.join(', '))}</summary><pre>${esc(sanitize(s.sql,s.file))}</pre></details>`]))+'<h2>직접 JDBC SQL</h2>'+table(['메서드','참조 테이블'],directSql.map(s=>[linkMethod(s.method),esc(s.tables.join(', '))]))+'<h2>resultMap 컬럼 연결</h2>'+table(['형식 / 매핑','Java 필드 → SQL 컬럼'],resultMaps.map(r=>[esc(r.type+' / '+r.id),esc(r.columns.map(x=>x.property+' → '+x.column).join(', '))]));
page('database.html','데이터베이스 매핑',dbBody);
page('routes.html','요청·화면 연결','<p>경로 일치는 문자열 패턴 비교 결과이다. 동적 경로와 Spring Security 로그인/로그아웃 필터 경로는 Controller 선언과 별도로 확인해야 한다. void Controller 메서드의 기본 뷰 이름은 프레임워크 규약에 따른 추론이다.</p>'+table(['요청','메서드','인가 애너테이션','명시적 JSP'],routes.map(r=>[esc(r.verb+' '+r.path),linkMethod(r.method),esc(r.guard),esc(r.views.join(', '))]))+'<h2>JSP·JavaScript 경로 비교</h2>'+table(['위치','원본 경로','비교 결과'],frontend.map(f=>[linkSource(f.file,f.line),esc(f.request),list(f.methods.map(linkMethod))+esc(f.certainty)])));
page('todos.html','TODO 목록',list(todo.map(t=>linkSource(t.file,t.line)+' — '+esc(sanitize(t.text,t.file)))));
page('bugs.html','확인된 코드 결함',bugs.map(b=>`<article><h2>${esc(b.title)}</h2><p>${linkSource(b.file)}</p><p>${esc(b.detail)}</p></article>`).join(''));

const features=[
 ['로그인·로그아웃','구현','CommonController, CustomUserDetailsService, CustomUser, AdminRoleRefreshFilter','MemberMapper → tbl_member / tbl_member_auth; remember-me 데이터 소스','customLogin.jsp, customLogout.jsp','Spring Security 폼 인증 → DB 회원·권한 로드 → BCrypt 검증 → /main. 로그아웃 필터가 세션과 쿠키를 무효화한다. XML에 logout 요소가 두 번 선언되어 있어 실제 배포 설정 검증이 필요하다.'],
 ['회원가입·학생 인증','구현','MemberController → MemberServiceImpl → MemberMapper','MemberVO, AuthVO; tbl_member / tbl_member_auth','customSignup.jsp','학교 도메인 검사 → 6자리 코드 메일 발송 → 세션 코드 대조 → 입력·중복·인증 상태 검사 → 비밀번호 인코딩 및 ROLE_USER 등록. 메일 발송 실패는 mail_error.'],
 ['회원 권한 관리','구현','UserManagementController → UserManagementService → JdbcTemplate','tbl_member / tbl_member_auth; Writing 열거형','admin-users.jsp','관리자 URL 보호 → 회원 검색 → 관리자 재확인·자기 관리자 해제 차단 → 테이블 잠금 후 권한/작성 제한 갱신. 회수된 관리자 세션은 필터가 무효화한다.'],
 ['음식 메뉴 관리·카테고리','구현(조회·수집·분류 확정·실제 메뉴 보정)','CategoryController → MenuServiceImpl → MenuMapper; AdminMenuCategoryController → AdminMenuCategoryMapper','MenuVO, MenuCategory, PendingMenuVO; tbl_menu / tbl_daily_diet','category.jsp, admin-menu-categories.jsp, menu-category.js','일반 카테고리 조회와 관리자 분류 확정이 존재한다. 독립적인 범용 메뉴 CRUD 화면은 확인되지 않는다. 코드는 MAIN/SIDE/DESSERT/DRINK/ETC를 사용한다.'],
 ['당일·익일 식단 조회','구현','HomeController → SchoolMenuWeek → SchoolMenuImport; DailyDietServiceImpl → DailyDietMapper','DailyDietVO; tbl_daily_diet / tbl_menu / tbl_bookmark','main.jsp, home-menu.js','/main → 서울 기준 날짜로 수집 갱신 시도 → DB 날짜 오프셋 0, 1 조회. 실패 시 메뉴 오류 메시지 또는 기존 데이터 이용. 수집기는 외부 학교 홈페이지에 의존하지만 이번 분석에서는 접속하지 않았다.'],
 ['공지 메뉴와 실제 제공 메뉴 비교','구현','ActualMenuController → ActualMenuService → JdbcTemplate','DailyDietVO; tbl_daily_diet / tbl_menu','main.jsp, actual-menu.js','당일 식단의 공지·실제 메뉴를 비교한다. 변경 시 기존 메뉴 번호를 대조하고 잠금·중복 검사 후 actual_menu_id와 is_matched 갱신. 관리자 인가는 컨트롤러 애너테이션 및 /admin URL 규칙에 따른다.'],
 ['메뉴 별점·리뷰','구현','MenuController / MenuPopupReviewController → MenuReviewServiceImpl → MenuReviewMapper, MenuMapper','MenuReviewVO/Page/Summary, MenuVO; tbl_menu_review / tbl_menu / tbl_member','menu/popup.jsp, menu-popup.js, star-rating.js','읽기는 공개. 쓰기는 로그인·작성 제한 검사 → 별점 1~5·본문 코드포인트 1000자 검증 → 메뉴 행 잠금. 하루 중복 방지, 당일 본인 수정, 본인/관리자 삭제, 평균 갱신이 트랜잭션으로 처리된다. 400/401/403/404/409 및 서버 오류를 구분한다.'],
 ['당일 끼니별 학식 리뷰','구현','DailyReviewController → DailyReviewServiceImpl → DailyReviewMapper; BoardController → BoardServiceImpl → BoardMapper','DailyReviewVO/Page/Summary; tbl_daily_review / tbl_daily_diet / tbl_member','includes/daily-reviews.jsp, board/reviews.jsp, daily-review.js','DB 기준 당일·BREAKFAST/LUNCH별 조회. 회원 행 잠금 후 같은 날 같은 끼니 중복 방지, 당일 수정 및 본인/관리자 삭제. 메뉴별 리뷰와 별도 테이블이며 메뉴 평균을 변경하지 않는다.'],
 ['선호 메뉴·북마크','구현','BookmarkController → BookmarkServiceImpl → BookmarkMapper, MenuMapper; PreferredMenuController → PreferredMenuMapper','BookmarkVO/Status, PreferredMenuVO; tbl_bookmark / tbl_menu / tbl_daily_diet','category.jsp, admin-preferred-menus.jsp, menu-category.js','북마크 쓰기는 로그인·메뉴 행 잠금·멱등 처리 및 실제 개수 재집계. 홈은 북마크 상태 표시. 관리자 선호 메뉴 화면은 카테고리·평점 구간·최근/이름/북마크 정렬과 페이지 크기를 적용한다.'],
 ['게시판','구현','BoardController → BoardServiceImpl → BoardMapper, BoardAttachMapper, ReplyMapper','BoardVO, BoardAttachVO, Criteria, PageDTO; tbl_board / tbl_attach / tbl_reply','board/list.jsp, get.jsp, register.jsp, modify.jsp','목록/검색/페이징/등록/수정/삭제를 제공한다. 삭제는 DB 작성자 또는 관리자 확인 후 댓글·첨부를 먼저 삭제한다. 수정 인가는 요청 writer 비교라는 별도 결함 보고를 참조한다.'],
 ['댓글','구현','ReplyController → ReplyServiceImpl → ReplyMapper, BoardMapper','ReplyVO, ReplyPageDTO; tbl_reply / tbl_board','board/get.jsp, reply.js','댓글 목록·등록·수정·삭제. 등록/삭제 시 게시글 댓글 수를 같은 트랜잭션에서 갱신한다. 작성 제한 및 메서드 인가 애너테이션은 요청 문서에 수록한다.'],
 ['파일 첨부·업로드','구현','UploadController; BoardController → BoardServiceImpl → BoardAttachMapper','AttachFileDTO, BoardAttachVO; tbl_attach 및 서버 파일시스템','board/register.jsp, board/modify.jsp','멀티파트 파일 저장·UUID 이름·썸네일 생성·표시·다운로드·삭제를 제공한다. 서버 업로드 경로는 코드에 고정되어 있다. 범용 업로드 화면의 반환 뷰가 실제 존재하는지는 파일 목록과 대조해야 한다.'],
 ['마이페이지','구현','MemberController → MemberService / MenuService / MenuReviewService / BoardService / ReplyService','MemberVO 및 북마크·리뷰·게시글·댓글 VO','mypage.jsp, mypageEdit.jsp','로그인 사용자 기준 자료 조회. 목록별 예외는 개별 기록하고 빈 목록 유지. 이름·선택적 비밀번호 수정 및 로그인 세션 표시 이름 동기화.'],
 ['관리자 페이지·서버 상태·접속자 수','구현','AdminController → SessionListener','ServletContext의 원자적 활성 세션 수; Runtime 메모리 사용률','admin.jsp, admin-status.js','/admin/status에서 no-store 응답. 사용 메모리/최대 메모리 90% 이상이면 BUSY, 아니면 NORMAL. 접속자 수는 사람·동시 요청 수가 아니라 살아 있는 HTTP 세션 수이다.'],
 ['인기 메뉴 조회','부분 구현','PreferredMenuController → PreferredMenuMapper','PreferredMenuVO; tbl_menu / tbl_daily_diet','admin-preferred-menus.jsp','관리자 선호 메뉴의 북마크 정렬은 구현되어 있다. 일반 사용자용 독립적인 인기 메뉴 API/화면은 확인되지 않는다.'],
 ['콘텐츠 신고','구현','ContentReportController → JdbcTemplate','Target 열거형; tbl_content_report와 신고 대상 테이블','report-form.jsp, admin-reports.jsp, admin-report-original.jsp','로그인 사용자만 신고. 본인 글·없는 글·중복 신고를 제한하고 기타 사유 길이를 검사한다. 관리자가 신고 목록과 원문 위치를 조회한다.']
];
const featuresBody=table(['기능','구현 범위','계층 연결','데이터','화면·스크립트','요청 흐름·권한·예외'],features.map(row=>row.map(esc)));
page('features.html','기능과 요청 처리 흐름',featuresBody);
const intro=`<p>학교식당의 오늘·내일 식단, 음식별 리뷰와 끼니별 리뷰, 북마크, 게시판, 회원 및 관리자 기능을 제공하는 WAR 웹 애플리케이션이다.</p><p class="note">${hasDoxygen?'Doxygen 자동 생성 문서와 이 정적 분석 보충 문서를 함께 제공한다. 이 보충 화면은 자체 생성기 결과이며 Doxygen 자체 출력과 구분된다.':'Doxygen을 실행할 수 없어 자체 생성한 대체 HTML 문서이다.'} 모든 자산은 로컬에 있으며 인터넷 없이 열 수 있다.</p><h2>기술 스택</h2><p>Java 8 소스/타깃 · 로컬 JDK 17 · Maven WAR · Spring MVC/Context/Security 5.2.7.RELEASE · MyBatis 3.4.6 / mybatis-spring 1.3.2 · Oracle JDBC 12.1.0.2 · JSP/JSTL · Lombok 1.18.46 · Jsoup 1.18.3 · JUnit 4.13.2 · JavaScript. POM 프로젝트 이름은 ex05, 버전은 1.0.0-BUILD-SNAPSHOT이다.</p><h2>분석 범위</h2><p>직접 작성한 Java, JSP/tag, JavaScript/CSS, MyBatis XML, SQL, 비민감 Spring 설정, 테스트 및 pom.xml. 외부 라이브러리, 컴파일 결과, 기존 자동 생성 문서, 민감 root-context 설정은 제외했다. 소유권·수명주기를 확인할 수 없어 집합/합성 관계를 단정하지 않는다.</p><pre>${esc(JSON.stringify(stats,null,2))}</pre><h2>전체 시스템 구조</h2><a href="system.svg"><img src="system.svg" alt="전체 시스템 구조"></a><h2>주요 기능</h2>${list(features.map(f=>esc(f[0]+' — '+f[1])))}`;
page('index.html','학교식당 리뷰 시스템 기술 문서',intro);
const checks=fs.existsSync('tools/documentation/test-results.json')?JSON.parse(read('tools/documentation/test-results.json')):{status:'빌드·테스트 결과 수집 전'};
const report=`# 문서화 작업 결과 및 검증\n\n## 실제 집계\n\n${Object.entries(stats).map(([k,v])=>'- '+k+': '+(typeof v==='object'?JSON.stringify(v):v)).join('\n')}\n\nJava 메서드 수는 소스에 명시된 메서드이며 생성자는 별도 집계한다. 클래스 수는 이름 있는 class 선언, 인터페이스·열거형·익명 클래스는 각각 별도 집계한다. Lombok이 생성하는 getter/setter/생성자는 포함하지 않는다. 추가/수정 주석 수는 최초 --annotate 실행 기록이다.\n\n## 검증\n\n- JDK 구문 분석 오류: ${analysis.errors.length}\n- 최초 파일 해시 대비 실행 코드·비Java 원본 변경: ${mismatches.length}\n- @param 이름·개수 및 void/생성자 @return 오류: ${paramErrors.length}\n- 소스 이름·시그니처·리터럴은 주석을 제외한 토큰 해시로 보호한다.\n- 생성된 HTML 링크·검색·한글 및 정보 필터 검사는 validation.json 참조.\n- 빌드·테스트: ${JSON.stringify(checks)}\n\n## 도구\n\n- Doxygen: ${hasDoxygen?doxyVersion.stdout.trim():'사용 불가'}\n- Graphviz: ${hasDot?(dotVersion.stderr||dotVersion.stdout).trim():'사용 불가'}\n\n## 다이어그램\n\n전체 구조, 패키지, UML 클래스, 상속/구현, 협력, 파일 의존, 호출, 피호출, 디렉터리 의존의 9종류. SVG 파일 ${graphFiles.length}개와 각 메서드 상세에 호출·피호출 인라인 SVG ${methods.length*2}개. Doxygen 추가 SVG 개수는 실행 후 별도 집계한다.\n\n## 한계와 제외\n\n- 정적 호출 그래프는 수신 객체의 선언 타입과 이름·인수 개수, 가능한 경우 인수 타입으로 연결한다. 런타임 DI/프록시/리플렉션과 오버로드가 모호한 경우는 확인 불가로 기록한다.\n- Doxygen의 Java 호출 추론은 완전하지 않다. 보충 문서에서 선언 대상과 확인 불가 호출을 분리했다.\n- 익명 클래스의 도구 내부 식별자는 실제 클래스명으로 주장하지 않는다. 소스 위치로 식별한다.\n- 민감 환경설정·인증정보 파일, 외부 UI 템플릿 및 라이브러리, 바이너리, 기존 html/latex는 제외했다. root-context 설정을 실행하지 않았다.\n- 테스트 문자열·SQL 데이터 리터럴과 이메일·DB 접속 문자열은 문서에서 필터링한다. 필터링된 소스는 실행에 사용하지 않는다.\n- 외부 홈페이지·DB·메일·HTTP 서버에 접속하지 않았다. 실제 배포 상태와 데이터는 확인하지 않았다.\n- 저자·작성일·클래스 버전은 검증 자료가 없어 추가하지 않았다.\n\n## TODO\n\n${todo.map(t=>'- '+t.file+':'+t.line+' '+sanitize(t.text,t.file)).join('\n')||'없음'}\n\n## 확인된 결함(미수정)\n\n${bugs.map(b=>'### '+b.title+'\n\n'+b.file+' / '+b.method+'\n\n'+b.detail).join('\n\n')}\n`;
// 도구 실행 정보는 아래 실행 완료 후 별도 결과 파일에 기록한다.
write('docs/documentation-report.md',report);
page('report.html','문서화 결과 및 검증','<pre>'+esc(report)+'</pre>');
write('docs/README.md',`# 학교식당 리뷰 시스템 기술 문서\n\n브라우저에서 [HTML 기술 문서](doxygen/html/index.html)를 연다. [정적 분석 보충 문서](doxygen/html/analysis/index.html)에는 전체 메서드·SQL·요청 흐름과 검증 기록이 있다. 외부 CDN이나 로컬 서버가 필요 없다.\n\n## 재생성\n\n프로젝트 루트에서 Node.js와 JDK 17 이상을 사용한다. 추가 패키지를 설치하지 않는다.\n\n\`\`\`powershell\nnode tools/documentation/generate.cjs\n\`\`\`\n\n기존 소스 주석은 재생성 시 변경하지 않는다. 최초 주석 작성은 --annotate 옵션으로 수행했으며 반복 실행 시 표식이 있는 주석은 건너뛴다. Doxygen과 Graphviz는 PATH에서 탐색한다. Doxygen이 없으면 같은 진입점에 대체 문서를 생성한다. Graphviz가 없으면 HAVE_DOT=NO와 SVG 대체를 사용한다.\n\nDoxygen만 다시 실행하려면 \`doxygen Doxyfile\`. 민감정보 필터 때문에 Node.js가 필요하다. \`FILTER_SOURCE_FILES=YES\`로 소스 보기에도 필터를 적용한다. 테스트/설정 파일의 원문은 문서에 직접 복사하지 않는다.\n\n## 문서\n\n- [구조](architecture.md)\n- [클래스](class-reference.md)\n- [메서드](function-reference.md)\n- [DB 매핑](database-mapping.md)\n- [결과 보고서](documentation-report.md)\n- [실제 집계](documentation-metrics.json)\n- [기능 분석](features.md)\n\n분석 스크립트의 임시 AST에는 원본 코드가 포함되므로 배포하지 않는다. 완료 후 자동 삭제한다. 기존 html/latex 디렉터리는 이번 생성 결과가 아니며 변경하지 않는다.\n`);
write('docs/architecture.md',`# 전체 구조\n\nJava 8 대상 Maven WAR, Spring MVC·Security 5.2.7.RELEASE, MyBatis 3.4.6, Oracle, JSP/JSTL, Lombok, Jsoup를 사용한다.\n\n브라우저 → Spring Security 필터 → Controller → Service 또는 직접 Mapper/JdbcTemplate → Oracle → JSP/JSON 응답 구조다. Controller에서 직접 SQL을 실행하는 ContentReportController도 존재하므로 모든 요청이 Service를 거친다고 가정하지 않는다. 학교 식단은 SchoolMenuWeek가 Jsoup로 읽고 SchoolMenuImport가 저장한다.\n\n${packages.map(p=>'- '+p+': '+named.filter(c=>c.package===p).map(c=>c.name).join(', ')).join('\n')}\n\n![전체 구조](diagrams/system.svg)\n\n![패키지](diagrams/packages.svg)\n\n상속·구현·필드 참조·호출을 근거로 관계를 생성한다. 집합/합성은 객체 소유권·생명주기를 증명할 수 없어 구분하지 않는다. DI 호출은 인터페이스 선언까지 확인하며 런타임 구현체를 확정하지 않는다. 세션 수는 사용자 수와 같지 않다.\n`);
 write('docs/class-reference.md','# 클래스 참조\n\n'+named.map(c=>`## ${c.qualified}\n\n${c.brief}. ${c.details.trim()}\n\n- 파일: ${c.file}:${c.line}\n- 필드: ${c.fields.map(f=>f.name+': '+f.type).join(', ')||'없음'}\n- [HTML 상세](doxygen/html/analysis/class-${c.id}.html)\n`).join('\n'));
write('docs/function-reference.md','# 메서드 참조\n\n'+methods.map(m=>`## ${m.key}\n\n${m.brief}\n\n${m.details}\n\n- 입력: ${m.params.map(p=>p.name+' ('+p.type+'): '+meaning(p,m.owner)).join('; ')||'없음'}\n- 반환: ${m.returnDescription||'없음'}\n- 명시 예외: ${m.exceptions.join(', ')||'없음'}\n- [상세 및 구현](doxygen/html/analysis/class-${m.owner.id}.html#${m.id})\n`).join('\n'));
write('docs/database-mapping.md','# 데이터베이스 매핑\n\n## MyBatis\n\n'+mapperSql.map(s=>`- ${s.namespace}.${s.id} → ${s.file} → ${s.operation} → ${s.tables.join(', ')||'테이블 참조 없음'}${s.method?'':' (Java 선언 없음)'}`).join('\n')+'\n\n## 직접 JDBC\n\n'+directSql.map(s=>'- '+methods.find(m=>m.id===s.method).key+' → '+s.tables.join(', ')).join('\n')+'\n\n## 컬럼 매핑\n\n'+resultMaps.map(r=>'### '+r.type+' / '+r.id+'\n\n'+r.columns.map(x=>'- '+x.property+' → '+x.column).join('\n')).join('\n\n')+'\n\n전체 SQL과 바인딩은 [HTML 매핑](doxygen/html/analysis/database.html)에서 확인한다. SQL 설치·시드 파일은 분석만 했으며 실행하지 않았다.\n');
write('docs/features.md','# 구현 기능 분석\n\n'+features.map(f=>'## '+f[0]+'\n\n- 상태: '+f[1]+'\n- 처리 계층: '+f[2]+'\n- 데이터: '+f[3]+'\n- 화면·스크립트: '+f[4]+'\n\n'+f[5]).join('\n\n'));
write('docs/mainpage.dox',`/**\n@mainpage 학교식당 리뷰 시스템\n\nSpring MVC·Spring Security·MyBatis·Oracle 기반 학교식당 리뷰 웹 애플리케이션이다.\n\n이 페이지와 클래스/소스 탐색은 실제 Doxygen 생성 결과이다.\n\n<a href="analysis/index.html">전체 기술 문서와 정적 분석 보충 화면 열기</a>\n\n<a href="analysis/features.html">주요 기능 및 요청 흐름</a> | <a href="analysis/routes.html">요청·화면 연결</a> | <a href="analysis/database.html">DB 매핑</a> | <a href="analysis/report.html">검증 보고서</a>\n\n@section stack 기술 스택\nJava 8 대상 Maven WAR, Spring 5.2.7.RELEASE, MyBatis 3.4.6, JSP/JSTL, Oracle, Lombok, Jsoup, JUnit 4.13.2.\n\n@section scope 분석 범위\n운영·테스트 Java 및 자체 JSP/JavaScript/CSS, Mapper XML, SQL, 비민감 설정을 분석했다. Java 자동 문서와 나머지 파일의 보충 HTML을 연결한다. 민감 설정·외부 라이브러리·기존 자동 생성 문서는 제외했다. 테스트 값과 비밀값은 소스 보기에서도 필터링한다.\n\n@section structure 전체 구조\nController에서 Service/Mapper/JdbcTemplate으로 처리한 뒤 JSP 또는 JSON 응답을 만든다. 학교 식단 수집은 SchoolMenuWeek와 SchoolMenuImport가 담당한다.\n<img src="analysis/system.svg" alt="전체 시스템 구조"/>\n\n@section functions 주요 기능\n${features.map(f=>'- '+f[0]+': '+f[1]).join('\n')}\n\n@section packages 주요 패키지\n${packages.map(p=>'- '+p).join('\n')}\n\n@section limitations 관계 분석 한계\nDI·프록시·리플렉션 호출의 실행 대상은 확정하지 않는다. 보충 문서에는 선언 타입 기준 호출과 확인 불가 호출을 구분한다. 집합·합성 관계는 단정하지 않는다.\n\n${bugs.map(b=>'@bug '+b.title+' — '+b.detail).join('\n\n')}\n\n${todo.map(t=>'@todo '+t.file+' — '+t.text.replace(/^.*?(?:@todo|TODO|FIXME)\s*:?\s*/i,'')).join('\n\n')}\n*/\n`);
const doxy={PROJECT_NAME:'"학교식당 리뷰 시스템"',OUTPUT_DIRECTORY:'docs/doxygen',OUTPUT_LANGUAGE:'Korean',DOXYFILE_ENCODING:'UTF-8',INPUT_ENCODING:'UTF-8',INPUT:'src/main/java src/test/java docs/mainpage.dox',FILE_PATTERNS:'*.java *.dox',RECURSIVE:'YES',EXCLUDE:'src/main/webapp src/main/resources src/test/resources docs/doxygen tools',EXCLUDE_PATTERNS:'*/.git/* */.idea/* */.vscode/* */node_modules/* */target/* */build/* */dist/* */vendor/* */root-context*.xml */*.properties',EXTRACT_ALL:'YES',EXTRACT_PRIVATE:'YES',EXTRACT_STATIC:'YES',EXTRACT_PACKAGE:'YES',ALWAYS_DETAILED_SEC:'YES',INLINE_INHERITED_MEMB:'YES',SOURCE_BROWSER:'YES',INLINE_SOURCES:'YES',REFERENCED_BY_RELATION:'YES',REFERENCES_RELATION:'YES',REFERENCES_LINK_SOURCE:'YES',GENERATE_HTML:'YES',GENERATE_TREEVIEW:'YES',SEARCHENGINE:'YES',HTML_OUTPUT:'html',GENERATE_LATEX:'NO',HAVE_DOT:hasDot?'YES':'NO',UML_LOOK:'YES',CLASS_GRAPH:'YES',COLLABORATION_GRAPH:'YES',GRAPHICAL_HIERARCHY:'YES',INCLUDE_GRAPH:'YES',INCLUDED_BY_GRAPH:'YES',CALL_GRAPH:'YES',CALLER_GRAPH:'YES',DIRECTORY_GRAPH:'YES',DOT_IMAGE_FORMAT:'svg',DOT_PATH:'""',GENERATE_TODOLIST:'YES',GENERATE_BUGLIST:'YES',MARKDOWN_SUPPORT:'YES',OPTIMIZE_OUTPUT_JAVA:'YES',JAVADOC_AUTOBRIEF:'YES',HIDE_UNDOC_MEMBERS:'NO',WARN_IF_UNDOCUMENTED:'YES',WARN_IF_DOC_ERROR:'YES',WARN_LOGFILE:'docs/doxygen/warnings.log',QUIET:'YES',INPUT_FILTER:'"node tools/documentation/filter.cjs"',FILTER_SOURCE_FILES:'YES',STRIP_FROM_PATH:'"."',FULL_PATH_NAMES:'YES',HTML_TIMESTAMP:'NO',DOT_NUM_THREADS:'2',UML_LIMIT_NUM_FIELDS:'100',MAX_DOT_GRAPH_DEPTH:'2',DOT_GRAPH_MAX_NODES:'60',GENERATE_XML:'YES',XML_OUTPUT:'xml'};
const extraStats=require('./extra-pages.cjs')({files,read,write,esc,slug,page,table,list,linkSource,searchIndex,stats});
const metrics=JSON.parse(read('docs/documentation-metrics.json'));metrics.stats=stats;metrics.extra=extraStats;write('docs/documentation-metrics.json',JSON.stringify(metrics,null,2));
const expandedReport=report+'\n\n## 추가 분석·표기\n\n- JavaScript/JSP 명명 함수: '+extraStats.javascriptNamedFunctions+'개. 익명 콜백·화살표 함수는 원문과 이벤트 위치로 분석했다.\n- 멤버 변수 273개는 다중 변수 선언을 포함한 267개 주석 블록으로 설명했다.\n- Doxygen Java 파서가 익명 클래스 주석을 바깥 메서드에 연결하는 한계가 있어 해당 주석만 입력 필터에서 일반 주석으로 제공한다. 원본 Javadoc은 유지하며 익명 클래스 메서드 상세는 보충 HTML에서 제공한다.\n- 일반 사용자용 독립 인기 메뉴 기능, 범용 메뉴 CRUD 화면, sample/* Controller는 확인되지 않는다.\n';
write('docs/documentation-report.md',expandedReport);page('report.html','문서화 결과 및 검증','<pre>'+esc(expandedReport)+'</pre>');
// 설명 안의 Java 애너테이션과 SpEL을 Doxygen 명령으로 해석하지 않도록 한다.
write('docs/mainpage.dox',read('docs/mainpage.dox').replace(/(?<!\\)@(?=[A-Z])/g,'\\@').replace(/(?<!\\)#(?=[A-Za-z])/g,'\\#'));
if(hasDoxygen){
 const layoutPath='tools/documentation/layout-template.local.xml';
 const r=run('doxygen',['-l',layoutPath]);
 if(r.status===0&&fs.existsSync(layoutPath)){
  const custom=[['프로젝트 개요','index'],['기능 분석','features'],['패키지 목록','packages'],['클래스 목록','classes'],['클래스 계층 구조','hierarchy'],['클래스 멤버','members'],['파일 목록','files'],['메서드 목록','methods'],['TODO 목록','todos'],['BUG 목록','bugs']].map(([title,url])=>`    <tab type="user" visible="yes" title="${title}" url="analysis/${url}.html"/>`).join('\n');
  const layout=read(layoutPath).replace('<navindex>','<navindex>\n'+custom);
  write('docs/DoxygenLayout.xml',layout);doxy.LAYOUT_FILE='docs/DoxygenLayout.xml';
  fs.unlinkSync(layoutPath);
 }
}
// 실제 설치 버전의 기본 설정 목록과 대조하여 폐기/미지원 옵션을 제거한다.
const compatibility=[];
if(hasDoxygen){const defaults=run('doxygen',['-g','-']);const supported=new Set([...defaults.stdout.matchAll(/^([A-Z][A-Z_0-9]+)\s*=/gm)].map(m=>m[1]));if(supported.size>100)for(const key of Object.keys(doxy))if(!supported.has(key)){compatibility.push(key+' : 설치 버전 설정 목록에 없어 제외');delete doxy[key];}}
write('Doxyfile','# 한국어 문서. 프로젝트 루트에서 실행한다. DOT_PATH는 PATH 탐색을 사용한다.\n# JSP/JS/XML/SQL은 docs/doxygen/html/analysis에서 별도 문서화한다.\n'+Object.entries(doxy).map(([k,v])=>k.padEnd(27)+' = '+v).join('\n')+'\n');
write('docs/doxygen-compatibility.md','# Doxygen 설정 호환성\n\n'+(compatibility.join('\n')||'요청된 설정은 설치된 Doxygen의 설정 목록에 존재한다.')+'\n\nJava용 OPTIMIZE_OUTPUT_JAVA를 활성화했다. 필터를 소스 보기에도 적용했다. DOT_PATH는 빈 값으로 PATH에서 발견한 dot을 사용하며 특정 컴퓨터 경로를 고정하지 않았다. Java에는 C/C++ include가 없으므로 INCLUDE_GRAPH 옵션만으로 파일 관계가 채워지지 않을 수 있다. 실제 사용·Mapper·뷰 관계의 보충 다이어그램을 별도로 생성한다.\n');
write(supplemental+'/search-index.js','window.DOC_SEARCH='+JSON.stringify(searchIndex)+';\n');
write('docs/diagrams/manifest.json',JSON.stringify({kinds:9,graphs:graphFiles,inlineCallGraphs:methods.length*2},null,2));
let doxygenResult=null;
if(hasDoxygen){const r=run('doxygen',['Doxyfile'],{timeout:240000});write('docs/doxygen/execution.log',sanitize((r.stdout||'')+'\n'+(r.stderr||'')));doxygenResult={exitCode:r.status,error:r.error?.message||null};}
if(!hasDoxygen||doxygenResult?.exitCode!==0){write('docs/doxygen/html/index.html','<!doctype html><html lang="ko"><meta charset="utf-8"><title>학교식당 리뷰 시스템 대체 기술 문서</title><h1>대체 HTML 기술 문서</h1><p>Doxygen 실행을 완료하지 못하여 정적 분석 문서를 제공한다.</p><a href="analysis/index.html">기술 문서 열기</a></html>');}
write('docs/doxygen/tool-results.json',JSON.stringify({doxygenVersion:doxyVersion.stdout.trim(),graphvizVersion:(dotVersion.stderr||dotVersion.stdout).trim(),doxygenResult,compatibility},null,2));
const finalMetrics=JSON.parse(read('docs/documentation-metrics.json'));
finalMetrics.stats.todoOccurrences=todo.length;finalMetrics.stats.confirmedBugs=bugs.length;
finalMetrics.stats.diagramTypes=9;finalMetrics.stats.standaloneDiagrams=graphFiles.length;finalMetrics.stats.inlineMethodGraphs=methods.length*2;
write('docs/documentation-metrics.json',JSON.stringify(finalMetrics,null,2));
// 원본 구현을 포함하는 임시 AST는 남기지 않는다.
fs.unlinkSync('tools/documentation/analysis.local.json');
fs.unlinkSync('tools/documentation/anonymous-ranges.json');
console.log(JSON.stringify({stats,paramErrors: paramErrors.length,graphs:graphFiles.length,doxygen:doxygenResult},null,2));
