# 문서화 작업 결과 및 검증

## 실제 집계

- sourceFiles: 182
- javaFiles: 103
- packages: 8
- classes: 85
- interfaces: 19
- enums: 3
- anonymousClasses: 2
- methods: 459
- constructors: 24
- fields: 273
- comments: {"classes":107,"methods":483,"fields":267}
- mapperStatements: 72
- routes: 58
- staticCallEdges: 654
- unresolvedCalls: 2698

Java 메서드 수는 소스에 명시된 메서드이며 생성자는 별도 집계한다. 클래스 수는 이름 있는 class 선언, 인터페이스·열거형·익명 클래스는 각각 별도 집계한다. Lombok이 생성하는 getter/setter/생성자는 포함하지 않는다. 추가/수정 주석 수는 최초 --annotate 실행 기록이다.

## 검증

- JDK 구문 분석 오류: 0
- 최초 파일 해시 대비 실행 코드·비Java 원본 변경: 0
- @param 이름·개수 및 void/생성자 @return 오류: 0
- 소스 이름·시그니처·리터럴은 주석을 제외한 토큰 해시로 보호한다.
- 생성된 HTML 링크·검색·한글 및 정보 필터 검사는 validation.json 참조.
- 빌드·테스트: {"javascript":{"명령":"node --test src/test/js/*.test.js","통과한파일수":6,"실패한파일수":0,"결과":"통과"},"maven":{"도구":"기존 STS에 포함된 Maven 3.8.1 / 로컬 JDK 17.0.0.1","모드":"오프라인(-o), DB 비의존 Test/Tests만 선택, MemberTests 제외, maven.test.failure.ignore=false","종료코드":1,"결과":"의존성 해결 단계에서 중단","사유":"org.jsoup:jsoup:1.18.3이 로컬 Maven 저장소에 없어 전체 Java 컴파일 및 JUnit 실행 단계에 도달하지 못함. 네트워크 다운로드나 설정 변경은 수행하지 않음."},"미실행":["MemberTests는 실제 DB에 회원과 권한을 기록하므로 실행하지 않음","Oracle/HTTP/브라우저 IT는 DB·실행 서버·외부 환경이 필요하고 명시적 실행 플래그가 기본적으로 꺼져 있어 실행하지 않음","SQL 설치·마이그레이션·시드 스크립트는 데이터베이스를 변경하므로 실행하지 않음"],"보완검증":"전체 Java 소스는 JDK 컴파일러의 구문 분석과 주석 제외 토큰 동일성 검사를 통과함. 이는 전체 빌드·타입 검사 통과를 의미하지 않음."}

## 도구

- Doxygen: 1.18.0 (8e760943e5d9581a444cf327f43a0b4d20d29482)
- Graphviz: dot - graphviz version 16.1.2 (20261121.0218)

## 다이어그램

전체 구조, 패키지, UML 클래스, 상속/구현, 협력, 파일 의존, 호출, 피호출, 디렉터리 의존의 9종류. SVG 파일 115개와 각 메서드 상세에 호출·피호출 인라인 SVG 966개. Doxygen 추가 SVG 개수는 실행 후 별도 집계한다.

## 한계와 제외

- 정적 호출 그래프는 수신 객체의 선언 타입과 이름·인수 개수, 가능한 경우 인수 타입으로 연결한다. 런타임 DI/프록시/리플렉션과 오버로드가 모호한 경우는 확인 불가로 기록한다.
- Doxygen의 Java 호출 추론은 완전하지 않다. 보충 문서에서 선언 대상과 확인 불가 호출을 분리했다.
- 익명 클래스의 도구 내부 식별자는 실제 클래스명으로 주장하지 않는다. 소스 위치로 식별한다.
- 민감 환경설정·인증정보 파일, 외부 UI 템플릿 및 라이브러리, 바이너리, 기존 html/latex는 제외했다. root-context 설정을 실행하지 않았다.
- 테스트 문자열·SQL 데이터 리터럴과 이메일·DB 접속 문자열은 문서에서 필터링한다. 필터링된 소스는 실행에 사용하지 않는다.
- 외부 홈페이지·DB·메일·HTTP 서버에 접속하지 않았다. 실제 배포 상태와 데이터는 확인하지 않았다.
- 저자·작성일·클래스 버전은 검증 자료가 없어 추가하지 않았다.

## TODO

- src/main/java/org/zerock/controller/BoardController.java:138 * @todo [통합] 회원 모듈의 로그인 세션 사용자 정보와 작성자 일치 검증 유지
- src/main/java/org/zerock/controller/BoardController.java:161 * @todo [통합] 회원 모듈의 관리자 권한(ROLE_ADMIN) 및 작성자 검증 연동
- src/main/java/org/zerock/controller/ReplyController.java:83 * @todo [통합] 세션 사용자 아이디와 댓글 작성자 일치 검증 유지
- src/main/java/org/zerock/controller/ReplyController.java:116 * @todo [통합] 회원 모듈의 관리자 권한(ROLE_ADMIN) 및 작성자 검증 연동
- src/main/java/org/zerock/controller/UploadController.java:129 // TODO Auto-generated catch block
- src/main/java/org/zerock/controller/UploadController.java:230 // TODO Auto-generated catch block
- src/main/java/org/zerock/domain/BoardVO.java:36 * @todo [통합] 로그인 모듈 연동 시 세션 유저 정보로 변경 (현재 임시값 "[기본 계정값 비공개]")
- src/main/java/org/zerock/domain/BoardVO.java:39 private String writer; // TODO: [통합] 세션 유저 정보로 변경
- src/main/java/org/zerock/domain/ReplyVO.java:33 * @todo [통합] 로그인 모듈 연동 시 세션 유저 정보로 변경 (현재 임시값 "[기본 계정값 비공개]")
- src/main/java/org/zerock/domain/ReplyVO.java:36 private String replyer; // TODO: [통합] 세션 유저 정보로 변경
- src/main/java/org/zerock/mapper/BoardMapper.java:40 * @todo [통합] writer 는 세션 유저 정보로 변경 (XML 에서 임시값 "[기본 계정값 비공개]" 처리)
- src/main/java/org/zerock/mapper/BoardMapper.java:50 * @todo [통합] writer 는 세션 유저 정보로 변경 (XML 에서 임시값 "[기본 계정값 비공개]" 처리)
- src/main/java/org/zerock/mapper/BoardMapper.java:78 * @todo [통합] 작성자 본인 검증은 세션 유저 정보로 처리
- src/main/java/org/zerock/mapper/ReplyMapper.java:21 * @todo [통합] replyer 는 세션 유저 정보로 변경 (XML 에서 임시값 "[기본 계정값 비공개]" 처리)
- src/main/java/org/zerock/service/MemberServiceImpl.java:85 // TODO: [추후 확장] 특정 조건이나 관리자 승인 등에 따라 추가 권한을 부여하려면 아래에 작성
- src/main/resources/org/zerock/mapper/BoardMapper.xml:36 values (seq_board.nextval, #{title}, #{content}, nvl(#{writer, jdbcType=VARCHAR}, '[기본 계정값 비공개]')) <!-- TODO: [통합] 세션 유저 정보로 변경 (임시 기본값 [기본 계정값 비공개] 제거) -->
- src/main/resources/org/zerock/mapper/BoardMapper.xml:48 #{title}, #{content}, nvl(#{writer, jdbcType=VARCHAR}, '[기본 계정값 비공개]')) <!-- TODO: [통합] 세션 유저 정보로 변경 (임시 기본값 [기본 계정값 비공개] 제거) -->
- src/main/resources/org/zerock/mapper/BoardMapper.xml:67 writer = nvl(#{writer, jdbcType=VARCHAR}, '[기본 계정값 비공개]'), <!-- TODO: [통합] 세션 유저 정보로 변경 (작성자 본인 검증 필요) -->
- src/main/resources/org/zerock/mapper/ReplyMapper.xml:10 values (seq_reply.nextval, #{bno}, #{reply}, nvl(#{replyer, jdbcType=VARCHAR}, '[기본 계정값 비공개]')) <!-- TODO: [통합] 세션 유저 정보로 변경 (임시 기본값 [기본 계정값 비공개] 제거) -->
- src/main/webapp/WEB-INF/views/board/get.jsp:113 <%-- TODO: [통합] 세션 유저 정보 및 관리자 권한(ROLE_ADMIN) 예외 처리 점검 --%>

## 확인된 결함(미수정)

### 게시글 수정 인가가 저장된 작성자 대신 요청 writer를 비교함

src/main/java/org/zerock/controller/BoardController.java / modify

@PreAuthorize는 #board.writer를 비교하고 BoardMapper.update는 bno 조건만 사용한다. 요청 writer를 인증 이름으로 지정하면 다른 bno의 수정이 차단되지 않는 구조다. 실행 검증은 수행하지 않았으며 코드는 수정하지 않았다.

### 메일 인증번호와 수신 주소를 로그에 기록함

src/main/java/org/zerock/service/MemberServiceImpl.java / sendSchoolEmailCode

실제 구현이 생성한 인증번호와 이메일 주소를 info 로그에 출력한다. 문서에는 런타임 값이 없으며 로그를 수집하지 않았다. 코드는 수정하지 않았다.

### 존재하지 않는 댓글 삭제 시 null 역참조

src/main/java/org/zerock/service/ReplyServiceImpl.java / remove

mapper.read(rno)의 null 여부 확인 없이 vo.getBno()를 호출한다. 존재하지 않는 댓글 번호이면 NullPointerException이 발생할 수 있는 분기가 확인된다. 코드는 수정하지 않았다.


## 추가 분석·표기

- JavaScript/JSP 명명 함수: 53개. 익명 콜백·화살표 함수는 원문과 이벤트 위치로 분석했다.
- 멤버 변수 273개는 다중 변수 선언을 포함한 267개 주석 블록으로 설명했다.
- Doxygen Java 파서가 익명 클래스 주석을 바깥 메서드에 연결하는 한계가 있어 해당 주석만 입력 필터에서 일반 주석으로 제공한다. 원본 Javadoc은 유지하며 익명 클래스 메서드 상세는 보충 HTML에서 제공한다.
- 일반 사용자용 독립 인기 메뉴 기능, 범용 메뉴 CRUD 화면, sample/* Controller는 확인되지 않는다.


## 최종 산출물 검증

- HTML 832개 검사: 깨진 파일 링크 0개, 없는 앵커 0개.
- UTF-8 해석 오류 0개, 대체문자 포함 파일 0개, 외부 자산 0개.
- 검색 검증: 통과 (클래스·메서드·변수·패키지·파일 및 검색 결과 없음).
- 민감정보 패턴 검사: 0개, 테스트 문자열 필터 통과.
- Doxygen 경고: 0줄. Doxygen이 추가 생성한 호출·피호출·상속·협력·의존 SVG 487개.
- 헤드리스 Chrome: {"status":"완료","nativeTitle":"학교식당 리뷰 시스템: 학교식당 리뷰 시스템","searchResults":18,"classMethods":14,"inlineGraphs":28,"sourceLines":288,"errors":[]}.
- 실행 코드·이름·시그니처·SQL·설정 변경 없음. Java 주석과 문서·문서 생성 도구만 변경했다.
