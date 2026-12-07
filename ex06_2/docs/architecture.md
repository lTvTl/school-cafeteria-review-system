# 전체 구조

Java 8 대상 Maven WAR, Spring MVC·Security 5.2.7.RELEASE, MyBatis 3.4.6, Oracle, JSP/JSTL, Lombok, Jsoup를 사용한다.

브라우저 → Spring Security 필터 → Controller → Service 또는 직접 Mapper/JdbcTemplate → Oracle → JSP/JSON 응답 구조다. Controller에서 직접 SQL을 실행하는 ContentReportController도 존재하므로 모든 요청이 Service를 거친다고 가정하지 않는다. 학교 식단은 SchoolMenuWeek가 Jsoup로 읽고 SchoolMenuImport가 저장한다.

- org.zerock.controller: ActualMenuController, AdminController, AdminMenuCategoryController, BoardController, BookmarkController, CategoryController, CommonController, ContentReportController, Target, DailyReviewController, HomeController, MemberController, MenuController, MenuPopupReviewController, PreferredMenuController, ReplyController, UploadController, UserManagementController, AdminControllerTests, BookmarkControllerTest, CategoryControllerTest, DailyReviewControllerTest, HomeControllerTests, MenuControllerTest
- org.zerock.domain: AttachFileDTO, AuthVO, BoardAttachVO, BoardVO, BookmarkStatus, BookmarkVO, Criteria, DailyDietVO, DailyReviewPage, DailyReviewSummary, DailyReviewVO, MemberVO, MenuCategory, MenuReviewPage, MenuReviewSummary, MenuReviewVO, MenuVO, PageDTO, PendingMenuVO, PreferredMenuVO, ReplyPageDTO, ReplyVO
- org.zerock.listener: SessionListener, SessionListenerTests
- org.zerock.mapper: AdminMenuCategoryMapper, BoardAttachMapper, BoardMapper, BookmarkMapper, DailyDietMapper, DailyReviewMapper, MemberMapper, MenuMapper, MenuReviewMapper, PreferredMenuMapper, ReplyMapper, BookmarkMapperXmlTest, DailyDietMapperTests, DailyReviewMapperXmlTest, MenuMapperXmlTest, MenuReviewMapperTests, MenuReviewMapperXmlTest
- org.zerock.menu: StubMenuMapper
- org.zerock.security: AdminRoleRefreshFilter, CustomAccessDeniedHandler, CustomLoginSuccessHandler, CustomNoOpPasswordEncoder, CustomUserDetailsService, MemberTests, MenuReviewSecurityTests
- org.zerock.security.domain: CustomUser
- org.zerock.service: ActualMenuService, BoardService, BoardServiceImpl, BookmarkService, BookmarkServiceImpl, DailyDietService, DailyDietServiceImpl, DailyReviewService, DailyReviewServiceImpl, MemberService, MemberServiceImpl, MenuReviewService, MenuReviewServiceImpl, MenuService, MenuServiceImpl, ReplyService, ReplyServiceImpl, SchoolMenuImport, SchoolMenuWeek, UserManagementService, Writing, BookmarkBrowserIT, BookmarkOracleIT, BookmarkServiceTest, DailyReviewBrowserIT, DailyReviewOracleIT, DailyReviewServiceTest, MenuReviewHttpIT, Response, Client, MenuReviewOracleIT, MenuReviewServiceTest, MenuServiceTest

![전체 구조](diagrams/system.svg)

![패키지](diagrams/packages.svg)

상속·구현·필드 참조·호출을 근거로 관계를 생성한다. 집합/합성은 객체 소유권·생명주기를 증명할 수 없어 구분하지 않는다. DI 호출은 인터페이스 선언까지 확인하며 런타임 구현체를 확정하지 않는다. 세션 수는 사용자 수와 같지 않다.
