# 구현 기능 분석

## 로그인·로그아웃

- 상태: 구현
- 처리 계층: CommonController, CustomUserDetailsService, CustomUser, AdminRoleRefreshFilter
- 데이터: MemberMapper → tbl_member / tbl_member_auth; remember-me 데이터 소스
- 화면·스크립트: customLogin.jsp, customLogout.jsp

Spring Security 폼 인증 → DB 회원·권한 로드 → BCrypt 검증 → /main. 로그아웃 필터가 세션과 쿠키를 무효화한다. XML에 logout 요소가 두 번 선언되어 있어 실제 배포 설정 검증이 필요하다.

## 회원가입·학생 인증

- 상태: 구현
- 처리 계층: MemberController → MemberServiceImpl → MemberMapper
- 데이터: MemberVO, AuthVO; tbl_member / tbl_member_auth
- 화면·스크립트: customSignup.jsp

학교 도메인 검사 → 6자리 코드 메일 발송 → 세션 코드 대조 → 입력·중복·인증 상태 검사 → 비밀번호 인코딩 및 ROLE_USER 등록. 메일 발송 실패는 mail_error.

## 회원 권한 관리

- 상태: 구현
- 처리 계층: UserManagementController → UserManagementService → JdbcTemplate
- 데이터: tbl_member / tbl_member_auth; Writing 열거형
- 화면·스크립트: admin-users.jsp

관리자 URL 보호 → 회원 검색 → 관리자 재확인·자기 관리자 해제 차단 → 테이블 잠금 후 권한/작성 제한 갱신. 회수된 관리자 세션은 필터가 무효화한다.

## 음식 메뉴 관리·카테고리

- 상태: 구현(조회·수집·분류 확정·실제 메뉴 보정)
- 처리 계층: CategoryController → MenuServiceImpl → MenuMapper; AdminMenuCategoryController → AdminMenuCategoryMapper
- 데이터: MenuVO, MenuCategory, PendingMenuVO; tbl_menu / tbl_daily_diet
- 화면·스크립트: category.jsp, admin-menu-categories.jsp, menu-category.js

일반 카테고리 조회와 관리자 분류 확정이 존재한다. 독립적인 범용 메뉴 CRUD 화면은 확인되지 않는다. 코드는 MAIN/SIDE/DESSERT/DRINK/ETC를 사용한다.

## 당일·익일 식단 조회

- 상태: 구현
- 처리 계층: HomeController → SchoolMenuWeek → SchoolMenuImport; DailyDietServiceImpl → DailyDietMapper
- 데이터: DailyDietVO; tbl_daily_diet / tbl_menu / tbl_bookmark
- 화면·스크립트: main.jsp, home-menu.js

/main → 서울 기준 날짜로 수집 갱신 시도 → DB 날짜 오프셋 0, 1 조회. 실패 시 메뉴 오류 메시지 또는 기존 데이터 이용. 수집기는 외부 학교 홈페이지에 의존하지만 이번 분석에서는 접속하지 않았다.

## 공지 메뉴와 실제 제공 메뉴 비교

- 상태: 구현
- 처리 계층: ActualMenuController → ActualMenuService → JdbcTemplate
- 데이터: DailyDietVO; tbl_daily_diet / tbl_menu
- 화면·스크립트: main.jsp, actual-menu.js

당일 식단의 공지·실제 메뉴를 비교한다. 변경 시 기존 메뉴 번호를 대조하고 잠금·중복 검사 후 actual_menu_id와 is_matched 갱신. 관리자 인가는 컨트롤러 애너테이션 및 /admin URL 규칙에 따른다.

## 메뉴 별점·리뷰

- 상태: 구현
- 처리 계층: MenuController / MenuPopupReviewController → MenuReviewServiceImpl → MenuReviewMapper, MenuMapper
- 데이터: MenuReviewVO/Page/Summary, MenuVO; tbl_menu_review / tbl_menu / tbl_member
- 화면·스크립트: menu/popup.jsp, menu-popup.js, star-rating.js

읽기는 공개. 쓰기는 로그인·작성 제한 검사 → 별점 1~5·본문 코드포인트 1000자 검증 → 메뉴 행 잠금. 하루 중복 방지, 당일 본인 수정, 본인/관리자 삭제, 평균 갱신이 트랜잭션으로 처리된다. 400/401/403/404/409 및 서버 오류를 구분한다.

## 당일 끼니별 학식 리뷰

- 상태: 구현
- 처리 계층: DailyReviewController → DailyReviewServiceImpl → DailyReviewMapper; BoardController → BoardServiceImpl → BoardMapper
- 데이터: DailyReviewVO/Page/Summary; tbl_daily_review / tbl_daily_diet / tbl_member
- 화면·스크립트: includes/daily-reviews.jsp, board/reviews.jsp, daily-review.js

DB 기준 당일·BREAKFAST/LUNCH별 조회. 회원 행 잠금 후 같은 날 같은 끼니 중복 방지, 당일 수정 및 본인/관리자 삭제. 메뉴별 리뷰와 별도 테이블이며 메뉴 평균을 변경하지 않는다.

## 선호 메뉴·북마크

- 상태: 구현
- 처리 계층: BookmarkController → BookmarkServiceImpl → BookmarkMapper, MenuMapper; PreferredMenuController → PreferredMenuMapper
- 데이터: BookmarkVO/Status, PreferredMenuVO; tbl_bookmark / tbl_menu / tbl_daily_diet
- 화면·스크립트: category.jsp, admin-preferred-menus.jsp, menu-category.js

북마크 쓰기는 로그인·메뉴 행 잠금·멱등 처리 및 실제 개수 재집계. 홈은 북마크 상태 표시. 관리자 선호 메뉴 화면은 카테고리·평점 구간·최근/이름/북마크 정렬과 페이지 크기를 적용한다.

## 게시판

- 상태: 구현
- 처리 계층: BoardController → BoardServiceImpl → BoardMapper, BoardAttachMapper, ReplyMapper
- 데이터: BoardVO, BoardAttachVO, Criteria, PageDTO; tbl_board / tbl_attach / tbl_reply
- 화면·스크립트: board/list.jsp, get.jsp, register.jsp, modify.jsp

목록/검색/페이징/등록/수정/삭제를 제공한다. 삭제는 DB 작성자 또는 관리자 확인 후 댓글·첨부를 먼저 삭제한다. 수정 인가는 요청 writer 비교라는 별도 결함 보고를 참조한다.

## 댓글

- 상태: 구현
- 처리 계층: ReplyController → ReplyServiceImpl → ReplyMapper, BoardMapper
- 데이터: ReplyVO, ReplyPageDTO; tbl_reply / tbl_board
- 화면·스크립트: board/get.jsp, reply.js

댓글 목록·등록·수정·삭제. 등록/삭제 시 게시글 댓글 수를 같은 트랜잭션에서 갱신한다. 작성 제한 및 메서드 인가 애너테이션은 요청 문서에 수록한다.

## 파일 첨부·업로드

- 상태: 구현
- 처리 계층: UploadController; BoardController → BoardServiceImpl → BoardAttachMapper
- 데이터: AttachFileDTO, BoardAttachVO; tbl_attach 및 서버 파일시스템
- 화면·스크립트: board/register.jsp, board/modify.jsp

멀티파트 파일 저장·UUID 이름·썸네일 생성·표시·다운로드·삭제를 제공한다. 서버 업로드 경로는 코드에 고정되어 있다. 범용 업로드 화면의 반환 뷰가 실제 존재하는지는 파일 목록과 대조해야 한다.

## 마이페이지

- 상태: 구현
- 처리 계층: MemberController → MemberService / MenuService / MenuReviewService / BoardService / ReplyService
- 데이터: MemberVO 및 북마크·리뷰·게시글·댓글 VO
- 화면·스크립트: mypage.jsp, mypageEdit.jsp

로그인 사용자 기준 자료 조회. 목록별 예외는 개별 기록하고 빈 목록 유지. 이름·선택적 비밀번호 수정 및 로그인 세션 표시 이름 동기화.

## 관리자 페이지·서버 상태·접속자 수

- 상태: 구현
- 처리 계층: AdminController → SessionListener
- 데이터: ServletContext의 원자적 활성 세션 수; Runtime 메모리 사용률
- 화면·스크립트: admin.jsp, admin-status.js

/admin/status에서 no-store 응답. 사용 메모리/최대 메모리 90% 이상이면 BUSY, 아니면 NORMAL. 접속자 수는 사람·동시 요청 수가 아니라 살아 있는 HTTP 세션 수이다.

## 인기 메뉴 조회

- 상태: 부분 구현
- 처리 계층: PreferredMenuController → PreferredMenuMapper
- 데이터: PreferredMenuVO; tbl_menu / tbl_daily_diet
- 화면·스크립트: admin-preferred-menus.jsp

관리자 선호 메뉴의 북마크 정렬은 구현되어 있다. 일반 사용자용 독립적인 인기 메뉴 API/화면은 확인되지 않는다.

## 콘텐츠 신고

- 상태: 구현
- 처리 계층: ContentReportController → JdbcTemplate
- 데이터: Target 열거형; tbl_content_report와 신고 대상 테이블
- 화면·스크립트: report-form.jsp, admin-reports.jsp, admin-report-original.jsp

로그인 사용자만 신고. 본인 글·없는 글·중복 신고를 제한하고 기타 사유 길이를 검사한다. 관리자가 신고 목록과 원문 위치를 조회한다.