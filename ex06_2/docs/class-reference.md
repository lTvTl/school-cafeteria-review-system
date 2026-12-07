# 클래스 참조

## org.zerock.controller.ActualMenuController

실제 제공 메뉴 보정 요청을 처리하는 컨트롤러. 패키지 org.zerock.controller. 운영 소스에 선언되어 있다.

- 파일: src/main/java/org/zerock/controller/ActualMenuController.java:15
- 필드: menus: ActualMenuService
- [HTML 상세](doxygen/html/analysis/class-org_zerock_controller_ActualMenuController.html)

## org.zerock.controller.AdminController

관리자 서버 상태 요청을 처리하는 컨트롤러. 패키지 org.zerock.controller. 운영 소스에 선언되어 있다.

- 파일: src/main/java/org/zerock/controller/AdminController.java:20
- 필드: 없음
- [HTML 상세](doxygen/html/analysis/class-org_zerock_controller_AdminController.html)

## org.zerock.controller.AdminMenuCategoryController

수집 메뉴 카테고리 확정 요청을 처리하는 컨트롤러. 패키지 org.zerock.controller. 운영 소스에 선언되어 있다.

- 파일: src/main/java/org/zerock/controller/AdminMenuCategoryController.java:27
- 필드: OPTIONS: List<MenuCategory>, mapper: AdminMenuCategoryMapper, schoolMenuWeek: SchoolMenuWeek
- [HTML 상세](doxygen/html/analysis/class-org_zerock_controller_AdminMenuCategoryController.html)

## org.zerock.controller.BoardController

게시판과 게시판 학식 리뷰 요청을 처리하는 컨트롤러. 패키지 org.zerock.controller. 운영 소스에 선언되어 있다. Lombok 생성 멤버는 소스에 명시된 메서드 집계에서 제외한다.

- 파일: src/main/java/org/zerock/controller/BoardController.java:39
- 필드: service: BoardService
- [HTML 상세](doxygen/html/analysis/class-org_zerock_controller_BoardController.html)

## org.zerock.controller.BookmarkController

메뉴 북마크 요청을 처리하는 컨트롤러. 패키지 org.zerock.controller. 운영 소스에 선언되어 있다.

- 파일: src/main/java/org/zerock/controller/BookmarkController.java:22
- 필드: log: Logger, service: BookmarkService
- [HTML 상세](doxygen/html/analysis/class-org_zerock_controller_BookmarkController.html)

## org.zerock.controller.CategoryController

음식 카테고리 요청을 처리하는 컨트롤러. 패키지 org.zerock.controller. 운영 소스에 선언되어 있다. Lombok 생성 멤버는 소스에 명시된 메서드 집계에서 제외한다.

- 파일: src/main/java/org/zerock/controller/CategoryController.java:25
- 필드: service: MenuService
- [HTML 상세](doxygen/html/analysis/class-org_zerock_controller_CategoryController.html)

## org.zerock.controller.CommonController

로그인·로그아웃 및 접근 거부 화면 요청을 처리하는 컨트롤러. 패키지 org.zerock.controller. 운영 소스에 선언되어 있다.

- 파일: src/main/java/org/zerock/controller/CommonController.java:16
- 필드: 없음
- [HTML 상세](doxygen/html/analysis/class-org_zerock_controller_CommonController.html)

## org.zerock.controller.ContentReportController

콘텐츠 신고와 원문 조회 요청을 처리하는 컨트롤러. 패키지 org.zerock.controller. 운영 소스에 선언되어 있다.

- 파일: src/main/java/org/zerock/controller/ContentReportController.java:20
- 필드: REASONS: List<String>, db: JdbcTemplate
- [HTML 상세](doxygen/html/analysis/class-org_zerock_controller_ContentReportController.html)

## org.zerock.controller.ContentReportController.Target

신고 대상별 SQL 조회 범위 값을 정의하는 열거형. 패키지 org.zerock.controller. 운영 소스에 선언되어 있다.

- 파일: src/main/java/org/zerock/controller/ContentReportController.java:28
- 필드: REPLY: Target, BOARD: Target, MENU: Target, DAILY: Target, label: String, source: String, reportableSource: String
- [HTML 상세](doxygen/html/analysis/class-org_zerock_controller_ContentReportController_Target.html)

## org.zerock.controller.DailyReviewController

당일 끼니별 학식 리뷰 요청을 처리하는 컨트롤러. 패키지 org.zerock.controller. 운영 소스에 선언되어 있다.

- 파일: src/main/java/org/zerock/controller/DailyReviewController.java:20
- 필드: log: Logger, service: DailyReviewService
- [HTML 상세](doxygen/html/analysis/class-org_zerock_controller_DailyReviewController.html)

## org.zerock.controller.HomeController

오늘·내일 식단과 메인 화면 요청을 처리하는 컨트롤러. 패키지 org.zerock.controller. 운영 소스에 선언되어 있다.

- 파일: src/main/java/org/zerock/controller/HomeController.java:34
- 필드: dailyDietService: DailyDietService, dailyReviewService: DailyReviewService, schoolMenuWeek: SchoolMenuWeek, logger: Logger
- [HTML 상세](doxygen/html/analysis/class-org_zerock_controller_HomeController.html)

## org.zerock.controller.MemberController

회원가입·학생 메일 인증·회원 정보 요청을 처리하는 컨트롤러. 패키지 org.zerock.controller. 운영 소스에 선언되어 있다.

- 파일: src/main/java/org/zerock/controller/MemberController.java:39
- 필드: UNIV_EMAIL_REGEX: String, memberService: MemberService, menuReviewService: MenuReviewService, menuService: MenuService, boardService: BoardService, replyService: ReplyService
- [HTML 상세](doxygen/html/analysis/class-org_zerock_controller_MemberController.html)

## org.zerock.controller.MenuController

음식 메뉴 조회 요청을 처리하는 컨트롤러. 패키지 org.zerock.controller. 운영 소스에 선언되어 있다.

- 파일: src/main/java/org/zerock/controller/MenuController.java:18
- 필드: service: MenuReviewService
- [HTML 상세](doxygen/html/analysis/class-org_zerock_controller_MenuController.html)

## org.zerock.controller.MenuPopupReviewController

메뉴 팝업 리뷰 변경 요청을 처리하는 컨트롤러. 패키지 org.zerock.controller. 운영 소스에 선언되어 있다.

- 파일: src/main/java/org/zerock/controller/MenuPopupReviewController.java:20
- 필드: log: Logger, service: MenuReviewService
- [HTML 상세](doxygen/html/analysis/class-org_zerock_controller_MenuPopupReviewController.html)

## org.zerock.controller.PreferredMenuController

관리자 선호 메뉴 조회 요청을 처리하는 컨트롤러. 패키지 org.zerock.controller. 운영 소스에 선언되어 있다.

- 파일: src/main/java/org/zerock/controller/PreferredMenuController.java:19
- 필드: mapper: PreferredMenuMapper
- [HTML 상세](doxygen/html/analysis/class-org_zerock_controller_PreferredMenuController.html)

## org.zerock.controller.ReplyController

게시판 댓글 요청을 처리하는 컨트롤러. 패키지 org.zerock.controller. 운영 소스에 선언되어 있다. Lombok 생성 멤버는 소스에 명시된 메서드 집계에서 제외한다.

- 파일: src/main/java/org/zerock/controller/ReplyController.java:31
- 필드: service: ReplyService
- [HTML 상세](doxygen/html/analysis/class-org_zerock_controller_ReplyController.html)

## org.zerock.controller.UploadController

첨부파일 업로드·다운로드 요청을 처리하는 컨트롤러. 패키지 org.zerock.controller. 운영 소스에 선언되어 있다.

- 파일: src/main/java/org/zerock/controller/UploadController.java:42
- 필드: 없음
- [HTML 상세](doxygen/html/analysis/class-org_zerock_controller_UploadController.html)

## org.zerock.controller.UserManagementController

회원 권한과 작성 제한 요청을 처리하는 컨트롤러. 패키지 org.zerock.controller. 운영 소스에 선언되어 있다.

- 파일: src/main/java/org/zerock/controller/UserManagementController.java:19
- 필드: users: UserManagementService
- [HTML 상세](doxygen/html/analysis/class-org_zerock_controller_UserManagementController.html)

## org.zerock.domain.AttachFileDTO

업로드 결과 데이터를 전달하는 객체. 패키지 org.zerock.domain. 운영 소스에 선언되어 있다. Lombok 생성 멤버는 소스에 명시된 메서드 집계에서 제외한다.

- 파일: src/main/java/org/zerock/domain/AttachFileDTO.java:11
- 필드: fileName: String, uploadPath: String, uuid: String, image: boolean
- [HTML 상세](doxygen/html/analysis/class-org_zerock_domain_AttachFileDTO.html)

## org.zerock.domain.AuthVO

회원 권한 데이터를 전달하는 객체. 패키지 org.zerock.domain. 운영 소스에 선언되어 있다. Lombok 생성 멤버는 소스에 명시된 메서드 집계에서 제외한다.

- 파일: src/main/java/org/zerock/domain/AuthVO.java:11
- 필드: userid: String, auth: String
- [HTML 상세](doxygen/html/analysis/class-org_zerock_domain_AuthVO.html)

## org.zerock.domain.BoardAttachVO

게시글 첨부파일 데이터를 전달하는 객체. 패키지 org.zerock.domain. 운영 소스에 선언되어 있다. Lombok 생성 멤버는 소스에 명시된 메서드 집계에서 제외한다.

- 파일: src/main/java/org/zerock/domain/BoardAttachVO.java:11
- 필드: uuid: String, uploadPath: String, fileName: String, fileType: boolean, bno: Long
- [HTML 상세](doxygen/html/analysis/class-org_zerock_domain_BoardAttachVO.html)

## org.zerock.domain.BoardVO

게시판과 게시판 학식 리뷰 데이터를 전달하는 객체. 패키지 org.zerock.domain. 운영 소스에 선언되어 있다. Lombok 생성 멤버는 소스에 명시된 메서드 집계에서 제외한다.

- 파일: src/main/java/org/zerock/domain/BoardVO.java:16
- 필드: bno: Long, title: String, content: String, writer: String, writerName: String, regdate: Date, updateDate: Date, replyCnt: int, attachList: List<BoardAttachVO>
- [HTML 상세](doxygen/html/analysis/class-org_zerock_domain_BoardVO.html)

## org.zerock.domain.BookmarkStatus

북마크 변경 결과 데이터를 전달하는 객체. 패키지 org.zerock.domain. 운영 소스에 선언되어 있다. Lombok 생성 멤버는 소스에 명시된 메서드 집계에서 제외한다.

- 파일: src/main/java/org/zerock/domain/BookmarkStatus.java:11
- 필드: menuId: Long, bookmarked: boolean, bookmarkCnt: int
- [HTML 상세](doxygen/html/analysis/class-org_zerock_domain_BookmarkStatus.html)

## org.zerock.domain.BookmarkVO

메뉴 북마크 데이터를 전달하는 객체. 패키지 org.zerock.domain. 운영 소스에 선언되어 있다. Lombok 생성 멤버는 소스에 명시된 메서드 집계에서 제외한다.

- 파일: src/main/java/org/zerock/domain/BookmarkVO.java:11
- 필드: bookmarkId: Long, userid: String, menuId: Long, regDate: Date
- [HTML 상세](doxygen/html/analysis/class-org_zerock_domain_BookmarkVO.html)

## org.zerock.domain.Criteria

페이지 번호·페이지 크기·검색 조건 기능을 담당하는 클래스. 패키지 org.zerock.domain. 운영 소스에 선언되어 있다. Lombok 생성 멤버는 소스에 명시된 메서드 집계에서 제외한다.

- 파일: src/main/java/org/zerock/domain/Criteria.java:15
- 필드: pageNum: int, amount: int, type: String, keyword: String
- [HTML 상세](doxygen/html/analysis/class-org_zerock_domain_Criteria.html)

## org.zerock.domain.DailyDietVO

DailyDiet 데이터를 전달하는 객체. 패키지 org.zerock.domain. 운영 소스에 선언되어 있다. Lombok 생성 멤버는 소스에 명시된 메서드 집계에서 제외한다.

- 파일: src/main/java/org/zerock/domain/DailyDietVO.java:11
- 필드: dietId: Long, serveDate: Date, mealTime: String, plannedMenuId: Long, actualMenuId: Long, isMatched: String, menuName: String, category: String, plannedMenuName: String, bookmarked: boolean
- [HTML 상세](doxygen/html/analysis/class-org_zerock_domain_DailyDietVO.html)

## org.zerock.domain.DailyReviewPage

당일 리뷰 페이지 데이터를 전달하는 객체. 패키지 org.zerock.domain. 운영 소스에 선언되어 있다. Lombok 생성 멤버는 소스에 명시된 메서드 집계에서 제외한다.

- 파일: src/main/java/org/zerock/domain/DailyReviewPage.java:14
- 필드: serveDate: Date, summary: DailyReviewSummary, reviews: List<DailyReviewVO>, ownReview: DailyReviewVO, page: int, totalPages: int
- [HTML 상세](doxygen/html/analysis/class-org_zerock_domain_DailyReviewPage.html)

## org.zerock.domain.DailyReviewSummary

당일 리뷰 별점 집계 데이터를 전달하는 객체. 패키지 org.zerock.domain. 운영 소스에 선언되어 있다. Lombok 생성 멤버는 소스에 명시된 메서드 집계에서 제외한다.

- 파일: src/main/java/org/zerock/domain/DailyReviewSummary.java:10
- 필드: avgRating: double, reviewCount: int, star1: int, star2: int, star3: int, star4: int, star5: int
- [HTML 상세](doxygen/html/analysis/class-org_zerock_domain_DailyReviewSummary.html)

## org.zerock.domain.DailyReviewVO

당일 끼니별 학식 리뷰 데이터를 전달하는 객체. 패키지 org.zerock.domain. 운영 소스에 선언되어 있다. Lombok 생성 멤버는 소스에 명시된 메서드 집계에서 제외한다.

- 파일: src/main/java/org/zerock/domain/DailyReviewVO.java:11
- 필드: dailyReviewId: Long, serveDate: Date, mealTime: String, userid: String, userName: String, starScore: Integer, reviewText: String, regDate: Date, updateDate: Date, editable: boolean
- [HTML 상세](doxygen/html/analysis/class-org_zerock_domain_DailyReviewVO.html)

## org.zerock.domain.MemberVO

회원가입·학생 메일 인증·회원 정보 데이터를 전달하는 객체. 패키지 org.zerock.domain. 운영 소스에 선언되어 있다. Lombok 생성 멤버는 소스에 명시된 메서드 집계에서 제외한다.

- 파일: src/main/java/org/zerock/domain/MemberVO.java:13
- 필드: userid: String, userpw: String, userName: String, enabled: boolean, regDate: Date, updateDate: Date, authList: List<AuthVO>
- [HTML 상세](doxygen/html/analysis/class-org_zerock_domain_MemberVO.html)

## org.zerock.domain.MenuCategory

메뉴 카테고리 코드 값을 정의하는 열거형. 패키지 org.zerock.domain. 운영 소스에 선언되어 있다.

- 파일: src/main/java/org/zerock/domain/MenuCategory.java:11
- 필드: MAIN: MenuCategory, SIDE: MenuCategory, DESSERT: MenuCategory, DRINK: MenuCategory, ETC: MenuCategory, label: String
- [HTML 상세](doxygen/html/analysis/class-org_zerock_domain_MenuCategory.html)

## org.zerock.domain.MenuReviewPage

메뉴 리뷰 페이지 데이터를 전달하는 객체. 패키지 org.zerock.domain. 운영 소스에 선언되어 있다. Lombok 생성 멤버는 소스에 명시된 메서드 집계에서 제외한다.

- 파일: src/main/java/org/zerock/domain/MenuReviewPage.java:13
- 필드: menu: MenuVO, summary: MenuReviewSummary, reviews: List<MenuReviewVO>, page: int, totalPages: int
- [HTML 상세](doxygen/html/analysis/class-org_zerock_domain_MenuReviewPage.html)

## org.zerock.domain.MenuReviewSummary

메뉴 리뷰 별점 집계 데이터를 전달하는 객체. 패키지 org.zerock.domain. 운영 소스에 선언되어 있다. Lombok 생성 멤버는 소스에 명시된 메서드 집계에서 제외한다.

- 파일: src/main/java/org/zerock/domain/MenuReviewSummary.java:10
- 필드: menuId: Long, avgRating: double, reviewCount: int, star1: int, star2: int, star3: int, star4: int, star5: int
- [HTML 상세](doxygen/html/analysis/class-org_zerock_domain_MenuReviewSummary.html)

## org.zerock.domain.MenuReviewVO

음식별 별점과 리뷰 데이터를 전달하는 객체. 패키지 org.zerock.domain. 운영 소스에 선언되어 있다. Lombok 생성 멤버는 소스에 명시된 메서드 집계에서 제외한다.

- 파일: src/main/java/org/zerock/domain/MenuReviewVO.java:11
- 필드: reviewId: Long, menuId: Long, menuName: String, dietId: Long, userid: String, userName: String, starScore: Integer, reviewText: String, regDate: Date, updateDate: Date, editable: boolean
- [HTML 상세](doxygen/html/analysis/class-org_zerock_domain_MenuReviewVO.html)

## org.zerock.domain.MenuVO

음식 메뉴 조회 데이터를 전달하는 객체. 패키지 org.zerock.domain. 운영 소스에 선언되어 있다. Lombok 생성 멤버는 소스에 명시된 메서드 집계에서 제외한다.

- 파일: src/main/java/org/zerock/domain/MenuVO.java:12
- 필드: menuId: Long, menuName: String, category: String, avgRating: Double, bookmarkCnt: int, bookmarked: boolean, regDate: Date
- [HTML 상세](doxygen/html/analysis/class-org_zerock_domain_MenuVO.html)

## org.zerock.domain.PageDTO

게시판 페이지 범위 데이터를 전달하는 객체. 패키지 org.zerock.domain. 운영 소스에 선언되어 있다. Lombok 생성 멤버는 소스에 명시된 메서드 집계에서 제외한다.

- 파일: src/main/java/org/zerock/domain/PageDTO.java:13
- 필드: startPage: int, endPage: int, prev: boolean, next: boolean, total: int, cri: Criteria
- [HTML 상세](doxygen/html/analysis/class-org_zerock_domain_PageDTO.html)

## org.zerock.domain.PendingMenuVO

카테고리 미확정 메뉴 데이터를 전달하는 객체. 패키지 org.zerock.domain. 운영 소스에 선언되어 있다. 상위 타입 MenuVO. Lombok 생성 멤버는 소스에 명시된 메서드 집계에서 제외한다.

- 파일: src/main/java/org/zerock/domain/PendingMenuVO.java:11
- 필드: firstDay: String, servings: String
- [HTML 상세](doxygen/html/analysis/class-org_zerock_domain_PendingMenuVO.html)

## org.zerock.domain.PreferredMenuVO

선호 메뉴와 최근 제공일 데이터를 전달하는 객체. 패키지 org.zerock.domain. 운영 소스에 선언되어 있다. 상위 타입 MenuVO. Lombok 생성 멤버는 소스에 명시된 메서드 집계에서 제외한다.

- 파일: src/main/java/org/zerock/domain/PreferredMenuVO.java:12
- 필드: lastServed: Date
- [HTML 상세](doxygen/html/analysis/class-org_zerock_domain_PreferredMenuVO.html)

## org.zerock.domain.ReplyPageDTO

댓글 개수와 목록 데이터를 전달하는 객체. 패키지 org.zerock.domain. 운영 소스에 선언되어 있다. Lombok 생성 멤버는 소스에 명시된 메서드 집계에서 제외한다.

- 파일: src/main/java/org/zerock/domain/ReplyPageDTO.java:15
- 필드: replyCnt: int, list: List<ReplyVO>
- [HTML 상세](doxygen/html/analysis/class-org_zerock_domain_ReplyPageDTO.html)

## org.zerock.domain.ReplyVO

게시판 댓글 데이터를 전달하는 객체. 패키지 org.zerock.domain. 운영 소스에 선언되어 있다. Lombok 생성 멤버는 소스에 명시된 메서드 집계에서 제외한다.

- 파일: src/main/java/org/zerock/domain/ReplyVO.java:13
- 필드: rno: Long, bno: Long, reply: String, replyer: String, replyerName: String, replyDate: Date, updateDate: Date
- [HTML 상세](doxygen/html/analysis/class-org_zerock_domain_ReplyVO.html)

## org.zerock.listener.SessionListener

애플리케이션별 활성 세션 집계 기능을 담당하는 클래스. 패키지 org.zerock.listener. 운영 소스에 선언되어 있다. 구현 인터페이스: ServletContextListener, HttpSessionListener.

- 파일: src/main/java/org/zerock/listener/SessionListener.java:15
- 필드: 없음
- [HTML 상세](doxygen/html/analysis/class-org_zerock_listener_SessionListener.html)

## org.zerock.mapper.AdminMenuCategoryMapper

수집 메뉴 카테고리 확정 계약을 선언하는 인터페이스. 패키지 org.zerock.mapper. 운영 소스에 선언되어 있다.

- 파일: src/main/java/org/zerock/mapper/AdminMenuCategoryMapper.java:12
- 필드: 없음
- [HTML 상세](doxygen/html/analysis/class-org_zerock_mapper_AdminMenuCategoryMapper.html)

## org.zerock.mapper.BoardAttachMapper

BoardAttach 계약을 선언하는 인터페이스. 패키지 org.zerock.mapper. 운영 소스에 선언되어 있다.

- 파일: src/main/java/org/zerock/mapper/BoardAttachMapper.java:13
- 필드: 없음
- [HTML 상세](doxygen/html/analysis/class-org_zerock_mapper_BoardAttachMapper.html)

## org.zerock.mapper.BoardMapper

게시판과 게시판 학식 리뷰 계약을 선언하는 인터페이스. 패키지 org.zerock.mapper. 운영 소스에 선언되어 있다.

- 파일: src/main/java/org/zerock/mapper/BoardMapper.java:18
- 필드: 없음
- [HTML 상세](doxygen/html/analysis/class-org_zerock_mapper_BoardMapper.html)

## org.zerock.mapper.BookmarkMapper

메뉴 북마크 계약을 선언하는 인터페이스. 패키지 org.zerock.mapper. 운영 소스에 선언되어 있다.

- 파일: src/main/java/org/zerock/mapper/BookmarkMapper.java:12
- 필드: 없음
- [HTML 상세](doxygen/html/analysis/class-org_zerock_mapper_BookmarkMapper.html)

## org.zerock.mapper.DailyDietMapper

DailyDiet 계약을 선언하는 인터페이스. 패키지 org.zerock.mapper. 운영 소스에 선언되어 있다.

- 파일: src/main/java/org/zerock/mapper/DailyDietMapper.java:12
- 필드: 없음
- [HTML 상세](doxygen/html/analysis/class-org_zerock_mapper_DailyDietMapper.html)

## org.zerock.mapper.DailyReviewMapper

당일 끼니별 학식 리뷰 계약을 선언하는 인터페이스. 패키지 org.zerock.mapper. 운영 소스에 선언되어 있다.

- 파일: src/main/java/org/zerock/mapper/DailyReviewMapper.java:14
- 필드: 없음
- [HTML 상세](doxygen/html/analysis/class-org_zerock_mapper_DailyReviewMapper.html)

## org.zerock.mapper.MemberMapper

회원가입·학생 메일 인증·회원 정보 계약을 선언하는 인터페이스. 패키지 org.zerock.mapper. 운영 소스에 선언되어 있다.

- 파일: src/main/java/org/zerock/mapper/MemberMapper.java:11
- 필드: 없음
- [HTML 상세](doxygen/html/analysis/class-org_zerock_mapper_MemberMapper.html)

## org.zerock.mapper.MenuMapper

음식 메뉴 조회 계약을 선언하는 인터페이스. 패키지 org.zerock.mapper. 운영 소스에 선언되어 있다.

- 파일: src/main/java/org/zerock/mapper/MenuMapper.java:13
- 필드: 없음
- [HTML 상세](doxygen/html/analysis/class-org_zerock_mapper_MenuMapper.html)

## org.zerock.mapper.MenuReviewMapper

음식별 별점과 리뷰 계약을 선언하는 인터페이스. 패키지 org.zerock.mapper. 운영 소스에 선언되어 있다.

- 파일: src/main/java/org/zerock/mapper/MenuReviewMapper.java:12
- 필드: 없음
- [HTML 상세](doxygen/html/analysis/class-org_zerock_mapper_MenuReviewMapper.html)

## org.zerock.mapper.PreferredMenuMapper

관리자 선호 메뉴 조회 계약을 선언하는 인터페이스. 패키지 org.zerock.mapper. 운영 소스에 선언되어 있다.

- 파일: src/main/java/org/zerock/mapper/PreferredMenuMapper.java:12
- 필드: 없음
- [HTML 상세](doxygen/html/analysis/class-org_zerock_mapper_PreferredMenuMapper.html)

## org.zerock.mapper.ReplyMapper

게시판 댓글 계약을 선언하는 인터페이스. 패키지 org.zerock.mapper. 운영 소스에 선언되어 있다.

- 파일: src/main/java/org/zerock/mapper/ReplyMapper.java:15
- 필드: 없음
- [HTML 상세](doxygen/html/analysis/class-org_zerock_mapper_ReplyMapper.html)

## org.zerock.security.AdminRoleRefreshFilter

회수된 관리자 권한의 세션 무효화 기능을 담당하는 클래스. 패키지 org.zerock.security. 운영 소스에 선언되어 있다. 상위 타입 OncePerRequestFilter.

- 파일: src/main/java/org/zerock/security/AdminRoleRefreshFilter.java:17
- 필드: users: UserManagementService
- [HTML 상세](doxygen/html/analysis/class-org_zerock_security_AdminRoleRefreshFilter.html)

## org.zerock.security.CustomAccessDeniedHandler

인가 실패 리다이렉트 기능을 담당하는 클래스. 패키지 org.zerock.security. 운영 소스에 선언되어 있다. 구현 인터페이스: AccessDeniedHandler.

- 파일: src/main/java/org/zerock/security/CustomAccessDeniedHandler.java:19
- 필드: 없음
- [HTML 상세](doxygen/html/analysis/class-org_zerock_security_CustomAccessDeniedHandler.html)

## org.zerock.security.CustomLoginSuccessHandler

인증 성공 후 권한별 이동 기능을 담당하는 클래스. 패키지 org.zerock.security. 운영 소스에 선언되어 있다. 구현 인터페이스: AuthenticationSuccessHandler.

- 파일: src/main/java/org/zerock/security/CustomLoginSuccessHandler.java:21
- 필드: 없음
- [HTML 상세](doxygen/html/analysis/class-org_zerock_security_CustomLoginSuccessHandler.html)

## org.zerock.security.CustomNoOpPasswordEncoder

원문 비밀번호 인코더 기능을 담당하는 클래스. 패키지 org.zerock.security. 운영 소스에 선언되어 있다. 구현 인터페이스: PasswordEncoder.

- 파일: src/main/java/org/zerock/security/CustomNoOpPasswordEncoder.java:12
- 필드: 없음
- [HTML 상세](doxygen/html/analysis/class-org_zerock_security_CustomNoOpPasswordEncoder.html)

## org.zerock.security.CustomUserDetailsService

DB 기반 인증 사용자 조회 처리를 담당하는 서비스. 패키지 org.zerock.security. 운영 소스에 선언되어 있다. 구현 인터페이스: UserDetailsService.

- 파일: src/main/java/org/zerock/security/CustomUserDetailsService.java:20
- 필드: memberMapper: MemberMapper
- [HTML 상세](doxygen/html/analysis/class-org_zerock_security_CustomUserDetailsService.html)

## org.zerock.security.domain.CustomUser

회원 정보를 포함하는 인증 사용자 기능을 담당하는 클래스. 패키지 org.zerock.security.domain. 운영 소스에 선언되어 있다. 상위 타입 User. Lombok 생성 멤버는 소스에 명시된 메서드 집계에서 제외한다.

- 파일: src/main/java/org/zerock/security/domain/CustomUser.java:19
- 필드: serialVersionUID: long, member: MemberVO
- [HTML 상세](doxygen/html/analysis/class-org_zerock_security_domain_CustomUser.html)

## org.zerock.service.ActualMenuService

실제 제공 메뉴 보정 처리를 담당하는 서비스. 패키지 org.zerock.service. 운영 소스에 선언되어 있다.

- 파일: src/main/java/org/zerock/service/ActualMenuService.java:17
- 필드: jdbc: JdbcTemplate
- [HTML 상세](doxygen/html/analysis/class-org_zerock_service_ActualMenuService.html)

## org.zerock.service.BoardService

게시판과 게시판 학식 리뷰 계약을 선언하는 인터페이스. 패키지 org.zerock.service. 운영 소스에 선언되어 있다.

- 파일: src/main/java/org/zerock/service/BoardService.java:17
- 필드: 없음
- [HTML 상세](doxygen/html/analysis/class-org_zerock_service_BoardService.html)

## org.zerock.service.BoardServiceImpl

게시판과 게시판 학식 리뷰 처리를 담당하는 서비스. 패키지 org.zerock.service. 운영 소스에 선언되어 있다. 구현 인터페이스: BoardService.

- 파일: src/main/java/org/zerock/service/BoardServiceImpl.java:30
- 필드: mapper: BoardMapper, attachMapper: BoardAttachMapper, replyMapper: ReplyMapper
- [HTML 상세](doxygen/html/analysis/class-org_zerock_service_BoardServiceImpl.html)

## org.zerock.service.BookmarkService

메뉴 북마크 계약을 선언하는 인터페이스. 패키지 org.zerock.service. 운영 소스에 선언되어 있다.

- 파일: src/main/java/org/zerock/service/BookmarkService.java:12
- 필드: 없음
- [HTML 상세](doxygen/html/analysis/class-org_zerock_service_BookmarkService.html)

## org.zerock.service.BookmarkServiceImpl

메뉴 북마크 처리를 담당하는 서비스. 패키지 org.zerock.service. 운영 소스에 선언되어 있다. 구현 인터페이스: BookmarkService.

- 파일: src/main/java/org/zerock/service/BookmarkServiceImpl.java:25
- 필드: menus: MenuMapper, bookmarks: BookmarkMapper
- [HTML 상세](doxygen/html/analysis/class-org_zerock_service_BookmarkServiceImpl.html)

## org.zerock.service.DailyDietService

DailyDiet 계약을 선언하는 인터페이스. 패키지 org.zerock.service. 운영 소스에 선언되어 있다.

- 파일: src/main/java/org/zerock/service/DailyDietService.java:11
- 필드: 없음
- [HTML 상세](doxygen/html/analysis/class-org_zerock_service_DailyDietService.html)

## org.zerock.service.DailyDietServiceImpl

DailyDiet 처리를 담당하는 서비스. 패키지 org.zerock.service. 운영 소스에 선언되어 있다. 구현 인터페이스: DailyDietService. Lombok 생성 멤버는 소스에 명시된 메서드 집계에서 제외한다.

- 파일: src/main/java/org/zerock/service/DailyDietServiceImpl.java:15
- 필드: mapper: DailyDietMapper
- [HTML 상세](doxygen/html/analysis/class-org_zerock_service_DailyDietServiceImpl.html)

## org.zerock.service.DailyReviewService

당일 끼니별 학식 리뷰 계약을 선언하는 인터페이스. 패키지 org.zerock.service. 운영 소스에 선언되어 있다.

- 파일: src/main/java/org/zerock/service/DailyReviewService.java:10
- 필드: 없음
- [HTML 상세](doxygen/html/analysis/class-org_zerock_service_DailyReviewService.html)

## org.zerock.service.DailyReviewServiceImpl

당일 끼니별 학식 리뷰 처리를 담당하는 서비스. 패키지 org.zerock.service. 운영 소스에 선언되어 있다. 구현 인터페이스: DailyReviewService.

- 파일: src/main/java/org/zerock/service/DailyReviewServiceImpl.java:23
- 필드: reviews: DailyReviewMapper
- [HTML 상세](doxygen/html/analysis/class-org_zerock_service_DailyReviewServiceImpl.html)

## org.zerock.service.MemberService

회원가입·학생 메일 인증·회원 정보 계약을 선언하는 인터페이스. 패키지 org.zerock.service. 운영 소스에 선언되어 있다.

- 파일: src/main/java/org/zerock/service/MemberService.java:13
- 필드: 없음
- [HTML 상세](doxygen/html/analysis/class-org_zerock_service_MemberService.html)

## org.zerock.service.MemberServiceImpl

회원가입·학생 메일 인증·회원 정보 처리를 담당하는 서비스. 패키지 org.zerock.service. 운영 소스에 선언되어 있다. 구현 인터페이스: MemberService.

- 파일: src/main/java/org/zerock/service/MemberServiceImpl.java:24
- 필드: memberMapper: MemberMapper, pwencoder: PasswordEncoder, mailSender: JavaMailSender
- [HTML 상세](doxygen/html/analysis/class-org_zerock_service_MemberServiceImpl.html)

## org.zerock.service.MenuReviewService

음식별 별점과 리뷰 계약을 선언하는 인터페이스. 패키지 org.zerock.service. 운영 소스에 선언되어 있다.

- 파일: src/main/java/org/zerock/service/MenuReviewService.java:13
- 필드: 없음
- [HTML 상세](doxygen/html/analysis/class-org_zerock_service_MenuReviewService.html)

## org.zerock.service.MenuReviewServiceImpl

음식별 별점과 리뷰 처리를 담당하는 서비스. 패키지 org.zerock.service. 운영 소스에 선언되어 있다. 구현 인터페이스: MenuReviewService.

- 파일: src/main/java/org/zerock/service/MenuReviewServiceImpl.java:26
- 필드: menus: MenuMapper, reviews: MenuReviewMapper
- [HTML 상세](doxygen/html/analysis/class-org_zerock_service_MenuReviewServiceImpl.html)

## org.zerock.service.MenuService

음식 메뉴 조회 계약을 선언하는 인터페이스. 패키지 org.zerock.service. 운영 소스에 선언되어 있다.

- 파일: src/main/java/org/zerock/service/MenuService.java:12
- 필드: 없음
- [HTML 상세](doxygen/html/analysis/class-org_zerock_service_MenuService.html)

## org.zerock.service.MenuServiceImpl

음식 메뉴 조회 처리를 담당하는 서비스. 패키지 org.zerock.service. 운영 소스에 선언되어 있다. 구현 인터페이스: MenuService.

- 파일: src/main/java/org/zerock/service/MenuServiceImpl.java:23
- 필드: mapper: MenuMapper
- [HTML 상세](doxygen/html/analysis/class-org_zerock_service_MenuServiceImpl.html)

## org.zerock.service.ReplyService

게시판 댓글 계약을 선언하는 인터페이스. 패키지 org.zerock.service. 운영 소스에 선언되어 있다.

- 파일: src/main/java/org/zerock/service/ReplyService.java:15
- 필드: 없음
- [HTML 상세](doxygen/html/analysis/class-org_zerock_service_ReplyService.html)

## org.zerock.service.ReplyServiceImpl

게시판 댓글 처리를 담당하는 서비스. 패키지 org.zerock.service. 운영 소스에 선언되어 있다. 구현 인터페이스: ReplyService.

- 파일: src/main/java/org/zerock/service/ReplyServiceImpl.java:26
- 필드: mapper: ReplyMapper, boardMapper: BoardMapper
- [HTML 상세](doxygen/html/analysis/class-org_zerock_service_ReplyServiceImpl.html)

## org.zerock.service.SchoolMenuImport

수집 식단의 데이터베이스 저장 기능을 담당하는 클래스. 패키지 org.zerock.service. 운영 소스에 선언되어 있다.

- 파일: src/main/java/org/zerock/service/SchoolMenuImport.java:20
- 필드: jdbc: JdbcTemplate
- [HTML 상세](doxygen/html/analysis/class-org_zerock_service_SchoolMenuImport.html)

## org.zerock.service.SchoolMenuWeek

학교 홈페이지 주간 식단 수집 기능을 담당하는 클래스. 패키지 org.zerock.service. 운영 소스에 선언되어 있다.

- 파일: src/main/java/org/zerock/service/SchoolMenuWeek.java:26
- 필드: log: Logger, URL: String, importer: SchoolMenuImport, refreshedDate: LocalDate, nextFetch: long
- [HTML 상세](doxygen/html/analysis/class-org_zerock_service_SchoolMenuWeek.html)

## org.zerock.service.UserManagementService

회원 권한과 작성 제한 처리를 담당하는 서비스. 패키지 org.zerock.service. 운영 소스에 선언되어 있다.

- 파일: src/main/java/org/zerock/service/UserManagementService.java:17
- 필드: db: JdbcTemplate
- [HTML 상세](doxygen/html/analysis/class-org_zerock_service_UserManagementService.html)

## org.zerock.service.UserManagementService.Writing

작성 제한 종류별 DB 컬럼 값을 정의하는 열거형. 패키지 org.zerock.service. 운영 소스에 선언되어 있다.

- 파일: src/main/java/org/zerock/service/UserManagementService.java:25
- 필드: BOARD: Writing, REPLY: Writing, REVIEW: Writing, column: String
- [HTML 상세](doxygen/html/analysis/class-org_zerock_service_UserManagementService_Writing.html)

## org.zerock.controller.AdminControllerTests

AdminController 관련 동작을 검증하는 테스트 또는 테스트 보조 클래스. 패키지 org.zerock.controller. 테스트 소스에 선언되어 있다.

- 파일: src/test/java/org/zerock/controller/AdminControllerTests.java:20
- 필드: 없음
- [HTML 상세](doxygen/html/analysis/class-org_zerock_controller_AdminControllerTests.html)

## org.zerock.controller.BookmarkControllerTest

BookmarkController 관련 동작을 검증하는 테스트 또는 테스트 보조 클래스. 패키지 org.zerock.controller. 테스트 소스에 선언되어 있다.

- 파일: src/test/java/org/zerock/controller/BookmarkControllerTest.java:20
- 필드: mvc: MockMvc, rejected: HttpStatus, passed: Object[]
- [HTML 상세](doxygen/html/analysis/class-org_zerock_controller_BookmarkControllerTest.html)

## org.zerock.controller.CategoryControllerTest

CategoryController 관련 동작을 검증하는 테스트 또는 테스트 보조 클래스. 패키지 org.zerock.controller. 테스트 소스에 선언되어 있다.

- 파일: src/test/java/org/zerock/controller/CategoryControllerTest.java:26
- 필드: mapper: StubMenuMapper, mvc: MockMvc
- [HTML 상세](doxygen/html/analysis/class-org_zerock_controller_CategoryControllerTest.html)

## org.zerock.controller.DailyReviewControllerTest

DailyReviewController 관련 동작을 검증하는 테스트 또는 테스트 보조 클래스. 패키지 org.zerock.controller. 테스트 소스에 선언되어 있다.

- 파일: src/test/java/org/zerock/controller/DailyReviewControllerTest.java:20
- 필드: mvc: MockMvc, arguments: Object[], failure: HttpStatus
- [HTML 상세](doxygen/html/analysis/class-org_zerock_controller_DailyReviewControllerTest.html)

## org.zerock.controller.HomeControllerTests

HomeController 관련 동작을 검증하는 테스트 또는 테스트 보조 클래스. 패키지 org.zerock.controller. 테스트 소스에 선언되어 있다.

- 파일: src/test/java/org/zerock/controller/HomeControllerTests.java:24
- 필드: 없음
- [HTML 상세](doxygen/html/analysis/class-org_zerock_controller_HomeControllerTests.html)

## org.zerock.controller.MenuControllerTest

MenuController 관련 동작을 검증하는 테스트 또는 테스트 보조 클래스. 패키지 org.zerock.controller. 테스트 소스에 선언되어 있다.

- 파일: src/test/java/org/zerock/controller/MenuControllerTest.java:21
- 필드: mvc: MockMvc, failure: ResponseStatusException, mutations: int
- [HTML 상세](doxygen/html/analysis/class-org_zerock_controller_MenuControllerTest.html)

## org.zerock.listener.SessionListenerTests

SessionListener 관련 동작을 검증하는 테스트 또는 테스트 보조 클래스. 패키지 org.zerock.listener. 테스트 소스에 선언되어 있다.

- 파일: src/test/java/org/zerock/listener/SessionListenerTests.java:20
- 필드: 없음
- [HTML 상세](doxygen/html/analysis/class-org_zerock_listener_SessionListenerTests.html)

## org.zerock.mapper.BookmarkMapperXmlTest

BookmarkMapperXml 관련 동작을 검증하는 테스트 또는 테스트 보조 클래스. 패키지 org.zerock.mapper. 테스트 소스에 선언되어 있다.

- 파일: src/test/java/org/zerock/mapper/BookmarkMapperXmlTest.java:14
- 필드: 없음
- [HTML 상세](doxygen/html/analysis/class-org_zerock_mapper_BookmarkMapperXmlTest.html)

## org.zerock.mapper.DailyDietMapperTests

DailyDietMapper 관련 동작을 검증하는 테스트 또는 테스트 보조 클래스. 패키지 org.zerock.mapper. 테스트 소스에 선언되어 있다.

- 파일: src/test/java/org/zerock/mapper/DailyDietMapperTests.java:16
- 필드: 없음
- [HTML 상세](doxygen/html/analysis/class-org_zerock_mapper_DailyDietMapperTests.html)

## org.zerock.mapper.DailyReviewMapperXmlTest

DailyReviewMapperXml 관련 동작을 검증하는 테스트 또는 테스트 보조 클래스. 패키지 org.zerock.mapper. 테스트 소스에 선언되어 있다.

- 파일: src/test/java/org/zerock/mapper/DailyReviewMapperXmlTest.java:14
- 필드: 없음
- [HTML 상세](doxygen/html/analysis/class-org_zerock_mapper_DailyReviewMapperXmlTest.html)

## org.zerock.mapper.MenuMapperXmlTest

MenuMapperXml 관련 동작을 검증하는 테스트 또는 테스트 보조 클래스. 패키지 org.zerock.mapper. 테스트 소스에 선언되어 있다.

- 파일: src/test/java/org/zerock/mapper/MenuMapperXmlTest.java:21
- 필드: configuration: Configuration, PREFIX: String
- [HTML 상세](doxygen/html/analysis/class-org_zerock_mapper_MenuMapperXmlTest.html)

## org.zerock.mapper.MenuReviewMapperTests

MenuReviewMapper 관련 동작을 검증하는 테스트 또는 테스트 보조 클래스. 패키지 org.zerock.mapper. 테스트 소스에 선언되어 있다.

- 파일: src/test/java/org/zerock/mapper/MenuReviewMapperTests.java:16
- 필드: 없음
- [HTML 상세](doxygen/html/analysis/class-org_zerock_mapper_MenuReviewMapperTests.html)

## org.zerock.mapper.MenuReviewMapperXmlTest

MenuReviewMapperXml 관련 동작을 검증하는 테스트 또는 테스트 보조 클래스. 패키지 org.zerock.mapper. 테스트 소스에 선언되어 있다.

- 파일: src/test/java/org/zerock/mapper/MenuReviewMapperXmlTest.java:14
- 필드: 없음
- [HTML 상세](doxygen/html/analysis/class-org_zerock_mapper_MenuReviewMapperXmlTest.html)

## org.zerock.menu.StubMenuMapper

StubMenu 관련 동작을 검증하는 테스트 또는 테스트 보조 클래스. 패키지 org.zerock.menu. 테스트 소스에 선언되어 있다. 구현 인터페이스: MenuMapper.

- 파일: src/test/java/org/zerock/menu/StubMenuMapper.java:15
- 필드: rows: List<MenuVO>, calls: int, lastCategory: String, lastUserid: String, failure: RuntimeException
- [HTML 상세](doxygen/html/analysis/class-org_zerock_menu_StubMenuMapper.html)

## org.zerock.security.MemberTests

Member 관련 동작을 검증하는 테스트 또는 테스트 보조 클래스. 패키지 org.zerock.security. 테스트 소스에 선언되어 있다.

- 파일: src/test/java/org/zerock/security/MemberTests.java:23
- 필드: pwencoder: PasswordEncoder, ds: DataSource
- [HTML 상세](doxygen/html/analysis/class-org_zerock_security_MemberTests.html)

## org.zerock.security.MenuReviewSecurityTests

MenuReviewSecurity 관련 동작을 검증하는 테스트 또는 테스트 보조 클래스. 패키지 org.zerock.security. 테스트 소스에 선언되어 있다.

- 파일: src/test/java/org/zerock/security/MenuReviewSecurityTests.java:28
- 필드: context: GenericWebApplicationContext, filter: Filter
- [HTML 상세](doxygen/html/analysis/class-org_zerock_security_MenuReviewSecurityTests.html)

## org.zerock.service.BookmarkBrowserIT

BookmarkBrowser 관련 동작을 검증하는 테스트 또는 테스트 보조 클래스. 패키지 org.zerock.service. 테스트 소스에 선언되어 있다.

- 파일: src/test/java/org/zerock/service/BookmarkBrowserIT.java:15
- 필드: 없음
- [HTML 상세](doxygen/html/analysis/class-org_zerock_service_BookmarkBrowserIT.html)

## org.zerock.service.BookmarkOracleIT

BookmarkOracle 관련 동작을 검증하는 테스트 또는 테스트 보조 클래스. 패키지 org.zerock.service. 테스트 소스에 선언되어 있다.

- 파일: src/test/java/org/zerock/service/BookmarkOracleIT.java:28
- 필드: mapper: BookmarkMapper, diets: DailyDietMapper, fixture: MenuReviewOracleIT, service: BookmarkService, dietId: Long
- [HTML 상세](doxygen/html/analysis/class-org_zerock_service_BookmarkOracleIT.html)

## org.zerock.service.BookmarkServiceTest

BookmarkService 관련 동작을 검증하는 테스트 또는 테스트 보조 클래스. 패키지 org.zerock.service. 테스트 소스에 선언되어 있다.

- 파일: src/test/java/org/zerock/service/BookmarkServiceTest.java:22
- 필드: service: BookmarkService, calls: List<String>, inserted: BookmarkVO, exists: int, count: int, missing: boolean, deletedUser: String
- [HTML 상세](doxygen/html/analysis/class-org_zerock_service_BookmarkServiceTest.html)

## org.zerock.service.DailyReviewBrowserIT

DailyReviewBrowser 관련 동작을 검증하는 테스트 또는 테스트 보조 클래스. 패키지 org.zerock.service. 테스트 소스에 선언되어 있다.

- 파일: src/test/java/org/zerock/service/DailyReviewBrowserIT.java:15
- 필드: 없음
- [HTML 상세](doxygen/html/analysis/class-org_zerock_service_DailyReviewBrowserIT.html)

## org.zerock.service.DailyReviewOracleIT

DailyReviewOracle 관련 동작을 검증하는 테스트 또는 테스트 보조 클래스. 패키지 org.zerock.service. 테스트 소스에 선언되어 있다.

- 파일: src/test/java/org/zerock/service/DailyReviewOracleIT.java:28
- 필드: mapper: DailyReviewMapper, fixture: MenuReviewOracleIT, service: DailyReviewService, baselineCount: int, extraUsers: List<String>
- [HTML 상세](doxygen/html/analysis/class-org_zerock_service_DailyReviewOracleIT.html)

## org.zerock.service.DailyReviewServiceTest

DailyReviewService 관련 동작을 검증하는 테스트 또는 테스트 보조 클래스. 패키지 org.zerock.service. 테스트 소스에 선언되어 있다.

- 파일: src/test/java/org/zerock/service/DailyReviewServiceTest.java:22
- 필드: service: DailyReviewService, existing: DailyReviewVO, inserted: DailyReviewVO, own: DailyReviewVO, calls: List<String>, today: Date, writeCount: int, total: int, duplicate: boolean, start: long, end: long
- [HTML 상세](doxygen/html/analysis/class-org_zerock_service_DailyReviewServiceTest.html)

## org.zerock.service.MenuReviewHttpIT

MenuReviewHttp 관련 동작을 검증하는 테스트 또는 테스트 보조 클래스. 패키지 org.zerock.service. 테스트 소스에 선언되어 있다.

- 파일: src/test/java/org/zerock/service/MenuReviewHttpIT.java:17
- 필드: fixture: MenuReviewOracleIT, password: String, path: String, alice: Client, bob: Client, BASE: String
- [HTML 상세](doxygen/html/analysis/class-org_zerock_service_MenuReviewHttpIT.html)

## org.zerock.service.MenuReviewHttpIT.Response

Response 관련 동작을 검증하는 테스트 또는 테스트 보조 클래스. 패키지 org.zerock.service. 테스트 소스에 선언되어 있다.

- 파일: src/test/java/org/zerock/service/MenuReviewHttpIT.java:219
- 필드: code: int, body: String, location: String
- [HTML 상세](doxygen/html/analysis/class-org_zerock_service_MenuReviewHttpIT_Response.html)

## org.zerock.service.MenuReviewHttpIT.Client

Client 관련 동작을 검증하는 테스트 또는 테스트 보조 클래스. 패키지 org.zerock.service. 테스트 소스에 선언되어 있다.

- 파일: src/test/java/org/zerock/service/MenuReviewHttpIT.java:237
- 필드: cookies: CookieManager
- [HTML 상세](doxygen/html/analysis/class-org_zerock_service_MenuReviewHttpIT_Client.html)

## org.zerock.service.MenuReviewOracleIT

MenuReviewOracle 관련 동작을 검증하는 테스트 또는 테스트 보조 클래스. 패키지 org.zerock.service. 테스트 소스에 선언되어 있다.

- 파일: src/test/java/org/zerock/service/MenuReviewOracleIT.java:35
- 필드: dataSource: DataSource, jdbc: JdbcTemplate, menus: MenuMapper, mapper: MenuReviewMapper, service: MenuReviewService, menuId: Long, otherMenuId: Long, alice: String, bob: String
- [HTML 상세](doxygen/html/analysis/class-org_zerock_service_MenuReviewOracleIT.html)

## org.zerock.service.MenuReviewServiceTest

MenuReviewService 관련 동작을 검증하는 테스트 또는 테스트 보조 클래스. 패키지 org.zerock.service. 테스트 소스에 선언되어 있다.

- 파일: src/test/java/org/zerock/service/MenuReviewServiceTest.java:21
- 필드: service: MenuReviewService, existing: MenuReviewVO, calls: List<String>, duplicates: int, menuExists: boolean, updateCount: int, total: int, start: long, end: long, inserted: MenuReviewVO
- [HTML 상세](doxygen/html/analysis/class-org_zerock_service_MenuReviewServiceTest.html)

## org.zerock.service.MenuServiceTest

MenuService 관련 동작을 검증하는 테스트 또는 테스트 보조 클래스. 패키지 org.zerock.service. 테스트 소스에 선언되어 있다.

- 파일: src/test/java/org/zerock/service/MenuServiceTest.java:19
- 필드: mapper: StubMenuMapper, service: MenuServiceImpl
- [HTML 상세](doxygen/html/analysis/class-org_zerock_service_MenuServiceTest.html)
