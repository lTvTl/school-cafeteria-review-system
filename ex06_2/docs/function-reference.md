# 메서드 참조

## org.zerock.controller.ActualMenuController.ActualMenuController(ActualMenuService)

실제 제공 메뉴 보정 객체의 초기 상태와 의존 객체를 설정한다.

선언된 값을 사용하며 구현 소스의 반환·대입 절차를 따른다.

- 입력: menus (ActualMenuService): 메뉴 데이터 접근 또는 처리 의존 객체
- 반환: 없음
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_controller_ActualMenuController.html#org_zerock_controller_ActualMenuController_ActualMenuController_ActualMenuService_)

## org.zerock.controller.ActualMenuController.search(String)

실제 제공 메뉴 보정: 이름으로 메뉴 후보를 검색한다.

Spring 요청 매핑: @GetMapping(value = "/search", produces = "application/json") . 본문에서 호출하는 주요 처리: menus.search.

- 입력: query (String): 메뉴 검색어
- 반환: 조건에 해당하는 데이터 목록. 조회 결과가 없을 때의 빈 목록 처리는 구현 및 SQL을 참조한다.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_controller_ActualMenuController.html#org_zerock_controller_ActualMenuController_search_String_)

## org.zerock.controller.ActualMenuController.update(long,long,String,Long)

실제 제공 메뉴 보정: 데이터를 갱신한다.

Spring 요청 매핑: @PostMapping("/{dietId}") . 본문에서 호출하는 주요 처리: menus.replace.

- 입력: dietId (long): 식단 행 식별번호; expected (long): 클라이언트가 알고 있는 현재 메뉴 번호(경합 검사); name (String): 사용자가 입력하거나 선택한 실제 제공 메뉴 이름; selected (Long): 선택한 기존 메뉴 번호(null이면 이름으로 조회·생성)
- 반환: 없음
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_controller_ActualMenuController.html#org_zerock_controller_ActualMenuController_update_long_long_String_Long_)

## org.zerock.controller.AdminController.admin(HttpServletRequest,HttpServletResponse,Model)

관리자 서버 상태: 서버 상태를 관리자 화면 모델에 전달한다.

Spring 요청 매핑: @GetMapping({"", "/server"}) . 본문에서 호출하는 주요 처리: model.addAllAttributes, status.

- 입력: request (HttpServletRequest): 현재 HTTP 요청; response (HttpServletResponse): 현재 HTTP 응답; model (Model): JSP 렌더링에 전달할 모델
- 반환: 처리 결과의 JSP 뷰 이름 또는 redirect:로 시작하는 리다이렉트 경로. 조건별 경로는 아래 반환식을 참조한다.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_controller_AdminController.html#org_zerock_controller_AdminController_admin_HttpServletRequest_HttpServletResponse_Model_)

## org.zerock.controller.AdminController.status(HttpServletRequest,HttpServletResponse)

JVM 메모리 사용률과 활성 세션 수로 관리자 상태 응답을 만든다.

Spring 요청 매핑: @GetMapping("/status") . 본문에서 호출하는 주요 처리: response.setHeader, request.getSession, Runtime.getRuntime, runtime.totalMemory, runtime.freeMemory, runtime.maxMemory, status.put, SessionListener.getActiveUserCnt 등.

- 입력: request (HttpServletRequest): 현재 HTTP 요청; response (HttpServletResponse): 현재 HTTP 응답
- 반환: serverStatus(NORMAL/BUSY), memoryUsage(퍼센트), activeUserCnt(활성 세션 수)를 담은 맵.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_controller_AdminController.html#org_zerock_controller_AdminController_status_HttpServletRequest_HttpServletResponse_)

## org.zerock.controller.AdminMenuCategoryController.AdminMenuCategoryController(AdminMenuCategoryMapper,SchoolMenuWeek)

수집 메뉴 카테고리 확정 객체의 초기 상태와 의존 객체를 설정한다.

선언된 값을 사용하며 구현 소스의 반환·대입 절차를 따른다.

- 입력: mapper (AdminMenuCategoryMapper): AdminMenuCategoryMapper 처리 의존 객체; schoolMenuWeek (SchoolMenuWeek): schoolMenuWeek 처리 데이터(SchoolMenuWeek)
- 반환: 없음
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_controller_AdminMenuCategoryController.html#org_zerock_controller_AdminMenuCategoryController_AdminMenuCategoryController_AdminMenuCategoryMapper_SchoolMenuWeek_)

## org.zerock.controller.AdminMenuCategoryController.list(Model)

수집 메뉴 카테고리 확정: 조건에 맞는 목록을 조회한다.

Spring 요청 매핑: @GetMapping . 본문에서 호출하는 주요 처리: LocalDate.now, ZoneId.of, SchoolMenuWeek.targetMonday, schoolMenuWeek.refresh, model.addAttribute, monday.isAfter, monday.plusDays, mapper.pending(Date.valueOf(monday)).stream().collect 등.

- 입력: model (Model): JSP 렌더링에 전달할 모델
- 반환: 처리 결과의 JSP 뷰 이름 또는 redirect:로 시작하는 리다이렉트 경로. 조건별 경로는 아래 반환식을 참조한다.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_controller_AdminMenuCategoryController.html#org_zerock_controller_AdminMenuCategoryController_list_Model_)

## org.zerock.controller.AdminMenuCategoryController.confirm(long,MenuCategory,RedirectAttributes)

수집 메뉴 카테고리 확정: 수집 메뉴의 카테고리를 확정한다.

Spring 요청 매핑: @PostMapping("/{menuId}") . 본문에서 호출하는 주요 처리: OPTIONS.contains, mapper.confirm, category.name, Date.valueOf, SchoolMenuWeek.targetMonday, LocalDate.now, ZoneId.of, category.getLabel 등. 조건 분기 2개가 있으며 분기별 반환식과 예외는 메서드 상세 및 구현 소스를 참조한다.

- 입력: menuId (long): 음식 메뉴 식별번호; category (MenuCategory): 메뉴 카테고리 코드(MAIN, SIDE, DESSERT, DRINK, ETC); redirect (RedirectAttributes): 리다이렉트 속성 전달 객체
- 반환: 처리 결과의 JSP 뷰 이름 또는 redirect:로 시작하는 리다이렉트 경로. 조건별 경로는 아래 반환식을 참조한다.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_controller_AdminMenuCategoryController.html#org_zerock_controller_AdminMenuCategoryController_confirm_long_MenuCategory_RedirectAttributes_)

## org.zerock.controller.BoardController.list(Criteria,Model)

게시글 목록 화면 및 페이징 정보를 조회한다.

Spring 요청 매핑: @GetMapping("/list") . 본문에서 호출하는 주요 처리: model.addAttribute, service.getList, service.getTotal.

- 입력: cri (Criteria): 페이징 및 검색 조건; model (Model): JSP 렌더링에 전달할 모델
- 반환: 없음
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_controller_BoardController.html#org_zerock_controller_BoardController_list_Criteria_Model_)

## org.zerock.controller.BoardController.register()

게시글 작성 화면으로 이동한다. (로그인 사용자 전용)

Spring 요청 매핑: @GetMapping("/register") . 메서드 인가 조건: "isAuthenticated()".

- 입력: 없음
- 반환: 없음
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_controller_BoardController.html#org_zerock_controller_BoardController_register__)

## org.zerock.controller.BoardController.register(BoardVO,RedirectAttributes)

신규 게시글 및 첨부파일을 등록한다.

Spring 요청 매핑: @PostMapping("/register") . 메서드 인가 조건: "isAuthenticated() and @userManagementService.canWrite(authentication.name, \'BOARD\')". 본문에서 호출하는 주요 처리: board.getAttachList, board.getAttachList().forEach, service.register, rttr.addFlashAttribute, board.getBno. 조건 분기 1개가 있으며 분기별 반환식과 예외는 메서드 상세 및 구현 소스를 참조한다.

- 입력: board (BoardVO): 게시글 데이터 또는 게시글 작성 제한 값; rttr (RedirectAttributes): 리다이렉트 일회성 메시지 전달 객체
- 반환: 처리 결과의 JSP 뷰 이름 또는 redirect:로 시작하는 리다이렉트 경로. 조건별 경로는 아래 반환식을 참조한다.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_controller_BoardController.html#org_zerock_controller_BoardController_register_BoardVO_RedirectAttributes_)

## org.zerock.controller.BoardController.get(Long,Criteria,Model)

게시글 상세 화면 또는 수정 화면 데이터를 조회한다.

Spring 요청 매핑: @GetMapping({"/get", "/modify"}) . 본문에서 호출하는 주요 처리: model.addAttribute, service.get.

- 입력: bno (Long): 게시글 식별번호; cri (Criteria): 페이징 및 검색 조건; model (Model): JSP 렌더링에 전달할 모델
- 반환: 없음
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_controller_BoardController.html#org_zerock_controller_BoardController_get_Long_Criteria_Model_)

## org.zerock.controller.BoardController.modify(BoardVO,Criteria,RedirectAttributes)

요청 작성자 필드와 인증 이름을 비교한 뒤 지정 게시글을 수정한다.

Spring 요청 매핑: @PostMapping("/modify") . 메서드 인가 조건: "principal.username == #board.writer". 본문에서 호출하는 주요 처리: service.modify, rttr.addFlashAttribute, cri.getListLink. 조건 분기 1개가 있으며 분기별 반환식과 예외는 메서드 상세 및 구현 소스를 참조한다.

- 입력: board (BoardVO): 게시글 데이터 또는 게시글 작성 제한 값; cri (Criteria): 페이징 및 검색 조건; rttr (RedirectAttributes): 리다이렉트 일회성 메시지 전달 객체
- 반환: 처리 결과의 JSP 뷰 이름 또는 redirect:로 시작하는 리다이렉트 경로. 조건별 경로는 아래 반환식을 참조한다.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_controller_BoardController.html#org_zerock_controller_BoardController_modify_BoardVO_Criteria_RedirectAttributes_)

## org.zerock.controller.BoardController.remove(Long,Criteria,RedirectAttributes,String)

게시글과 첨부파일을 삭제한다. (작성자 본인 또는 관리자 ROLE_ADMIN 가능)

Spring 요청 매핑: @PostMapping("/remove") . 메서드 인가 조건: "isAuthenticated() and (hasRole(\'ROLE_ADMIN\') or authentication.name == @boardServiceImpl.get(#bno)?.writer)". 본문에서 호출하는 주요 처리: service.getAttachList, service.remove, deleteFiles, rttr.addFlashAttribute, cri.getListLink. 조건 분기 1개가 있으며 분기별 반환식과 예외는 메서드 상세 및 구현 소스를 참조한다.

- 입력: bno (Long): 게시글 식별번호; cri (Criteria): 페이징 및 검색 조건; rttr (RedirectAttributes): 리다이렉트 일회성 메시지 전달 객체; writer (String): 게시글 작성자 아이디
- 반환: 처리 결과의 JSP 뷰 이름 또는 redirect:로 시작하는 리다이렉트 경로. 조건별 경로는 아래 반환식을 참조한다.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_controller_BoardController.html#org_zerock_controller_BoardController_remove_Long_Criteria_RedirectAttributes_String_)

## org.zerock.controller.BoardController.deleteFiles(List<BoardAttachVO>)

서버 디스크(C:/upload)에 저장된 실제 첨부파일 및 썸네일을 삭제한다.

본문에서 호출하는 주요 처리: attachList.size, attachList.forEach, Paths.get, attach.getUploadPath, attach.getUuid, attach.getFileName, Files.deleteIfExists, Files.probeContentType(file).startsWith 등. 조건 분기 2개가 있으며 분기별 반환식과 예외는 메서드 상세 및 구현 소스를 참조한다.

- 입력: attachList (List<BoardAttachVO>): 게시글 첨부파일 목록
- 반환: 없음
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_controller_BoardController.html#org_zerock_controller_BoardController_deleteFiles_List_BoardAttachVO__)

## org.zerock.controller.BoardController.getAttachList(Long)

특정 게시글의 첨부파일 목록을 JSON으로 반환한다.

Spring 요청 매핑: @GetMapping(value = "/getAttachList", produces = MediaType.APPLICATION_JSON_UTF8_VALUE) . 본문에서 호출하는 주요 처리: service.getAttachList.

- 입력: bno (Long): 게시글 식별번호
- 반환: 처리 상태 코드와 응답 본문을 함께 담는 HTTP 응답.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_controller_BoardController.html#org_zerock_controller_BoardController_getAttachList_Long_)

## org.zerock.controller.BoardController.normalizeMealTime(String)

학식 리뷰 끼니 필터 파라미터를 정규화한다. (BREAKFAST, LUNCH 외의 값은 전체 조회용 null 반환)

본문에서 호출하는 주요 처리: mealTime.trim().toUpperCase, mealTime.trim, "BREAKFAST".equals, "LUNCH".equals. 조건 분기 2개가 있으며 분기별 반환식과 예외는 메서드 상세 및 구현 소스를 참조한다.

- 입력: mealTime (String): 끼니 코드(BREAKFAST 조식, LUNCH 중식; 조회 필터는 호출자 규약 참조)
- 반환: 처리 결과의 JSP 뷰 이름 또는 redirect:로 시작하는 리다이렉트 경로. 조건별 경로는 아래 반환식을 참조한다.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_controller_BoardController.html#org_zerock_controller_BoardController_normalizeMealTime_String_)

## org.zerock.controller.BoardController.buildReviewsRedirect(Criteria,String)

학식 리뷰 확인 리다이렉트 URL을 생성한다. (페이징 및 끼니 필터 유지)

본문에서 호출하는 주요 처리: cri.getListLink.

- 입력: cri (Criteria): 페이징 및 검색 조건; mealTime (String): 끼니 코드(BREAKFAST 조식, LUNCH 중식; 조회 필터는 호출자 규약 참조)
- 반환: 처리 결과의 JSP 뷰 이름 또는 redirect:로 시작하는 리다이렉트 경로. 조건별 경로는 아래 반환식을 참조한다.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_controller_BoardController.html#org_zerock_controller_BoardController_buildReviewsRedirect_Criteria_String_)

## org.zerock.controller.BoardController.reviews(Criteria,String,Model)

게시판 내 학식 리뷰 확인 목록 화면을 조회한다. (전체/조식/중식 필터 및 끼니별 통계 연동)

Spring 요청 매핑: @GetMapping("/reviews") . 본문에서 호출하는 주요 처리: normalizeMealTime, model.addAttribute, service.getDailyReviewList, service.getDailyReviewSummary, service.getDailyReviewTotal, "BREAKFAST".equals, "LUNCH".equals.

- 입력: cri (Criteria): 페이징 및 검색 조건; mealTime (String): 끼니 코드(BREAKFAST 조식, LUNCH 중식; 조회 필터는 호출자 규약 참조); model (Model): JSP 렌더링에 전달할 모델
- 반환: 없음
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_controller_BoardController.html#org_zerock_controller_BoardController_reviews_Criteria_String_Model_)

## org.zerock.controller.BoardController.modifyDailyReview(DailyReviewVO,String,Criteria,RedirectAttributes)

당일 작성한 본인의 학식 리뷰를 수정한다. (작성일이 오늘 SYSDATE 와 같고 본인일 때만 가능)

Spring 요청 매핑: @PostMapping("/reviews/modify") . 메서드 인가 조건: "isAuthenticated() and principal.username == #review.userid". 본문에서 호출하는 주요 처리: normalizeMealTime, review.getReviewText, review.getReviewText().trim, review.getStarScore, text.isEmpty, text.length, rttr.addFlashAttribute, buildReviewsRedirect 등. 조건 분기 3개가 있으며 분기별 반환식과 예외는 메서드 상세 및 구현 소스를 참조한다.

- 입력: review (DailyReviewVO): 처리할 리뷰 데이터; mealTime (String): 끼니 코드(BREAKFAST 조식, LUNCH 중식; 조회 필터는 호출자 규약 참조); cri (Criteria): 페이징 및 검색 조건; rttr (RedirectAttributes): 리다이렉트 일회성 메시지 전달 객체
- 반환: 처리 결과의 JSP 뷰 이름 또는 redirect:로 시작하는 리다이렉트 경로. 조건별 경로는 아래 반환식을 참조한다.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_controller_BoardController.html#org_zerock_controller_BoardController_modifyDailyReview_DailyReviewVO_String_Criteria_RedirectAttributes_)

## org.zerock.controller.BoardController.removeDailyReview(Long,String,String,Criteria,RedirectAttributes)

학식 리뷰를 삭제한다. (이전 날짜 리뷰도 본인이거나 관리자 ROLE_ADMIN 이면 삭제 가능)

Spring 요청 매핑: @PostMapping("/reviews/remove") . 메서드 인가 조건: "isAuthenticated() and (hasRole(\'ROLE_ADMIN\') or authentication.name == @boardServiceImpl.getDailyReview(#dailyReviewId)?.userid)". 본문에서 호출하는 주요 처리: normalizeMealTime, service.removeDailyReview, rttr.addFlashAttribute, buildReviewsRedirect. 조건 분기 1개가 있으며 분기별 반환식과 예외는 메서드 상세 및 구현 소스를 참조한다.

- 입력: dailyReviewId (Long): 당일 학식 리뷰 식별번호; userid (String): 회원 식별 아이디; mealTime (String): 끼니 코드(BREAKFAST 조식, LUNCH 중식; 조회 필터는 호출자 규약 참조); cri (Criteria): 페이징 및 검색 조건; rttr (RedirectAttributes): 리다이렉트 일회성 메시지 전달 객체
- 반환: 처리 결과의 JSP 뷰 이름 또는 redirect:로 시작하는 리다이렉트 경로. 조건별 경로는 아래 반환식을 참조한다.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_controller_BoardController.html#org_zerock_controller_BoardController_removeDailyReview_Long_String_String_Criteria_RedirectAttributes_)

## org.zerock.controller.BookmarkController.BookmarkController(BookmarkService)

메뉴 북마크 객체의 초기 상태와 의존 객체를 설정한다.

선언된 값을 사용하며 구현 소스의 반환·대입 절차를 따른다.

- 입력: service (BookmarkService): BookmarkService 처리 의존 객체
- 반환: 없음
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_controller_BookmarkController.html#org_zerock_controller_BookmarkController_BookmarkController_BookmarkService_)

## org.zerock.controller.BookmarkController.add(Long)

메뉴 북마크: add에서 데이터를 추가한다.

Spring 요청 매핑: @PostMapping(value = "/add", produces = MediaType.APPLICATION_JSON_VALUE) . 본문에서 호출하는 주요 처리: service.add.

- 입력: menuId (Long): 음식 메뉴 식별번호
- 반환: 메뉴 번호, 현재 사용자 북마크 여부, DB에서 계산한 북마크 개수.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_controller_BookmarkController.html#org_zerock_controller_BookmarkController_add_Long_)

## org.zerock.controller.BookmarkController.remove(Long)

메뉴 북마크: 대상 데이터를 삭제한다.

Spring 요청 매핑: @PostMapping(value = "/remove", produces = MediaType.APPLICATION_JSON_VALUE) . 본문에서 호출하는 주요 처리: service.remove.

- 입력: menuId (Long): 음식 메뉴 식별번호
- 반환: 메뉴 번호, 현재 사용자 북마크 여부, DB에서 계산한 북마크 개수.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_controller_BookmarkController.html#org_zerock_controller_BookmarkController_remove_Long_)

## org.zerock.controller.BookmarkController.rejected(ResponseStatusException)

메뉴 북마크: 거부된 북마크 요청을 HTTP 오류 응답으로 변환한다.

본문에서 호출하는 주요 처리: ResponseEntity.status(e.getStatus()).body, ResponseEntity.status, e.getStatus, Collections.singletonMap, e.getReason.

- 입력: e (ResponseStatusException): e 처리 데이터(ResponseStatusException)
- 반환: 처리 상태 코드와 응답 본문을 함께 담는 HTTP 응답.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_controller_BookmarkController.html#org_zerock_controller_BookmarkController_rejected_ResponseStatusException_)

## org.zerock.controller.BookmarkController.failed(DataAccessException)

메뉴 북마크: 북마크 처리 실패를 서버 오류 응답으로 변환한다.

본문에서 호출하는 주요 처리: ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body, ResponseEntity.status, Collections.singletonMap.

- 입력: e (DataAccessException): e 처리 데이터(DataAccessException)
- 반환: 처리 상태 코드와 응답 본문을 함께 담는 HTTP 응답.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_controller_BookmarkController.html#org_zerock_controller_BookmarkController_failed_DataAccessException_)

## org.zerock.controller.CategoryController.category(String,Model,HttpServletResponse)

음식 카테고리: category에서 선언된 입력에 대한 처리 절차를 수행한다.

Spring 요청 매핑: @GetMapping("/category") . 본문에서 호출하는 주요 처리: model.addAttribute, MenuCategory.values, Collections.emptyList, MenuCategory.fromType, response.setStatus, category.getType, category.getLabel, service.getListByCategory 등.

- 입력: type (String): 요청 유형 또는 검색 조건 코드; model (Model): JSP 렌더링에 전달할 모델; response (HttpServletResponse): 현재 HTTP 응답
- 반환: 처리 결과의 JSP 뷰 이름 또는 redirect:로 시작하는 리다이렉트 경로. 조건별 경로는 아래 반환식을 참조한다.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_controller_CategoryController.html#org_zerock_controller_CategoryController_category_String_Model_HttpServletResponse_)

## org.zerock.controller.CommonController.accessDenied(Authentication,Model)

로그인·로그아웃 및 접근 거부 화면: 접근 거부 정보를 오류 모델에 전달한다.

Spring 요청 매핑: @GetMapping("/accessError") . 본문에서 호출하는 주요 처리: model.addAttribute.

- 입력: auth (Authentication): 회원 권한 코드; model (Model): JSP 렌더링에 전달할 모델
- 반환: 없음
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_controller_CommonController.html#org_zerock_controller_CommonController_accessDenied_Authentication_Model_)

## org.zerock.controller.CommonController.loginInput(String,String,Model)

로그인·로그아웃 및 접근 거부 화면: 로그인 실패·로그아웃 안내 메시지를 구성한다.

Spring 요청 매핑: @GetMapping("/customLogin") . 본문에서 호출하는 주요 처리: model.addAttribute. 조건 분기 2개가 있으며 분기별 반환식과 예외는 메서드 상세 및 구현 소스를 참조한다.

- 입력: error (String): error 처리 데이터(String); logout (String): logout 처리 데이터(String); model (Model): JSP 렌더링에 전달할 모델
- 반환: 없음
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_controller_CommonController.html#org_zerock_controller_CommonController_loginInput_String_String_Model_)

## org.zerock.controller.CommonController.logoutGET()

로그인·로그아웃 및 접근 거부 화면: 로그아웃 확인 화면을 연결한다.

Spring 요청 매핑: @GetMapping("/customLogout") .

- 입력: 없음
- 반환: 없음
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_controller_CommonController.html#org_zerock_controller_CommonController_logoutGET__)

## org.zerock.controller.CommonController.logoutPost()

로그인·로그아웃 및 접근 거부 화면: 로그아웃 POST 처리 지점을 제공한다.

Spring 요청 매핑: @PostMapping("/customLogout") .

- 입력: 없음
- 반환: 없음
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_controller_CommonController.html#org_zerock_controller_CommonController_logoutPost__)

## org.zerock.controller.ContentReportController.ContentReportController(DataSource)

콘텐츠 신고와 원문 조회 객체의 초기 상태와 의존 객체를 설정한다.

선언된 값을 사용하며 구현 소스의 반환·대입 절차를 따른다.

- 입력: dataSource (DataSource): DB 연결을 제공하는 데이터 소스
- 반환: 없음
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_controller_ContentReportController.html#org_zerock_controller_ContentReportController_ContentReportController_DataSource_)

## org.zerock.controller.ContentReportController.form(Target,long,Principal,Model)

콘텐츠 신고와 원문 조회: 신고할 대상과 신고 사유를 화면에 전달한다.

Spring 요청 매핑: @GetMapping("/reports/{target}/{id}") . 본문에서 호출하는 주요 처리: model.containsAttribute, db.queryForObject, principal.getName, model.addAttribute. 조건 분기 1개가 있으며 분기별 반환식과 예외는 메서드 상세 및 구현 소스를 참조한다. JdbcTemplate을 통해 SQL을 직접 실행한다. MyBatis Mapper를 거치지 않는다.

- 입력: target (Target): 신고 대상 종류; id (long): 대상 식별번호; principal (Principal): 현재 인증 주체; model (Model): JSP 렌더링에 전달할 모델
- 반환: 처리 결과의 JSP 뷰 이름 또는 redirect:로 시작하는 리다이렉트 경로. 조건별 경로는 아래 반환식을 참조한다.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_controller_ContentReportController.html#org_zerock_controller_ContentReportController_form_Target_long_Principal_Model_)

## org.zerock.controller.ContentReportController.submit(Target,long,String,String,Principal,RedirectAttributes)

콘텐츠 신고와 원문 조회: 신고 입력을 검증하고 중복을 처리하여 저장한다.

Spring 요청 매핑: @PostMapping("/reports/{target}/{id}") . 본문에서 호출하는 주요 처리: detail.trim, REASONS.contains, "\uae30\ud0c0".equals, detail.isEmpty, detail.length, db.update, target.name, principal.getName 등. 조건 분기 1개가 있으며 분기별 반환식과 예외는 메서드 상세 및 구현 소스를 참조한다. JdbcTemplate을 통해 SQL을 직접 실행한다. MyBatis Mapper를 거치지 않는다.

- 입력: target (Target): 신고 대상 종류; id (long): 대상 식별번호; reason (String): 선택한 신고 사유; detail (String): 기타 신고 사유 상세 입력; principal (Principal): 현재 인증 주체; flash (RedirectAttributes): 리다이렉트 일회성 메시지 전달 객체
- 반환: 처리 결과의 JSP 뷰 이름 또는 redirect:로 시작하는 리다이렉트 경로. 조건별 경로는 아래 반환식을 참조한다.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_controller_ContentReportController.html#org_zerock_controller_ContentReportController_submit_Target_long_String_String_Principal_RedirectAttributes_)

## org.zerock.controller.ContentReportController.list(Model)

콘텐츠 신고와 원문 조회: 조건에 맞는 목록을 조회한다.

Spring 요청 매핑: @GetMapping("/admin/reports") . 본문에서 호출하는 주요 처리: model.addAttribute, db.queryForList, Target.values, t.name. JdbcTemplate을 통해 SQL을 직접 실행한다. MyBatis Mapper를 거치지 않는다.

- 입력: model (Model): JSP 렌더링에 전달할 모델
- 반환: 처리 결과의 JSP 뷰 이름 또는 redirect:로 시작하는 리다이렉트 경로. 조건별 경로는 아래 반환식을 참조한다.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_controller_ContentReportController.html#org_zerock_controller_ContentReportController_list_Model_)

## org.zerock.controller.ContentReportController.original(Target,long,Model)

콘텐츠 신고와 원문 조회: 신고 원문 위치를 계산하거나 원문 화면을 구성한다.

Spring 요청 매핑: @GetMapping("/admin/reports/{target}/{id}") . 본문에서 호출하는 주요 처리: db.queryForObject, db.queryForList, rows.isEmpty, rows.get, row.get, model.addAttribute. 조건 분기 5개가 있으며 분기별 반환식과 예외는 메서드 상세 및 구현 소스를 참조한다. JdbcTemplate을 통해 SQL을 직접 실행한다. MyBatis Mapper를 거치지 않는다.

- 입력: target (Target): 신고 대상 종류; id (long): 대상 식별번호; model (Model): JSP 렌더링에 전달할 모델
- 반환: 처리 결과의 JSP 뷰 이름 또는 redirect:로 시작하는 리다이렉트 경로. 조건별 경로는 아래 반환식을 참조한다.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_controller_ContentReportController.html#org_zerock_controller_ContentReportController_original_Target_long_Model_)

## org.zerock.controller.ContentReportController.Target.Target(String,String,String)

신고 대상별 SQL 조회 범위 객체의 초기 상태와 의존 객체를 설정한다.

선언된 값을 사용하며 구현 소스의 반환·대입 절차를 따른다.

- 입력: label (String): 사용자에게 표시할 이름; source (String): 주입받는 데이터 소스 또는 조회 SQL 조각; ownerColumn (String): 신고 대상 작성자 컬럼
- 반환: 없음
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_controller_ContentReportController_Target.html#org_zerock_controller_ContentReportController_Target_Target_String_String_String_)

## org.zerock.controller.ContentReportController.Target.getLabel()

신고 대상별 SQL 조회 범위: 표시 이름을 반환한다.

선언된 값을 사용하며 구현 소스의 반환·대입 절차를 따른다.

- 입력: 없음
- 반환: 열거값 생성 시 저장한 한국어 표시 이름.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_controller_ContentReportController_Target.html#org_zerock_controller_ContentReportController_Target_getLabel__)

## org.zerock.controller.DailyReviewController.DailyReviewController(DailyReviewService)

당일 끼니별 학식 리뷰 객체의 초기 상태와 의존 객체를 설정한다.

선언된 값을 사용하며 구현 소스의 반환·대입 절차를 따른다.

- 입력: service (DailyReviewService): DailyReviewService 처리 의존 객체
- 반환: 없음
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_controller_DailyReviewController.html#org_zerock_controller_DailyReviewController_DailyReviewController_DailyReviewService_)

## org.zerock.controller.DailyReviewController.list(int,RedirectAttributes)

당일 끼니별 학식 리뷰: 조건에 맞는 목록을 조회한다.

Spring 요청 매핑: @GetMapping . 본문에서 호출하는 주요 처리: redirect.addAttribute, Math.max.

- 입력: page (int): 요청 또는 응답 페이지 번호; redirect (RedirectAttributes): 리다이렉트 속성 전달 객체
- 반환: 처리 결과의 JSP 뷰 이름 또는 redirect:로 시작하는 리다이렉트 경로. 조건별 경로는 아래 반환식을 참조한다.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_controller_DailyReviewController.html#org_zerock_controller_DailyReviewController_list_int_RedirectAttributes_)

## org.zerock.controller.DailyReviewController.register(String,String,String,RedirectAttributes)

당일 끼니별 학식 리뷰: 데이터를 등록한다.

Spring 요청 매핑: @PostMapping . 메서드 인가 조건: "isAuthenticated() and @userManagementService.canWrite(authentication.name, \'REVIEW\')". 본문에서 호출하는 주요 처리: flash.addAttribute, change, service.register, score.

- 입력: mealTime (String): 끼니 코드(BREAKFAST 조식, LUNCH 중식; 조회 필터는 호출자 규약 참조); score (String): 요청 별점(리뷰 서비스에서 1~5 검증); text (String): 입력 리뷰 본문; flash (RedirectAttributes): 리다이렉트 일회성 메시지 전달 객체
- 반환: 처리 결과의 JSP 뷰 이름 또는 redirect:로 시작하는 리다이렉트 경로. 조건별 경로는 아래 반환식을 참조한다.
- 명시 예외: ResponseStatusException
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_controller_DailyReviewController.html#org_zerock_controller_DailyReviewController_register_String_String_String_RedirectAttributes_)

## org.zerock.controller.DailyReviewController.modify(Long,String,String,String,RedirectAttributes)

당일 끼니별 학식 리뷰: 데이터를 수정한다.

Spring 요청 매핑: @PostMapping("/{reviewId}/modify") . 본문에서 호출하는 주요 처리: flash.addAttribute, change, service.modify, score. 조건 분기 1개가 있으며 분기별 반환식과 예외는 메서드 상세 및 구현 소스를 참조한다.

- 입력: reviewId (Long): 당일 끼니별 학식 리뷰 식별번호; mealTime (String): 끼니 코드(BREAKFAST 조식, LUNCH 중식; 조회 필터는 호출자 규약 참조); score (String): 요청 별점(리뷰 서비스에서 1~5 검증); text (String): 입력 리뷰 본문; flash (RedirectAttributes): 리다이렉트 일회성 메시지 전달 객체
- 반환: 처리 결과의 JSP 뷰 이름 또는 redirect:로 시작하는 리다이렉트 경로. 조건별 경로는 아래 반환식을 참조한다.
- 명시 예외: ResponseStatusException
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_controller_DailyReviewController.html#org_zerock_controller_DailyReviewController_modify_Long_String_String_String_RedirectAttributes_)

## org.zerock.controller.DailyReviewController.remove(Long,String,RedirectAttributes)

당일 끼니별 학식 리뷰: 대상 데이터를 삭제한다.

Spring 요청 매핑: @PostMapping("/{reviewId}/remove") . 본문에서 호출하는 주요 처리: flash.addAttribute, change, service.remove. 조건 분기 1개가 있으며 분기별 반환식과 예외는 메서드 상세 및 구현 소스를 참조한다.

- 입력: reviewId (Long): 당일 끼니별 학식 리뷰 식별번호; mealTime (String): 끼니 코드(BREAKFAST 조식, LUNCH 중식; 조회 필터는 호출자 규약 참조); flash (RedirectAttributes): 리다이렉트 일회성 메시지 전달 객체
- 반환: 처리 결과의 JSP 뷰 이름 또는 redirect:로 시작하는 리다이렉트 경로. 조건별 경로는 아래 반환식을 참조한다.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_controller_DailyReviewController.html#org_zerock_controller_DailyReviewController_remove_Long_String_RedirectAttributes_)

## org.zerock.controller.DailyReviewController.change(RedirectAttributes,Runnable)

당일 끼니별 학식 리뷰: 전달된 변경 요청을 처리한다.

본문에서 호출하는 주요 처리: mutation.run, flash.addFlashAttribute, e.getStatus, e.getReason. 조건 분기 1개가 있으며 분기별 반환식과 예외는 메서드 상세 및 구현 소스를 참조한다.

- 입력: flash (RedirectAttributes): 리다이렉트 일회성 메시지 전달 객체; mutation (Runnable): 실행할 변경 작업
- 반환: 처리 결과의 JSP 뷰 이름 또는 redirect:로 시작하는 리다이렉트 경로. 조건별 경로는 아래 반환식을 참조한다.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_controller_DailyReviewController.html#org_zerock_controller_DailyReviewController_change_RedirectAttributes_Runnable_)

## org.zerock.controller.DailyReviewController.score(String)

당일 끼니별 학식 리뷰: 문자열 별점을 정수로 변환한다.

본문에서 호출하는 주요 처리: Integer.valueOf.

- 입력: value (String): value 처리 데이터(String)
- 반환: 요청 별점(리뷰 서비스에서 1~5 검증) 결과. 구체적인 반환식은 메서드 상세에 기록한다.
- 명시 예외: ResponseStatusException
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_controller_DailyReviewController.html#org_zerock_controller_DailyReviewController_score_String_)

## org.zerock.controller.HomeController.home(Locale,Model)

오늘·내일 식단과 메인 화면: 서버 시각을 모델에 넣고 메인 경로로 리다이렉트한다.

Spring 요청 매핑: @RequestMapping(value = "/", method = RequestMethod.GET) . 본문에서 호출하는 주요 처리: DateFormat.getDateTimeInstance, dateFormat.format, model.addAttribute.

- 입력: locale (Locale): 요청 로캘; model (Model): JSP 렌더링에 전달할 모델
- 반환: 처리 결과의 JSP 뷰 이름 또는 redirect:로 시작하는 리다이렉트 경로. 조건별 경로는 아래 반환식을 참조한다.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_controller_HomeController.html#org_zerock_controller_HomeController_home_Locale_Model_)

## org.zerock.controller.HomeController.main(Principal,Model,int,String)

오늘·내일 식단과 메인 화면: 식단을 갱신하고 오늘·내일 식단 및 끼니별 리뷰를 표시한다.

Spring 요청 매핑: @RequestMapping(value = "/main", method = RequestMethod.GET) . 본문에서 호출하는 주요 처리: principal.getName, LocalDate.now, ZoneId.of, schoolMenuWeek.refresh, Collections.emptyList, dailyDietService.getDietList, model.addAttribute, dailyReviewService.getPage 등.

- 입력: principal (Principal): 현재 인증 주체; model (Model): JSP 렌더링에 전달할 모델; reviewPage (int): reviewPage 처리 데이터(int); reviewMeal (String): reviewMeal 처리 데이터(String)
- 반환: 처리 결과의 JSP 뷰 이름 또는 redirect:로 시작하는 리다이렉트 경로. 조건별 경로는 아래 반환식을 참조한다.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_controller_HomeController.html#org_zerock_controller_HomeController_main_Principal_Model_int_String_)

## org.zerock.controller.HomeController.signup()

오늘·내일 식단과 메인 화면: 회원가입 화면 이름을 반환한다.

Spring 요청 매핑: @RequestMapping(value = "/customSignup", method = RequestMethod.GET) .

- 입력: 없음
- 반환: 처리 결과의 JSP 뷰 이름 또는 redirect:로 시작하는 리다이렉트 경로. 조건별 경로는 아래 반환식을 참조한다.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_controller_HomeController.html#org_zerock_controller_HomeController_signup__)

## org.zerock.controller.MemberController.signupPost(MemberVO,HttpSession,RedirectAttributes,Model)

회원가입·학생 메일 인증·회원 정보: 가입 입력값과 메일 인증 상태를 검사하여 회원을 등록한다.

Spring 요청 매핑: @PostMapping("/customSignup") . 본문에서 호출하는 주요 처리: member.getUserid, member.getUserid().trim, member.getUserpw, member.getUserpw().trim, member.getUserName, member.getUserName().trim, userid.isEmpty, userpw.isEmpty 등. 조건 분기 4개가 있으며 분기별 반환식과 예외는 메서드 상세 및 구현 소스를 참조한다.

- 입력: member (MemberVO): member 처리 데이터(MemberVO); session (HttpSession): 인증 상태와 인증번호를 보관하는 HTTP 세션; rttr (RedirectAttributes): 리다이렉트 일회성 메시지 전달 객체; model (Model): JSP 렌더링에 전달할 모델
- 반환: 처리 결과의 JSP 뷰 이름 또는 redirect:로 시작하는 리다이렉트 경로. 조건별 경로는 아래 반환식을 참조한다.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_controller_MemberController.html#org_zerock_controller_MemberController_signupPost_MemberVO_HttpSession_RedirectAttributes_Model_)

## org.zerock.controller.MemberController.checkId(String)

회원가입·학생 메일 인증·회원 정보: 아이디 사용 가능 여부를 조회한다.

Spring 요청 매핑: @GetMapping(value = "/member/checkId", produces = "text/plain;charset=UTF-8") . 본문에서 호출하는 주요 처리: userid.trim().isEmpty, userid.trim, memberService.isIdDuplicate. 조건 분기 1개가 있으며 분기별 반환식과 예외는 메서드 상세 및 구현 소스를 참조한다.

- 입력: userid (String): 회원 식별 아이디
- 반환: 빈 입력은 empty, 중복 아이디는 duplicate, 사용 가능한 아이디는 available.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_controller_MemberController.html#org_zerock_controller_MemberController_checkId_String_)

## org.zerock.controller.MemberController.sendAuthMail(String,HttpSession)

회원가입·학생 메일 인증·회원 정보: 학교 메일 도메인을 검사하고 인증번호 발송 결과를 반환한다.

Spring 요청 매핑: @PostMapping(value = "/member/sendMail", produces = "text/plain;charset=UTF-8") . 본문에서 호출하는 주요 처리: schoolEmail.trim().isEmpty, schoolEmail.trim, email.matches, memberService.sendSchoolEmailCode, session.setAttribute, e.getMessage. 조건 분기 2개가 있으며 분기별 반환식과 예외는 메서드 상세 및 구현 소스를 참조한다.

- 입력: schoolEmail (String): 학생 인증 메일 수신 주소; session (HttpSession): 인증 상태와 인증번호를 보관하는 HTTP 세션
- 반환: sendAuthMail 처리 데이터(String) 결과. 구체적인 반환식은 메서드 상세에 기록한다.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_controller_MemberController.html#org_zerock_controller_MemberController_sendAuthMail_String_HttpSession_)

## org.zerock.controller.MemberController.verifyAuthMail(String,HttpSession)

회원가입·학생 메일 인증·회원 정보: 세션 인증번호를 확인하고 메일 인증 상태를 변경한다.

Spring 요청 매핑: @PostMapping(value = "/member/verifyMail", produces = "text/plain;charset=UTF-8") . 본문에서 호출하는 주요 처리: session.getAttribute, memberService.verifySchoolEmailCode, session.setAttribute. 조건 분기 2개가 있으며 분기별 반환식과 예외는 메서드 상세 및 구현 소스를 참조한다.

- 입력: inputCode (String): 사용자가 입력한 인증번호; session (HttpSession): 인증 상태와 인증번호를 보관하는 HTTP 세션
- 반환: verifyAuthMail 처리 데이터(String) 결과. 구체적인 반환식은 메서드 상세에 기록한다.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_controller_MemberController.html#org_zerock_controller_MemberController_verifyAuthMail_String_HttpSession_)

## org.zerock.controller.MemberController.mypage(Principal,Model)

회원가입·학생 메일 인증·회원 정보: 회원·북마크·작성 리뷰·게시글·댓글 목록을 조회한다.

Spring 요청 매핑: @GetMapping("/mypage") . 본문에서 호출하는 주요 처리: principal.getName, model.addAttribute, memberService.get, Collections.emptyList, menuService.getBookmarkedListByUserid, e.getMessage, menuReviewService.getListByUserid, boardService.getListByWriter 등. 조건 분기 1개가 있으며 분기별 반환식과 예외는 메서드 상세 및 구현 소스를 참조한다.

- 입력: principal (Principal): 현재 인증 주체; model (Model): JSP 렌더링에 전달할 모델
- 반환: 처리 결과의 JSP 뷰 이름 또는 redirect:로 시작하는 리다이렉트 경로. 조건별 경로는 아래 반환식을 참조한다.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_controller_MemberController.html#org_zerock_controller_MemberController_mypage_Principal_Model_)

## org.zerock.controller.MemberController.editMemberForm(Principal,Model)

회원가입·학생 메일 인증·회원 정보: 로그인 회원의 정보 수정 화면을 구성한다.

Spring 요청 매핑: @GetMapping("/mypage/edit") . 본문에서 호출하는 주요 처리: model.addAttribute, memberService.get, principal.getName. 조건 분기 1개가 있으며 분기별 반환식과 예외는 메서드 상세 및 구현 소스를 참조한다.

- 입력: principal (Principal): 현재 인증 주체; model (Model): JSP 렌더링에 전달할 모델
- 반환: 처리 결과의 JSP 뷰 이름 또는 redirect:로 시작하는 리다이렉트 경로. 조건별 경로는 아래 반환식을 참조한다.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_controller_MemberController.html#org_zerock_controller_MemberController_editMemberForm_Principal_Model_)

## org.zerock.controller.MemberController.updateMember(String,String,String,Authentication,RedirectAttributes)

회원가입·학생 메일 인증·회원 정보: 이름과 선택적 새 비밀번호를 검증하여 수정한다.

Spring 요청 매핑: @PostMapping("/mypage/update") . 본문에서 호출하는 주요 처리: authentication.getName, userName.trim, userpw.trim, userpwConfirm.trim, trimmedName.isEmpty, rttr.addFlashAttribute, trimmedPw.isEmpty, trimmedPw.length 등. 조건 분기 8개가 있으며 분기별 반환식과 예외는 메서드 상세 및 구현 소스를 참조한다.

- 입력: userName (String): 회원 표시 이름; userpw (String): 회원 비밀번호 입력 또는 인코딩 값(문서에 값은 노출하지 않음); userpwConfirm (String): 새 비밀번호 재확인 입력; authentication (Authentication): 현재 인증 상태; rttr (RedirectAttributes): 리다이렉트 일회성 메시지 전달 객체
- 반환: 처리 결과의 JSP 뷰 이름 또는 redirect:로 시작하는 리다이렉트 경로. 조건별 경로는 아래 반환식을 참조한다.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_controller_MemberController.html#org_zerock_controller_MemberController_updateMember_String_String_String_Authentication_RedirectAttributes_)

## org.zerock.controller.MenuController.MenuController(MenuReviewService)

음식 메뉴 조회 객체의 초기 상태와 의존 객체를 설정한다.

선언된 값을 사용하며 구현 소스의 반환·대입 절차를 따른다.

- 입력: service (MenuReviewService): MenuReviewService 처리 의존 객체
- 반환: 없음
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_controller_MenuController.html#org_zerock_controller_MenuController_MenuController_MenuReviewService_)

## org.zerock.controller.MenuController.write(Long)

음식 메뉴 조회: 메뉴 리뷰 쓰기 경로를 팝업으로 연결한다.

Spring 요청 매핑: @GetMapping("/{menuId}/write") . 메서드 인가 조건: "isAuthenticated()". 본문에서 호출하는 주요 처리: service.getSummary.

- 입력: menuId (Long): 음식 메뉴 식별번호
- 반환: 처리 결과의 JSP 뷰 이름 또는 redirect:로 시작하는 리다이렉트 경로. 조건별 경로는 아래 반환식을 참조한다.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_controller_MenuController.html#org_zerock_controller_MenuController_write_Long_)

## org.zerock.controller.MenuController.popup(Long,int,Model,HttpServletResponse)

음식 메뉴 조회: 메뉴 팝업에 메뉴·리뷰·통계를 전달한다.

Spring 요청 매핑: @GetMapping("/{menuId}") . 본문에서 호출하는 주요 처리: response.setHeader, service.getPage, model.addAttribute, result.getMenu, result.getSummary, MenuCategory.fromCode(result.getMenu().getCategory()).getLabel, MenuCategory.fromCode, result.getMenu().getCategory.

- 입력: menuId (Long): 음식 메뉴 식별번호; page (int): 요청 또는 응답 페이지 번호; model (Model): JSP 렌더링에 전달할 모델; response (HttpServletResponse): 현재 HTTP 응답
- 반환: 처리 결과의 JSP 뷰 이름 또는 redirect:로 시작하는 리다이렉트 경로. 조건별 경로는 아래 반환식을 참조한다.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_controller_MenuController.html#org_zerock_controller_MenuController_popup_Long_int_Model_HttpServletResponse_)

## org.zerock.controller.MenuController.summary(Long,HttpServletResponse)

음식 메뉴 조회: 메뉴 리뷰 요약 응답을 생성한다.

Spring 요청 매핑: @GetMapping(value = "/{menuId}/summary", produces = "application/json") . 본문에서 호출하는 주요 처리: response.setHeader, service.getSummary.

- 입력: menuId (Long): 음식 메뉴 식별번호; response (HttpServletResponse): 현재 HTTP 응답
- 반환: 별점 집계 결과 결과. 구체적인 반환식은 메서드 상세에 기록한다.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_controller_MenuController.html#org_zerock_controller_MenuController_summary_Long_HttpServletResponse_)

## org.zerock.controller.MenuPopupReviewController.MenuPopupReviewController(MenuReviewService)

메뉴 팝업 리뷰 변경 객체의 초기 상태와 의존 객체를 설정한다.

선언된 값을 사용하며 구현 소스의 반환·대입 절차를 따른다.

- 입력: service (MenuReviewService): MenuReviewService 처리 의존 객체
- 반환: 없음
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_controller_MenuPopupReviewController.html#org_zerock_controller_MenuPopupReviewController_MenuPopupReviewController_MenuReviewService_)

## org.zerock.controller.MenuPopupReviewController.register(Long,String,String,RedirectAttributes)

메뉴 팝업 리뷰 변경: 데이터를 등록한다.

Spring 요청 매핑: @PostMapping . 메서드 인가 조건: "isAuthenticated() and @userManagementService.canWrite(authentication.name, \'REVIEW\')". 본문에서 호출하는 주요 처리: change, service.register, score.

- 입력: menuId (Long): 음식 메뉴 식별번호; score (String): 요청 별점(리뷰 서비스에서 1~5 검증); text (String): 입력 리뷰 본문; flash (RedirectAttributes): 리다이렉트 일회성 메시지 전달 객체
- 반환: 처리 결과의 JSP 뷰 이름 또는 redirect:로 시작하는 리다이렉트 경로. 조건별 경로는 아래 반환식을 참조한다.
- 명시 예외: ResponseStatusException
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_controller_MenuPopupReviewController.html#org_zerock_controller_MenuPopupReviewController_register_Long_String_String_RedirectAttributes_)

## org.zerock.controller.MenuPopupReviewController.modify(Long,Long,String,String,RedirectAttributes)

메뉴 팝업 리뷰 변경: 데이터를 수정한다.

Spring 요청 매핑: @PostMapping("/{reviewId}/modify") . 본문에서 호출하는 주요 처리: change, service.modify, score.

- 입력: menuId (Long): 음식 메뉴 식별번호; reviewId (Long): 음식별 리뷰 식별번호; score (String): 요청 별점(리뷰 서비스에서 1~5 검증); text (String): 입력 리뷰 본문; flash (RedirectAttributes): 리다이렉트 일회성 메시지 전달 객체
- 반환: 처리 결과의 JSP 뷰 이름 또는 redirect:로 시작하는 리다이렉트 경로. 조건별 경로는 아래 반환식을 참조한다.
- 명시 예외: ResponseStatusException
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_controller_MenuPopupReviewController.html#org_zerock_controller_MenuPopupReviewController_modify_Long_Long_String_String_RedirectAttributes_)

## org.zerock.controller.MenuPopupReviewController.remove(Long,Long,RedirectAttributes)

메뉴 팝업 리뷰 변경: 대상 데이터를 삭제한다.

Spring 요청 매핑: @PostMapping("/{reviewId}/remove") . 본문에서 호출하는 주요 처리: change, service.remove.

- 입력: menuId (Long): 음식 메뉴 식별번호; reviewId (Long): 음식별 리뷰 식별번호; flash (RedirectAttributes): 리다이렉트 일회성 메시지 전달 객체
- 반환: 처리 결과의 JSP 뷰 이름 또는 redirect:로 시작하는 리다이렉트 경로. 조건별 경로는 아래 반환식을 참조한다.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_controller_MenuPopupReviewController.html#org_zerock_controller_MenuPopupReviewController_remove_Long_Long_RedirectAttributes_)

## org.zerock.controller.MenuPopupReviewController.change(Long,RedirectAttributes,Runnable)

메뉴 팝업 리뷰 변경: 전달된 변경 요청을 처리한다.

본문에서 호출하는 주요 처리: mutation.run, flash.addFlashAttribute, e.getStatus, e.getReason. 조건 분기 1개가 있으며 분기별 반환식과 예외는 메서드 상세 및 구현 소스를 참조한다.

- 입력: menuId (Long): 음식 메뉴 식별번호; flash (RedirectAttributes): 리다이렉트 일회성 메시지 전달 객체; mutation (Runnable): 실행할 변경 작업
- 반환: 처리 결과의 JSP 뷰 이름 또는 redirect:로 시작하는 리다이렉트 경로. 조건별 경로는 아래 반환식을 참조한다.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_controller_MenuPopupReviewController.html#org_zerock_controller_MenuPopupReviewController_change_Long_RedirectAttributes_Runnable_)

## org.zerock.controller.MenuPopupReviewController.score(String)

메뉴 팝업 리뷰 변경: 문자열 별점을 정수로 변환한다.

본문에서 호출하는 주요 처리: Integer.valueOf.

- 입력: value (String): value 처리 데이터(String)
- 반환: 요청 별점(리뷰 서비스에서 1~5 검증) 결과. 구체적인 반환식은 메서드 상세에 기록한다.
- 명시 예외: ResponseStatusException
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_controller_MenuPopupReviewController.html#org_zerock_controller_MenuPopupReviewController_score_String_)

## org.zerock.controller.PreferredMenuController.PreferredMenuController(PreferredMenuMapper)

관리자 선호 메뉴 조회 객체의 초기 상태와 의존 객체를 설정한다.

선언된 값을 사용하며 구현 소스의 반환·대입 절차를 따른다.

- 입력: mapper (PreferredMenuMapper): PreferredMenuMapper 처리 의존 객체
- 반환: 없음
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_controller_PreferredMenuController.html#org_zerock_controller_PreferredMenuController_PreferredMenuController_PreferredMenuMapper_)

## org.zerock.controller.PreferredMenuController.list(MenuCategory,Integer,String,int,int,Model)

관리자 선호 메뉴 조회: 조건에 맞는 목록을 조회한다.

Spring 요청 매핑: @GetMapping("/admin/preferred-menus") . 본문에서 호출하는 주요 처리: "name".equals, "bookmarks".equals, mapper.list, category.name, matches.isEmpty, matches.size, Math.max, Math.min 등. 조건 분기 2개가 있으며 분기별 반환식과 예외는 메서드 상세 및 구현 소스를 참조한다.

- 입력: category (MenuCategory): 메뉴 카테고리 코드(MAIN, SIDE, DESSERT, DRINK, ETC); band (Integer): 평점 구간 필터; sort (String): 정렬 기준(recent, name, bookmarks); size (int): 한 페이지 표시 개수; page (int): 요청 또는 응답 페이지 번호; model (Model): JSP 렌더링에 전달할 모델
- 반환: 처리 결과의 JSP 뷰 이름 또는 redirect:로 시작하는 리다이렉트 경로. 조건별 경로는 아래 반환식을 참조한다.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_controller_PreferredMenuController.html#org_zerock_controller_PreferredMenuController_list_MenuCategory_Integer_String_int_int_Model_)

## org.zerock.controller.ReplyController.create(ReplyVO)

신규 댓글을 등록한다. (로그인 사용자 전용)

Spring 요청 매핑: @PostMapping(value = "/new", consumes = "application/json", produces = {MediaType.TEXT_PLAIN_VALUE}) . 메서드 인가 조건: "isAuthenticated() and @userManagementService.canWrite(authentication.name, \'REPLY\')". 본문에서 호출하는 주요 처리: service.register.

- 입력: vo (ReplyVO): vo 처리 데이터(ReplyVO)
- 반환: 처리 상태 코드와 응답 본문을 함께 담는 HTTP 응답.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_controller_ReplyController.html#org_zerock_controller_ReplyController_create_ReplyVO_)

## org.zerock.controller.ReplyController.get(Long)

특정 번호의 댓글 상세 정보를 조회한다.

Spring 요청 매핑: @GetMapping(value = "/{rno}", produces = {MediaType.APPLICATION_XML_VALUE, MediaType.APPLICATION_JSON_UTF8_VALUE}) . 본문에서 호출하는 주요 처리: service.get.

- 입력: rno (Long): 댓글 식별번호
- 반환: 처리 상태 코드와 응답 본문을 함께 담는 HTTP 응답.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_controller_ReplyController.html#org_zerock_controller_ReplyController_get_Long_)

## org.zerock.controller.ReplyController.modify(ReplyVO,Long)

댓글 내용을 수정한다. (작성자 본인만 가능)

Spring 요청 매핑: @RequestMapping(method = {RequestMethod.PUT, RequestMethod.PATCH}, value = "/{rno}", consumes = "application/json") . 메서드 인가 조건: "principal.username == #vo.replyer". 본문에서 호출하는 주요 처리: service.modify.

- 입력: vo (ReplyVO): vo 처리 데이터(ReplyVO); rno (Long): 댓글 식별번호
- 반환: 처리 상태 코드와 응답 본문을 함께 담는 HTTP 응답.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_controller_ReplyController.html#org_zerock_controller_ReplyController_modify_ReplyVO_Long_)

## org.zerock.controller.ReplyController.remove(ReplyVO,Long)

댓글을 삭제한다. (작성자 본인 또는 관리자 ROLE_ADMIN 가능)

Spring 요청 매핑: @DeleteMapping("/{rno}") . 메서드 인가 조건: "principal.username == #vo.replyer or hasRole(\'ROLE_ADMIN\')". 본문에서 호출하는 주요 처리: vo.getReplyer, service.remove.

- 입력: vo (ReplyVO): vo 처리 데이터(ReplyVO); rno (Long): 댓글 식별번호
- 반환: 처리 상태 코드와 응답 본문을 함께 담는 HTTP 응답.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_controller_ReplyController.html#org_zerock_controller_ReplyController_remove_ReplyVO_Long_)

## org.zerock.controller.ReplyController.getList(int,Long)

특정 게시글의 댓글 목록과 전체 댓글 수를 페이징하여 조회한다.

Spring 요청 매핑: @GetMapping(value = "/pages/{bno}/{page}", produces = {MediaType.APPLICATION_XML_VALUE, MediaType.APPLICATION_JSON_UTF8_VALUE}) . 본문에서 호출하는 주요 처리: service.getListPage.

- 입력: page (int): 요청 또는 응답 페이지 번호; bno (Long): 게시글 식별번호
- 반환: 처리 상태 코드와 응답 본문을 함께 담는 HTTP 응답.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_controller_ReplyController.html#org_zerock_controller_ReplyController_getList_int_Long_)

## org.zerock.controller.UploadController.uploadForm()

기본 폼 방식 업로드 테스트 화면으로 이동한다.

Spring 요청 매핑: @GetMapping("/uploadForm") .

- 입력: 없음
- 반환: 없음
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_controller_UploadController.html#org_zerock_controller_UploadController_uploadForm__)

## org.zerock.controller.UploadController.uploadFormPost(MultipartFile[],Model)

폼 방식의 다중 파일 업로드를 처리한다.

Spring 요청 매핑: @PostMapping("/uploadFormAction") . 본문에서 호출하는 주요 처리: multipartFile.getOriginalFilename, multipartFile.getSize, multipartFile.transferTo, e.getMessage.

- 입력: uploadFile (MultipartFile[]): 업로드한 멀티파트 파일 배열; model (Model): JSP 렌더링에 전달할 모델
- 반환: 없음
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_controller_UploadController.html#org_zerock_controller_UploadController_uploadFormPost_MultipartFile___Model_)

## org.zerock.controller.UploadController.uploadAjax()

Ajax 방식 파일 업로드 화면으로 이동한다.

Spring 요청 매핑: @GetMapping("/uploadAjax") . 메서드 인가 조건: "isAuthenticated()".

- 입력: 없음
- 반환: 없음
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_controller_UploadController.html#org_zerock_controller_UploadController_uploadAjax__)

## org.zerock.controller.UploadController.getFolder()

오늘 날짜 기준의 폴더 경로(yyyy/MM/dd) 문자열을 생성한다.

본문에서 호출하는 주요 처리: sdf.format, str.replace.

- 입력: 없음
- 반환: 처리 결과의 JSP 뷰 이름 또는 redirect:로 시작하는 리다이렉트 경로. 조건별 경로는 아래 반환식을 참조한다.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_controller_UploadController.html#org_zerock_controller_UploadController_getFolder__)

## org.zerock.controller.UploadController.checkImageType(File)

대상 파일이 이미지 파일인지 MIME 타입을 검사한다.

본문에서 호출하는 주요 처리: Files.probeContentType, file.toPath, contentType.startsWith, e.printStackTrace.

- 입력: file (File): 검사할 파일
- 반환: 본문의 비교·검사 조건을 만족하면 true, 만족하지 않으면 false.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_controller_UploadController.html#org_zerock_controller_UploadController_checkImageType_File_)

## org.zerock.controller.UploadController.uploadAjaxPost(MultipartFile[])

Ajax를 통한 다중 파일 업로드 및 이미지 썸네일 생성을 처리한다.

Spring 요청 매핑: @PostMapping(value = "/uploadAjaxAction", produces = MediaType.APPLICATION_JSON_UTF8_VALUE) . 메서드 인가 조건: "isAuthenticated()". 본문에서 호출하는 주요 처리: getFolder, uploadPath.exists, uploadPath.mkdirs, multipartFile.getOriginalFilename, uploadFileName.substring, uploadFileName.lastIndexOf, attachDTO.setFileName, UUID.randomUUID 등. 조건 분기 2개가 있으며 분기별 반환식과 예외는 메서드 상세 및 구현 소스를 참조한다.

- 입력: uploadFile (MultipartFile[]): 업로드한 멀티파트 파일 배열
- 반환: 처리 상태 코드와 응답 본문을 함께 담는 HTTP 응답.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_controller_UploadController.html#org_zerock_controller_UploadController_uploadAjaxPost_MultipartFile___)

## org.zerock.controller.UploadController.getFile(String)

업로드된 이미지(썸네일 또는 원본)의 바이트 데이터를 반환한다.

Spring 요청 매핑: @GetMapping("/display") . 본문에서 호출하는 주요 처리: header.add, Files.probeContentType, file.toPath, FileCopyUtils.copyToByteArray, e.printStackTrace.

- 입력: fileName (String): 첨부파일 이름 또는 요청 파일 경로
- 반환: 처리 상태 코드와 응답 본문을 함께 담는 HTTP 응답.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_controller_UploadController.html#org_zerock_controller_UploadController_getFile_String_)

## org.zerock.controller.UploadController.downloadFile(String,String)

첨부파일을 원본 파일명으로 다운로드한다.

Spring 요청 매핑: @GetMapping(value = "/download", produces = MediaType.APPLICATION_OCTET_STREAM_VALUE) . 본문에서 호출하는 주요 처리: resource.exists, resource.getFilename, resourceName.substring, resourceName.indexOf, userAgent.indexOf, URLEncoder.encode(resourceOriginalName, "UTF8").replaceAll, URLEncoder.encode, resourceOriginalName.getBytes 등. 조건 분기 2개가 있으며 분기별 반환식과 예외는 메서드 상세 및 구현 소스를 참조한다.

- 입력: userAgent (String): 다운로드 파일명 인코딩 판단용 브라우저 정보; fileName (String): 첨부파일 이름 또는 요청 파일 경로
- 반환: 처리 상태 코드와 응답 본문을 함께 담는 HTTP 응답.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_controller_UploadController.html#org_zerock_controller_UploadController_downloadFile_String_String_)

## org.zerock.controller.UploadController.deleteFile(String,String)

서버에 업로드된 파일(이미지의 경우 원본 및 썸네일 포함)을 삭제한다.

Spring 요청 매핑: @PostMapping("/deleteFile") . 메서드 인가 조건: "isAuthenticated()". 본문에서 호출하는 주요 처리: URLDecoder.decode, file.delete, type.equals, file.getAbsolutePath().replace, file.getAbsolutePath, e.printStackTrace. 조건 분기 1개가 있으며 분기별 반환식과 예외는 메서드 상세 및 구현 소스를 참조한다.

- 입력: fileName (String): 첨부파일 이름 또는 요청 파일 경로; type (String): 요청 유형 또는 검색 조건 코드
- 반환: 처리 상태 코드와 응답 본문을 함께 담는 HTTP 응답.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_controller_UploadController.html#org_zerock_controller_UploadController_deleteFile_String_String_)

## org.zerock.controller.UserManagementController.UserManagementController(UserManagementService)

회원 권한과 작성 제한 객체의 초기 상태와 의존 객체를 설정한다.

선언된 값을 사용하며 구현 소스의 반환·대입 절차를 따른다.

- 입력: users (UserManagementService): 회원 권한 조회·변경 서비스
- 반환: 없음
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_controller_UserManagementController.html#org_zerock_controller_UserManagementController_UserManagementController_UserManagementService_)

## org.zerock.controller.UserManagementController.list(String,int,Model,Principal)

회원 권한과 작성 제한: 조건에 맞는 목록을 조회한다.

Spring 요청 매핑: @GetMapping . 본문에서 호출하는 주요 처리: Math.max, users.list, q.trim, model.addAttribute, rows.subList, Math.min, rows.size, principal.getName.

- 입력: q (String): 회원 검색어; page (int): 요청 또는 응답 페이지 번호; model (Model): JSP 렌더링에 전달할 모델; principal (Principal): 현재 인증 주체
- 반환: 처리 결과의 JSP 뷰 이름 또는 redirect:로 시작하는 리다이렉트 경로. 조건별 경로는 아래 반환식을 참조한다.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_controller_UserManagementController.html#org_zerock_controller_UserManagementController_list_String_int_Model_Principal_)

## org.zerock.controller.UserManagementController.update(String,String,boolean,boolean,boolean,String,int,Principal,RedirectAttributes)

회원 권한과 작성 제한: 데이터를 갱신한다.

Spring 요청 매핑: @PostMapping . 본문에서 호출하는 주요 처리: "admin".equals, "user".equals, users.update, principal.getName, flash.addAttribute, flash.addFlashAttribute. 조건 분기 1개가 있으며 분기별 반환식과 예외는 메서드 상세 및 구현 소스를 참조한다.

- 입력: userid (String): 회원 식별 아이디; role (String): 요청한 회원 권한; board (boolean): 게시글 작성 제한 요청값; reply (boolean): 댓글 작성 제한 요청값; review (boolean): 리뷰 작성 제한 요청값; q (String): 회원 검색어; page (int): 요청 또는 응답 페이지 번호; principal (Principal): 현재 인증 주체; flash (RedirectAttributes): 리다이렉트 일회성 메시지 전달 객체
- 반환: 처리 결과의 JSP 뷰 이름 또는 redirect:로 시작하는 리다이렉트 경로. 조건별 경로는 아래 반환식을 참조한다.
- 명시 예외: org.springframework.web.server.ResponseStatusException
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_controller_UserManagementController.html#org_zerock_controller_UserManagementController_update_String_String_boolean_boolean_boolean_String_int_Principal_RedirectAttributes_)

## org.zerock.domain.Criteria.Criteria()

페이지 번호·페이지 크기·검색 조건 객체의 초기 상태와 의존 객체를 설정한다.

본문에서 호출하는 주요 처리: this.

- 입력: 없음
- 반환: 없음
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_domain_Criteria.html#org_zerock_domain_Criteria_Criteria__)

## org.zerock.domain.Criteria.Criteria(int,int)

페이지 번호·페이지 크기·검색 조건 객체의 초기 상태와 의존 객체를 설정한다.

선언된 값을 사용하며 구현 소스의 반환·대입 절차를 따른다.

- 입력: pageNum (int): 페이지 번호; amount (int): 페이지당 행 수 또는 댓글 수 증감량
- 반환: 없음
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_domain_Criteria.html#org_zerock_domain_Criteria_Criteria_int_int_)

## org.zerock.domain.Criteria.getTypeArr()

검색 조건 문자열을 배열로 분리하여 반환

본문에서 호출하는 주요 처리: type.split.

- 입력: 없음
- 반환: typeArr 처리 데이터(String[]) 결과. 구체적인 반환식은 메서드 상세에 기록한다.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_domain_Criteria.html#org_zerock_domain_Criteria_getTypeArr__)

## org.zerock.domain.Criteria.getListLink()

페이징 및 검색 조건을 쿼리 스트링 형태로 생성하여 반환

본문에서 호출하는 주요 처리: UriComponentsBuilder.fromPath("").queryParam("pageNum", this.pageNum).queryParam("amount", this.getAmount()).queryParam("type", this.getType()).queryParam, UriComponentsBuilder.fromPath("").queryParam("pageNum", this.pageNum).queryParam("amount", this.getAmount()).queryParam, UriComponentsBuilder.fromPath("").queryParam("pageNum", this.pageNum).queryParam, UriComponentsBuilder.fromPath("").queryParam, UriComponentsBuilder.fromPath, this.getAmount, this.getType, this.getKeyword 등.

- 입력: 없음
- 반환: listLink 처리 데이터(String) 결과. 구체적인 반환식은 메서드 상세에 기록한다.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_domain_Criteria.html#org_zerock_domain_Criteria_getListLink__)

## org.zerock.domain.MenuCategory.MenuCategory(String)

메뉴 카테고리 코드 객체의 초기 상태와 의존 객체를 설정한다.

선언된 값을 사용하며 구현 소스의 반환·대입 절차를 따른다.

- 입력: label (String): 사용자에게 표시할 이름
- 반환: 없음
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_domain_MenuCategory.html#org_zerock_domain_MenuCategory_MenuCategory_String_)

## org.zerock.domain.MenuCategory.getLabel()

메뉴 카테고리 코드: 표시 이름을 반환한다.

선언된 값을 사용하며 구현 소스의 반환·대입 절차를 따른다.

- 입력: 없음
- 반환: 열거값 생성 시 저장한 한국어 표시 이름.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_domain_MenuCategory.html#org_zerock_domain_MenuCategory_getLabel__)

## org.zerock.domain.MenuCategory.getType()

메뉴 카테고리 코드: 카테고리 코드의 소문자 표기를 반환한다.

본문에서 호출하는 주요 처리: name().toLowerCase, name.

- 입력: 없음
- 반환: 카테고리 이름을 Locale.ROOT 기준 소문자로 변환한 URL 코드.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_domain_MenuCategory.html#org_zerock_domain_MenuCategory_getType__)

## org.zerock.domain.MenuCategory.fromType(String)

메뉴 카테고리 코드: URL 카테고리 값을 정규화하여 열거값으로 변환한다.

본문에서 호출하는 주요 처리: fromCode, type.trim().toUpperCase, type.trim.

- 입력: type (String): 요청 유형 또는 검색 조건 코드
- 반환: 입력값을 정규화한 카테고리. null이면 MAIN을 사용하고 미지원 값은 예외로 거부한다.
- 명시 예외: IllegalArgumentException
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_domain_MenuCategory.html#org_zerock_domain_MenuCategory_fromType_String_)

## org.zerock.domain.MenuCategory.fromCode(String)

메뉴 카테고리 코드: 지원하는 카테고리 코드에 대응하는 열거값을 반환한다.

본문에서 호출하는 주요 처리: values, category.name().equals, category.name. 조건 분기 2개가 있으며 분기별 반환식과 예외는 메서드 상세 및 구현 소스를 참조한다.

- 입력: code (String): 변환 또는 확인할 코드
- 반환: 코드와 이름이 일치하는 카테고리. null 또는 미지원 코드는 IllegalArgumentException으로 거부한다.
- 명시 예외: IllegalArgumentException
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_domain_MenuCategory.html#org_zerock_domain_MenuCategory_fromCode_String_)

## org.zerock.domain.PageDTO.PageDTO(Criteria,int)

게시판 페이지 범위 객체의 초기 상태와 의존 객체를 설정한다.

본문에서 호출하는 주요 처리: Math.ceil, cri.getPageNum, cri.getAmount. 조건 분기 1개가 있으며 분기별 반환식과 예외는 메서드 상세 및 구현 소스를 참조한다.

- 입력: cri (Criteria): 페이징 및 검색 조건; total (int): 조회 대상 전체 행 수
- 반환: 없음
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_domain_PageDTO.html#org_zerock_domain_PageDTO_PageDTO_Criteria_int_)

## org.zerock.domain.PreferredMenuVO.getCategoryLabel()

선호 메뉴와 최근 제공일: 카테고리 표시 이름을 반환한다.

본문에서 호출하는 주요 처리: MenuCategory.fromCode(getCategory()).getLabel, MenuCategory.fromCode, getCategory.

- 입력: 없음
- 반환: categoryLabel 처리 데이터(String) 결과. 구체적인 반환식은 메서드 상세에 기록한다.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_domain_PreferredMenuVO.html#org_zerock_domain_PreferredMenuVO_getCategoryLabel__)

## org.zerock.listener.SessionListener.contextInitialized(ServletContextEvent)

애플리케이션별 활성 세션 집계: 컨텍스트의 활성 세션 계수를 준비한다.

본문에서 호출하는 주요 처리: event.getServletContext().setAttribute, event.getServletContext.

- 입력: event (ServletContextEvent): 서블릿 컨텍스트 또는 세션 수명주기 이벤트
- 반환: 없음
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_listener_SessionListener.html#org_zerock_listener_SessionListener_contextInitialized_ServletContextEvent_)

## org.zerock.listener.SessionListener.sessionCreated(HttpSessionEvent)

애플리케이션별 활성 세션 집계: 새 세션을 활성 세션 집계에 반영한다.

본문에서 호출하는 주요 처리: counter(event.getSession().getServletContext()).incrementAndGet, counter, event.getSession().getServletContext, event.getSession.

- 입력: event (HttpSessionEvent): 서블릿 컨텍스트 또는 세션 수명주기 이벤트
- 반환: 없음
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_listener_SessionListener.html#org_zerock_listener_SessionListener_sessionCreated_HttpSessionEvent_)

## org.zerock.listener.SessionListener.sessionDestroyed(HttpSessionEvent)

애플리케이션별 활성 세션 집계: 만료된 세션을 활성 세션 집계에서 제외한다.

본문에서 호출하는 주요 처리: counter(event.getSession().getServletContext()).updateAndGet, counter, event.getSession().getServletContext, event.getSession, Math.max.

- 입력: event (HttpSessionEvent): 서블릿 컨텍스트 또는 세션 수명주기 이벤트
- 반환: 없음
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_listener_SessionListener.html#org_zerock_listener_SessionListener_sessionDestroyed_HttpSessionEvent_)

## org.zerock.listener.SessionListener.getActiveUserCnt(ServletContext)

애플리케이션별 활성 세션 집계: 현재 컨텍스트의 활성 세션 개수를 반환한다.

본문에서 호출하는 주요 처리: counter, count.get.

- 입력: context (ServletContext): 세션 집계값을 보관할 서블릿 컨텍스트
- 반환: 해당 서블릿 컨텍스트에 현재 살아 있는 HTTP 세션 수. 실제 사람 수와 동일하지 않다.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_listener_SessionListener.html#org_zerock_listener_SessionListener_getActiveUserCnt_ServletContext_)

## org.zerock.listener.SessionListener.counter(ServletContext)

애플리케이션별 활성 세션 집계: 컨텍스트에 보관된 원자적 세션 계수를 얻는다.

본문에서 호출하는 주요 처리: context.getAttribute.

- 입력: context (ServletContext): 세션 집계값을 보관할 서블릿 컨텍스트
- 반환: counter 처리 데이터(AtomicInteger) 결과. 구체적인 반환식은 메서드 상세에 기록한다.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_listener_SessionListener.html#org_zerock_listener_SessionListener_counter_ServletContext_)

## org.zerock.listener.SessionListener.contextDestroyed(ServletContextEvent)

애플리케이션별 활성 세션 집계: 컨텍스트 종료 콜백을 처리한다.

선언된 값을 사용하며 구현 소스의 반환·대입 절차를 따른다.

- 입력: event (ServletContextEvent): 서블릿 컨텍스트 또는 세션 수명주기 이벤트
- 반환: 없음
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_listener_SessionListener.html#org_zerock_listener_SessionListener_contextDestroyed_ServletContextEvent_)

## org.zerock.mapper.AdminMenuCategoryMapper.pending(java.sql.Date)

수집 메뉴 카테고리 확정: pending에서 대상 정보를 조회한다.

MyBatis namespace org.zerock.mapper.AdminMenuCategoryMapper의 statement pending에 연결한다. XML 존재·일치 여부는 DB 매핑 문서에서 확인한다. 확인된 XML: src/main/resources/org/zerock/mapper/AdminMenuCategoryMapper.xml. SQL 종류: select; 참조 테이블: tbl_menu, tbl_daily_diet.

- 입력: monday (java.sql.Date): 대상 주의 월요일
- 반환: 조건에 해당하는 데이터 목록. 조회 결과가 없을 때의 빈 목록 처리는 구현 및 SQL을 참조한다.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_mapper_AdminMenuCategoryMapper.html#org_zerock_mapper_AdminMenuCategoryMapper_pending_java_sql_Date_)

## org.zerock.mapper.AdminMenuCategoryMapper.confirm(long,String,java.sql.Date)

수집 메뉴 카테고리 확정: 수집 메뉴의 카테고리를 확정한다.

MyBatis namespace org.zerock.mapper.AdminMenuCategoryMapper의 statement confirm에 연결한다. XML 존재·일치 여부는 DB 매핑 문서에서 확인한다. 확인된 XML: src/main/resources/org/zerock/mapper/AdminMenuCategoryMapper.xml. SQL 종류: update; 참조 테이블: tbl_menu.

- 입력: menuId (long): 음식 메뉴 식별번호; category (String): 메뉴 카테고리 코드(MAIN, SIDE, DESSERT, DRINK, ETC); monday (java.sql.Date): 대상 주의 월요일
- 반환: SQL 실행으로 영향받은 행 수(대상 조건에 맞는 행이 없으면 0).
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_mapper_AdminMenuCategoryMapper.html#org_zerock_mapper_AdminMenuCategoryMapper_confirm_long_String_java_sql_Date_)

## org.zerock.mapper.BoardAttachMapper.insert(BoardAttachVO)

첨부파일 등록 (bno 는 BoardMapper.insertSelectKey 로 확보된 값)

MyBatis namespace org.zerock.mapper.BoardAttachMapper의 statement insert에 연결한다. XML 존재·일치 여부는 DB 매핑 문서에서 확인한다. 확인된 XML: src/main/resources/org/zerock/mapper/BoardAttachMapper.xml. SQL 종류: insert; 참조 테이블: tbl_attach.

- 입력: vo (BoardAttachVO): vo 처리 데이터(BoardAttachVO)
- 반환: 없음
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_mapper_BoardAttachMapper.html#org_zerock_mapper_BoardAttachMapper_insert_BoardAttachVO_)

## org.zerock.mapper.BoardAttachMapper.delete(String)

첨부파일 개별 삭제

MyBatis namespace org.zerock.mapper.BoardAttachMapper의 statement delete에 연결한다. XML 존재·일치 여부는 DB 매핑 문서에서 확인한다. 확인된 XML: src/main/resources/org/zerock/mapper/BoardAttachMapper.xml. SQL 종류: delete; 참조 테이블: tbl_attach.

- 입력: uuid (String): 첨부파일 충돌 방지 식별자
- 반환: 없음
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_mapper_BoardAttachMapper.html#org_zerock_mapper_BoardAttachMapper_delete_String_)

## org.zerock.mapper.BoardAttachMapper.findByBno(Long)

특정 게시글의 첨부파일 전체 조회

MyBatis namespace org.zerock.mapper.BoardAttachMapper의 statement findByBno에 연결한다. XML 존재·일치 여부는 DB 매핑 문서에서 확인한다. 확인된 XML: src/main/resources/org/zerock/mapper/BoardAttachMapper.xml. SQL 종류: select; 참조 테이블: tbl_attach.

- 입력: bno (Long): 게시글 식별번호
- 반환: 조건에 해당하는 데이터 목록. 조회 결과가 없을 때의 빈 목록 처리는 구현 및 SQL을 참조한다.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_mapper_BoardAttachMapper.html#org_zerock_mapper_BoardAttachMapper_findByBno_Long_)

## org.zerock.mapper.BoardAttachMapper.deleteAll(Long)

특정 게시글의 첨부파일 전체 삭제

MyBatis namespace org.zerock.mapper.BoardAttachMapper의 statement deleteAll에 연결한다. XML 존재·일치 여부는 DB 매핑 문서에서 확인한다. 확인된 XML: src/main/resources/org/zerock/mapper/BoardAttachMapper.xml. SQL 종류: delete; 참조 테이블: tbl_attach.

- 입력: bno (Long): 게시글 식별번호
- 반환: 없음
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_mapper_BoardAttachMapper.html#org_zerock_mapper_BoardAttachMapper_deleteAll_Long_)

## org.zerock.mapper.BoardAttachMapper.getOldFiles()

어제 날짜 폴더에 등록된 파일 목록 조회 (파일 정리 스케줄러용)

MyBatis namespace org.zerock.mapper.BoardAttachMapper의 statement getOldFiles에 연결한다. XML 존재·일치 여부는 DB 매핑 문서에서 확인한다. 확인된 XML: src/main/resources/org/zerock/mapper/BoardAttachMapper.xml. SQL 종류: select; 참조 테이블: tbl_attach.

- 입력: 없음
- 반환: 조건에 해당하는 데이터 목록. 조회 결과가 없을 때의 빈 목록 처리는 구현 및 SQL을 참조한다.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_mapper_BoardAttachMapper.html#org_zerock_mapper_BoardAttachMapper_getOldFiles__)

## org.zerock.mapper.BoardMapper.getList()

게시글 전체 목록 조회

MyBatis namespace org.zerock.mapper.BoardMapper의 statement getList에 연결한다. XML 존재·일치 여부는 DB 매핑 문서에서 확인한다. 확인된 XML: src/main/resources/org/zerock/mapper/BoardMapper.xml. SQL 종류: select; 참조 테이블: tbl_board.

- 입력: 없음
- 반환: 조건에 해당하는 데이터 목록. 조회 결과가 없을 때의 빈 목록 처리는 구현 및 SQL을 참조한다.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_mapper_BoardMapper.html#org_zerock_mapper_BoardMapper_getList__)

## org.zerock.mapper.BoardMapper.getListWithPaging(Criteria)

게시글 목록 조회 (페이징, 검색 조건 포함)

MyBatis namespace org.zerock.mapper.BoardMapper의 statement getListWithPaging에 연결한다. XML 존재·일치 여부는 DB 매핑 문서에서 확인한다. 확인된 XML: src/main/resources/org/zerock/mapper/BoardMapper.xml. SQL 종류: select; 참조 테이블: tbl_member, tbl_board.

- 입력: cri (Criteria): 페이징 및 검색 조건
- 반환: 조건에 해당하는 데이터 목록. 조회 결과가 없을 때의 빈 목록 처리는 구현 및 SQL을 참조한다.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_mapper_BoardMapper.html#org_zerock_mapper_BoardMapper_getListWithPaging_Criteria_)

## org.zerock.mapper.BoardMapper.insert(BoardVO)

게시글 등록 (PK 를 미리 확보하지 않음)

MyBatis namespace org.zerock.mapper.BoardMapper의 statement insert에 연결한다. XML 존재·일치 여부는 DB 매핑 문서에서 확인한다. 확인된 XML: src/main/resources/org/zerock/mapper/BoardMapper.xml. SQL 종류: insert; 참조 테이블: tbl_board.

- 입력: board (BoardVO): 게시글 데이터 또는 게시글 작성 제한 값
- 반환: 없음
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_mapper_BoardMapper.html#org_zerock_mapper_BoardMapper_insert_BoardVO_)

## org.zerock.mapper.BoardMapper.insertSelectKey(BoardVO)

게시글 등록 (selectKey 로 bno 를 사전 확보하여 첨부파일 등록에 사용)

MyBatis namespace org.zerock.mapper.BoardMapper의 statement insertSelectKey에 연결한다. XML 존재·일치 여부는 DB 매핑 문서에서 확인한다. 확인된 XML: src/main/resources/org/zerock/mapper/BoardMapper.xml. SQL 종류: insert; 참조 테이블: tbl_board.

- 입력: board (BoardVO): 게시글 데이터 또는 게시글 작성 제한 값
- 반환: insertSelectKey 처리 데이터(Integer) 결과. 구체적인 반환식은 메서드 상세에 기록한다.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_mapper_BoardMapper.html#org_zerock_mapper_BoardMapper_insertSelectKey_BoardVO_)

## org.zerock.mapper.BoardMapper.read(Long)

게시글 상세 조회

MyBatis namespace org.zerock.mapper.BoardMapper의 statement read에 연결한다. XML 존재·일치 여부는 DB 매핑 문서에서 확인한다. 확인된 XML: src/main/resources/org/zerock/mapper/BoardMapper.xml. SQL 종류: select; 참조 테이블: tbl_member, tbl_board.

- 입력: bno (Long): 게시글 식별번호
- 반환: 조회된 대상 데이터. 단건 Mapper 조회에서 대상 행이 없으면 null일 수 있다.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_mapper_BoardMapper.html#org_zerock_mapper_BoardMapper_read_Long_)

## org.zerock.mapper.BoardMapper.delete(Long)

게시글 삭제

MyBatis namespace org.zerock.mapper.BoardMapper의 statement delete에 연결한다. XML 존재·일치 여부는 DB 매핑 문서에서 확인한다. 확인된 XML: src/main/resources/org/zerock/mapper/BoardMapper.xml. SQL 종류: delete; 참조 테이블: tbl_board.

- 입력: bno (Long): 게시글 식별번호
- 반환: SQL 실행으로 영향받은 행 수(대상 조건에 맞는 행이 없으면 0).
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_mapper_BoardMapper.html#org_zerock_mapper_BoardMapper_delete_Long_)

## org.zerock.mapper.BoardMapper.update(BoardVO)

게시글 수정

MyBatis namespace org.zerock.mapper.BoardMapper의 statement update에 연결한다. XML 존재·일치 여부는 DB 매핑 문서에서 확인한다. 확인된 XML: src/main/resources/org/zerock/mapper/BoardMapper.xml. SQL 종류: update; 참조 테이블: tbl_board.

- 입력: board (BoardVO): 게시글 데이터 또는 게시글 작성 제한 값
- 반환: SQL 실행으로 영향받은 행 수(대상 조건에 맞는 행이 없으면 0).
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_mapper_BoardMapper.html#org_zerock_mapper_BoardMapper_update_BoardVO_)

## org.zerock.mapper.BoardMapper.getTotalCount(Criteria)

검색 조건에 해당하는 게시글 총 개수 조회

MyBatis namespace org.zerock.mapper.BoardMapper의 statement getTotalCount에 연결한다. XML 존재·일치 여부는 DB 매핑 문서에서 확인한다. 확인된 XML: src/main/resources/org/zerock/mapper/BoardMapper.xml. SQL 종류: select; 참조 테이블: tbl_board.

- 입력: cri (Criteria): 페이징 및 검색 조건
- 반환: totalCount 처리 데이터(int) 결과. 구체적인 반환식은 메서드 상세에 기록한다.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_mapper_BoardMapper.html#org_zerock_mapper_BoardMapper_getTotalCount_Criteria_)

## org.zerock.mapper.BoardMapper.updateReplyCnt(Long,int)

댓글 수 증감

MyBatis namespace org.zerock.mapper.BoardMapper의 statement updateReplyCnt에 연결한다. XML 존재·일치 여부는 DB 매핑 문서에서 확인한다. 확인된 XML: src/main/resources/org/zerock/mapper/BoardMapper.xml. SQL 종류: update; 참조 테이블: tbl_board.

- 입력: bno (Long): 게시글 식별번호; amount (int): 페이지당 행 수 또는 댓글 수 증감량
- 반환: 없음
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_mapper_BoardMapper.html#org_zerock_mapper_BoardMapper_updateReplyCnt_Long_int_)

## org.zerock.mapper.BoardMapper.findByBno(Long)

게시글의 첨부파일 목록 조회

MyBatis namespace org.zerock.mapper.BoardMapper의 statement findByBno에 연결한다. XML 존재·일치 여부는 DB 매핑 문서에서 확인한다.

- 입력: bno (Long): 게시글 식별번호
- 반환: 조건에 해당하는 데이터 목록. 조회 결과가 없을 때의 빈 목록 처리는 구현 및 SQL을 참조한다.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_mapper_BoardMapper.html#org_zerock_mapper_BoardMapper_findByBno_Long_)

## org.zerock.mapper.BoardMapper.getListByWriter(String)

특정 작성자가 작성한 게시글 목록 조회 (마이페이지용)

MyBatis namespace org.zerock.mapper.BoardMapper의 statement getListByWriter에 연결한다. XML 존재·일치 여부는 DB 매핑 문서에서 확인한다. 확인된 XML: src/main/resources/org/zerock/mapper/BoardMapper.xml. SQL 종류: select; 참조 테이블: tbl_board.

- 입력: writer (String): 게시글 작성자 아이디
- 반환: 조건에 해당하는 데이터 목록. 조회 결과가 없을 때의 빈 목록 처리는 구현 및 SQL을 참조한다.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_mapper_BoardMapper.html#org_zerock_mapper_BoardMapper_getListByWriter_String_)

## org.zerock.mapper.BoardMapper.getDailyReviewListWithPaging(Criteria,String)

게시판 내 학식 리뷰 확인 목록 조회 (페이징 및 끼니 필터 포함, 당일 작성 여부 editable 계산)

MyBatis namespace org.zerock.mapper.BoardMapper의 statement getDailyReviewListWithPaging에 연결한다. XML 존재·일치 여부는 DB 매핑 문서에서 확인한다. 확인된 XML: src/main/resources/org/zerock/mapper/BoardMapper.xml. SQL 종류: select; 참조 테이블: tbl_daily_review, tbl_member.

- 입력: cri (Criteria): 페이징 및 검색 조건; mealTime (String): 끼니 코드(BREAKFAST 조식, LUNCH 중식; 조회 필터는 호출자 규약 참조)
- 반환: 조건에 해당하는 데이터 목록. 조회 결과가 없을 때의 빈 목록 처리는 구현 및 SQL을 참조한다.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_mapper_BoardMapper.html#org_zerock_mapper_BoardMapper_getDailyReviewListWithPaging_Criteria_String_)

## org.zerock.mapper.BoardMapper.getDailyReviewTotalCount(Criteria,String)

오늘 작성된 학식 리뷰 개수 조회 (끼니 필터 선택 가능)

MyBatis namespace org.zerock.mapper.BoardMapper의 statement getDailyReviewTotalCount에 연결한다. XML 존재·일치 여부는 DB 매핑 문서에서 확인한다. 확인된 XML: src/main/resources/org/zerock/mapper/BoardMapper.xml. SQL 종류: select; 참조 테이블: tbl_daily_review, tbl_member.

- 입력: cri (Criteria): 페이징 및 검색 조건; mealTime (String): 끼니 코드(BREAKFAST 조식, LUNCH 중식; 조회 필터는 호출자 규약 참조)
- 반환: dailyReviewTotalCount 처리 데이터(int) 결과. 구체적인 반환식은 메서드 상세에 기록한다.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_mapper_BoardMapper.html#org_zerock_mapper_BoardMapper_getDailyReviewTotalCount_Criteria_String_)

## org.zerock.mapper.BoardMapper.getDailyReviewSummary(String)

오늘 작성된 학식 리뷰의 평균 별점 및 별점별(1~5점) 개수 요약 조회 (끼니 필터 선택 가능)

MyBatis namespace org.zerock.mapper.BoardMapper의 statement getDailyReviewSummary에 연결한다. XML 존재·일치 여부는 DB 매핑 문서에서 확인한다. 확인된 XML: src/main/resources/org/zerock/mapper/BoardMapper.xml. SQL 종류: select; 참조 테이블: tbl_daily_review, tbl_member.

- 입력: mealTime (String): 끼니 코드(BREAKFAST 조식, LUNCH 중식; 조회 필터는 호출자 규약 참조)
- 반환: dailyReviewSummary 처리 데이터(DailyReviewSummary) 결과. 구체적인 반환식은 메서드 상세에 기록한다.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_mapper_BoardMapper.html#org_zerock_mapper_BoardMapper_getDailyReviewSummary_String_)

## org.zerock.mapper.BoardMapper.readDailyReview(Long)

특정 학식 리뷰 단건 조회 (당일 작성 여부 editable 포함)

MyBatis namespace org.zerock.mapper.BoardMapper의 statement readDailyReview에 연결한다. XML 존재·일치 여부는 DB 매핑 문서에서 확인한다. 확인된 XML: src/main/resources/org/zerock/mapper/BoardMapper.xml. SQL 종류: select; 참조 테이블: tbl_daily_review, tbl_member.

- 입력: dailyReviewId (Long): 당일 학식 리뷰 식별번호
- 반환: 조회된 대상 데이터. 단건 Mapper 조회에서 대상 행이 없으면 null일 수 있다.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_mapper_BoardMapper.html#org_zerock_mapper_BoardMapper_readDailyReview_Long_)

## org.zerock.mapper.BoardMapper.updateDailyReview(DailyReviewVO)

당일 작성한 본인의 학식 리뷰 수정 (작성일이 오늘 SYSDATE 와 같을 때만 수정 가능)

MyBatis namespace org.zerock.mapper.BoardMapper의 statement updateDailyReview에 연결한다. XML 존재·일치 여부는 DB 매핑 문서에서 확인한다. 확인된 XML: src/main/resources/org/zerock/mapper/BoardMapper.xml. SQL 종류: update; 참조 테이블: tbl_daily_review.

- 입력: review (DailyReviewVO): 처리할 리뷰 데이터
- 반환: SQL 실행으로 영향받은 행 수(대상 조건에 맞는 행이 없으면 0).
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_mapper_BoardMapper.html#org_zerock_mapper_BoardMapper_updateDailyReview_DailyReviewVO_)

## org.zerock.mapper.BoardMapper.deleteDailyReview(Long)

학식 리뷰 삭제 (이전 날짜 리뷰도 본인 또는 관리자는 삭제 가능)

MyBatis namespace org.zerock.mapper.BoardMapper의 statement deleteDailyReview에 연결한다. XML 존재·일치 여부는 DB 매핑 문서에서 확인한다. 확인된 XML: src/main/resources/org/zerock/mapper/BoardMapper.xml. SQL 종류: delete; 참조 테이블: tbl_daily_review.

- 입력: dailyReviewId (Long): 당일 학식 리뷰 식별번호
- 반환: SQL 실행으로 영향받은 행 수(대상 조건에 맞는 행이 없으면 0).
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_mapper_BoardMapper.html#org_zerock_mapper_BoardMapper_deleteDailyReview_Long_)

## org.zerock.mapper.BookmarkMapper.lockMenu(Long)

메뉴 북마크: lockMenu에서 조회 대상 행을 잠근다.

MyBatis namespace org.zerock.mapper.BookmarkMapper의 statement lockMenu에 연결한다. XML 존재·일치 여부는 DB 매핑 문서에서 확인한다. 확인된 XML: src/main/resources/org/zerock/mapper/BookmarkMapper.xml. SQL 종류: select; 참조 테이블: tbl_menu.

- 입력: menuId (Long): 음식 메뉴 식별번호
- 반환: lockMenu 처리 데이터(Long) 결과. 구체적인 반환식은 메서드 상세에 기록한다.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_mapper_BookmarkMapper.html#org_zerock_mapper_BookmarkMapper_lockMenu_Long_)

## org.zerock.mapper.BookmarkMapper.exists(Long,String)

메뉴 북마크: exists에서 조건에 맞는 건수 또는 존재 여부를 조회한다.

MyBatis namespace org.zerock.mapper.BookmarkMapper의 statement exists에 연결한다. XML 존재·일치 여부는 DB 매핑 문서에서 확인한다. 확인된 XML: src/main/resources/org/zerock/mapper/BookmarkMapper.xml. SQL 종류: select; 참조 테이블: tbl_bookmark.

- 입력: menuId (Long): 음식 메뉴 식별번호; userid (String): 회원 식별 아이디
- 반환: exists 처리 데이터(int) 결과. 구체적인 반환식은 메서드 상세에 기록한다.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_mapper_BookmarkMapper.html#org_zerock_mapper_BookmarkMapper_exists_Long_String_)

## org.zerock.mapper.BookmarkMapper.insert(BookmarkVO)

메뉴 북마크: 데이터를 저장한다.

MyBatis namespace org.zerock.mapper.BookmarkMapper의 statement insert에 연결한다. XML 존재·일치 여부는 DB 매핑 문서에서 확인한다. 확인된 XML: src/main/resources/org/zerock/mapper/BookmarkMapper.xml. SQL 종류: insert; 참조 테이블: tbl_bookmark.

- 입력: bookmark (BookmarkVO): bookmark 처리 데이터(BookmarkVO)
- 반환: SQL 실행으로 영향받은 행 수(대상 조건에 맞는 행이 없으면 0).
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_mapper_BookmarkMapper.html#org_zerock_mapper_BookmarkMapper_insert_BookmarkVO_)

## org.zerock.mapper.BookmarkMapper.delete(Long,String)

메뉴 북마크: 대상 데이터의 삭제 SQL을 실행한다.

MyBatis namespace org.zerock.mapper.BookmarkMapper의 statement delete에 연결한다. XML 존재·일치 여부는 DB 매핑 문서에서 확인한다. 확인된 XML: src/main/resources/org/zerock/mapper/BookmarkMapper.xml. SQL 종류: delete; 참조 테이블: tbl_bookmark.

- 입력: menuId (Long): 음식 메뉴 식별번호; userid (String): 회원 식별 아이디
- 반환: SQL 실행으로 영향받은 행 수(대상 조건에 맞는 행이 없으면 0).
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_mapper_BookmarkMapper.html#org_zerock_mapper_BookmarkMapper_delete_Long_String_)

## org.zerock.mapper.BookmarkMapper.countByMenu(Long)

메뉴 북마크: countByMenu에서 조건에 맞는 건수 또는 존재 여부를 조회한다.

MyBatis namespace org.zerock.mapper.BookmarkMapper의 statement countByMenu에 연결한다. XML 존재·일치 여부는 DB 매핑 문서에서 확인한다. 확인된 XML: src/main/resources/org/zerock/mapper/BookmarkMapper.xml. SQL 종류: select; 참조 테이블: tbl_bookmark.

- 입력: menuId (Long): 음식 메뉴 식별번호
- 반환: countByMenu 처리 데이터(int) 결과. 구체적인 반환식은 메서드 상세에 기록한다.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_mapper_BookmarkMapper.html#org_zerock_mapper_BookmarkMapper_countByMenu_Long_)

## org.zerock.mapper.BookmarkMapper.getListByUser(String)

메뉴 북마크: getListByUser에서 지정 조건에 맞는 목록을 조회한다.

MyBatis namespace org.zerock.mapper.BookmarkMapper의 statement getListByUser에 연결한다. XML 존재·일치 여부는 DB 매핑 문서에서 확인한다. 확인된 XML: src/main/resources/org/zerock/mapper/BookmarkMapper.xml. SQL 종류: select; 참조 테이블: tbl_bookmark.

- 입력: userid (String): 회원 식별 아이디
- 반환: 조건에 해당하는 데이터 목록. 조회 결과가 없을 때의 빈 목록 처리는 구현 및 SQL을 참조한다.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_mapper_BookmarkMapper.html#org_zerock_mapper_BookmarkMapper_getListByUser_String_)

## org.zerock.mapper.BookmarkMapper.refreshCount(Long)

메뉴 북마크: refreshCount에서 대상 데이터를 갱신한다.

MyBatis namespace org.zerock.mapper.BookmarkMapper의 statement refreshCount에 연결한다. XML 존재·일치 여부는 DB 매핑 문서에서 확인한다. 확인된 XML: src/main/resources/org/zerock/mapper/BookmarkMapper.xml. SQL 종류: update; 참조 테이블: tbl_menu, tbl_bookmark.

- 입력: menuId (Long): 음식 메뉴 식별번호
- 반환: SQL 실행으로 영향받은 행 수(대상 조건에 맞는 행이 없으면 0).
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_mapper_BookmarkMapper.html#org_zerock_mapper_BookmarkMapper_refreshCount_Long_)

## org.zerock.mapper.DailyDietMapper.getDietList(int,String)

DailyDiet: getDietList에서 대상 정보를 조회한다.

MyBatis namespace org.zerock.mapper.DailyDietMapper의 statement getDietList에 연결한다. XML 존재·일치 여부는 DB 매핑 문서에서 확인한다. 확인된 XML: src/main/resources/org/zerock/mapper/DailyDietMapper.xml. SQL 종류: select; 참조 테이블: tbl_bookmark, tbl_daily_diet, tbl_menu.

- 입력: dayOffset (int): DB 기준 오늘로부터의 날짜 차이(홈에서는 0과 1 사용); userid (String): 회원 식별 아이디
- 반환: 조건에 해당하는 데이터 목록. 조회 결과가 없을 때의 빈 목록 처리는 구현 및 SQL을 참조한다.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_mapper_DailyDietMapper.html#org_zerock_mapper_DailyDietMapper_getDietList_int_String_)

## org.zerock.mapper.DailyReviewMapper.today()

당일 끼니별 학식 리뷰: today에서 선언된 입력에 대한 처리 절차를 수행한다.

MyBatis namespace org.zerock.mapper.DailyReviewMapper의 statement today에 연결한다. XML 존재·일치 여부는 DB 매핑 문서에서 확인한다. 확인된 XML: src/main/resources/org/zerock/mapper/DailyReviewMapper.xml. SQL 종류: select; 참조 테이블: 직접 테이블 참조 없음.

- 입력: 없음
- 반환: 주간 식단 계산 기준 날짜 결과. 구체적인 반환식은 메서드 상세에 기록한다.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_mapper_DailyReviewMapper.html#org_zerock_mapper_DailyReviewMapper_today__)

## org.zerock.mapper.DailyReviewMapper.lockUser(String)

당일 끼니별 학식 리뷰: lockUser에서 조회 대상 행을 잠근다.

MyBatis namespace org.zerock.mapper.DailyReviewMapper의 statement lockUser에 연결한다. XML 존재·일치 여부는 DB 매핑 문서에서 확인한다. 확인된 XML: src/main/resources/org/zerock/mapper/DailyReviewMapper.xml. SQL 종류: select; 참조 테이블: tbl_member.

- 입력: userid (String): 회원 식별 아이디
- 반환: lockUser 처리 데이터(String) 결과. 구체적인 반환식은 메서드 상세에 기록한다.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_mapper_DailyReviewMapper.html#org_zerock_mapper_DailyReviewMapper_lockUser_String_)

## org.zerock.mapper.DailyReviewMapper.getSummary(Date,String)

당일 끼니별 학식 리뷰: 리뷰 별점 통계를 조회한다.

MyBatis namespace org.zerock.mapper.DailyReviewMapper의 statement getSummary에 연결한다. XML 존재·일치 여부는 DB 매핑 문서에서 확인한다. 확인된 XML: src/main/resources/org/zerock/mapper/DailyReviewMapper.xml. SQL 종류: select; 참조 테이블: tbl_daily_review.

- 입력: serveDate (Date): 식단 제공 날짜; mealTime (String): 끼니 코드(BREAKFAST 조식, LUNCH 중식; 조회 필터는 호출자 규약 참조)
- 반환: 평균 별점, 리뷰 개수와 별점별 개수를 포함하는 집계 결과.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_mapper_DailyReviewMapper.html#org_zerock_mapper_DailyReviewMapper_getSummary_Date_String_)

## org.zerock.mapper.DailyReviewMapper.getList(Date,long,long,String)

당일 끼니별 학식 리뷰: 목록을 조회한다.

MyBatis namespace org.zerock.mapper.DailyReviewMapper의 statement getList에 연결한다. XML 존재·일치 여부는 DB 매핑 문서에서 확인한다. 확인된 XML: src/main/resources/org/zerock/mapper/DailyReviewMapper.xml. SQL 종류: select; 참조 테이블: tbl_daily_review, tbl_member.

- 입력: serveDate (Date): 식단 제공 날짜; start (long): 조회 시작 행 번호; end (long): 조회 마지막 행 번호; mealTime (String): 끼니 코드(BREAKFAST 조식, LUNCH 중식; 조회 필터는 호출자 규약 참조)
- 반환: 조건에 해당하는 데이터 목록. 조회 결과가 없을 때의 빈 목록 처리는 구현 및 SQL을 참조한다.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_mapper_DailyReviewMapper.html#org_zerock_mapper_DailyReviewMapper_getList_Date_long_long_String_)

## org.zerock.mapper.DailyReviewMapper.findOwn(Date,String,String)

당일 끼니별 학식 리뷰: findOwn에서 대상 정보를 조회한다.

MyBatis namespace org.zerock.mapper.DailyReviewMapper의 statement findOwn에 연결한다. XML 존재·일치 여부는 DB 매핑 문서에서 확인한다. 확인된 XML: src/main/resources/org/zerock/mapper/DailyReviewMapper.xml. SQL 종류: select; 참조 테이블: tbl_daily_review, tbl_member.

- 입력: serveDate (Date): 식단 제공 날짜; userid (String): 회원 식별 아이디; mealTime (String): 끼니 코드(BREAKFAST 조식, LUNCH 중식; 조회 필터는 호출자 규약 참조)
- 반환: 조회된 대상 데이터. 단건 Mapper 조회에서 대상 행이 없으면 null일 수 있다.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_mapper_DailyReviewMapper.html#org_zerock_mapper_DailyReviewMapper_findOwn_Date_String_String_)

## org.zerock.mapper.DailyReviewMapper.read(Long)

당일 끼니별 학식 리뷰: 식별 조건으로 단건 정보를 조회한다.

MyBatis namespace org.zerock.mapper.DailyReviewMapper의 statement read에 연결한다. XML 존재·일치 여부는 DB 매핑 문서에서 확인한다. 확인된 XML: src/main/resources/org/zerock/mapper/DailyReviewMapper.xml. SQL 종류: select; 참조 테이블: tbl_daily_review, tbl_member.

- 입력: reviewId (Long): 당일 끼니별 학식 리뷰 식별번호
- 반환: 조회된 대상 데이터. 단건 Mapper 조회에서 대상 행이 없으면 null일 수 있다.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_mapper_DailyReviewMapper.html#org_zerock_mapper_DailyReviewMapper_read_Long_)

## org.zerock.mapper.DailyReviewMapper.insert(DailyReviewVO)

당일 끼니별 학식 리뷰: 데이터를 저장한다.

MyBatis namespace org.zerock.mapper.DailyReviewMapper의 statement insert에 연결한다. XML 존재·일치 여부는 DB 매핑 문서에서 확인한다. 확인된 XML: src/main/resources/org/zerock/mapper/DailyReviewMapper.xml. SQL 종류: insert; 참조 테이블: tbl_daily_review, tbl_daily_diet.

- 입력: review (DailyReviewVO): 처리할 리뷰 데이터
- 반환: SQL 실행으로 영향받은 행 수(대상 조건에 맞는 행이 없으면 0).
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_mapper_DailyReviewMapper.html#org_zerock_mapper_DailyReviewMapper_insert_DailyReviewVO_)

## org.zerock.mapper.DailyReviewMapper.update(DailyReviewVO)

당일 끼니별 학식 리뷰: 데이터를 갱신한다.

MyBatis namespace org.zerock.mapper.DailyReviewMapper의 statement update에 연결한다. XML 존재·일치 여부는 DB 매핑 문서에서 확인한다. 확인된 XML: src/main/resources/org/zerock/mapper/DailyReviewMapper.xml. SQL 종류: update; 참조 테이블: tbl_daily_review.

- 입력: review (DailyReviewVO): 처리할 리뷰 데이터
- 반환: SQL 실행으로 영향받은 행 수(대상 조건에 맞는 행이 없으면 0).
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_mapper_DailyReviewMapper.html#org_zerock_mapper_DailyReviewMapper_update_DailyReviewVO_)

## org.zerock.mapper.DailyReviewMapper.delete(Long,String)

당일 끼니별 학식 리뷰: 대상 데이터의 삭제 SQL을 실행한다.

MyBatis namespace org.zerock.mapper.DailyReviewMapper의 statement delete에 연결한다. XML 존재·일치 여부는 DB 매핑 문서에서 확인한다. 확인된 XML: src/main/resources/org/zerock/mapper/DailyReviewMapper.xml. SQL 종류: delete; 참조 테이블: tbl_daily_review.

- 입력: reviewId (Long): 당일 끼니별 학식 리뷰 식별번호; userid (String): 회원 식별 아이디
- 반환: SQL 실행으로 영향받은 행 수(대상 조건에 맞는 행이 없으면 0).
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_mapper_DailyReviewMapper.html#org_zerock_mapper_DailyReviewMapper_delete_Long_String_)

## org.zerock.mapper.MemberMapper.read(String)

회원가입·학생 메일 인증·회원 정보: 식별 조건으로 단건 정보를 조회한다.

MyBatis namespace org.zerock.mapper.MemberMapper의 statement read에 연결한다. XML 존재·일치 여부는 DB 매핑 문서에서 확인한다. 확인된 XML: src/main/resources/org/zerock/mapper/MemberMapper.xml. SQL 종류: select; 참조 테이블: tbl_member, tbl_member_auth.

- 입력: userid (String): 회원 식별 아이디
- 반환: 조회된 대상 데이터. 단건 Mapper 조회에서 대상 행이 없으면 null일 수 있다.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_mapper_MemberMapper.html#org_zerock_mapper_MemberMapper_read_String_)

## org.zerock.mapper.MemberMapper.checkId(String)

회원가입·학생 메일 인증·회원 정보: 아이디 사용 가능 여부를 조회한다.

MyBatis namespace org.zerock.mapper.MemberMapper의 statement checkId에 연결한다. XML 존재·일치 여부는 DB 매핑 문서에서 확인한다. 확인된 XML: src/main/resources/org/zerock/mapper/MemberMapper.xml. SQL 종류: select; 참조 테이블: tbl_member.

- 입력: userid (String): 회원 식별 아이디
- 반환: checkId 처리 데이터(int) 결과. 구체적인 반환식은 메서드 상세에 기록한다.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_mapper_MemberMapper.html#org_zerock_mapper_MemberMapper_checkId_String_)

## org.zerock.mapper.MemberMapper.insertMember(MemberVO)

회원가입·학생 메일 인증·회원 정보: insertMember에서 데이터를 추가한다.

MyBatis namespace org.zerock.mapper.MemberMapper의 statement insertMember에 연결한다. XML 존재·일치 여부는 DB 매핑 문서에서 확인한다. 확인된 XML: src/main/resources/org/zerock/mapper/MemberMapper.xml. SQL 종류: insert; 참조 테이블: tbl_member.

- 입력: member (MemberVO): member 처리 데이터(MemberVO)
- 반환: SQL 실행으로 영향받은 행 수(대상 조건에 맞는 행이 없으면 0).
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_mapper_MemberMapper.html#org_zerock_mapper_MemberMapper_insertMember_MemberVO_)

## org.zerock.mapper.MemberMapper.insertAuth(AuthVO)

회원가입·학생 메일 인증·회원 정보: insertAuth에서 데이터를 추가한다.

MyBatis namespace org.zerock.mapper.MemberMapper의 statement insertAuth에 연결한다. XML 존재·일치 여부는 DB 매핑 문서에서 확인한다. 확인된 XML: src/main/resources/org/zerock/mapper/MemberMapper.xml. SQL 종류: insert; 참조 테이블: tbl_member_auth.

- 입력: auth (AuthVO): 회원 권한 코드
- 반환: SQL 실행으로 영향받은 행 수(대상 조건에 맞는 행이 없으면 0).
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_mapper_MemberMapper.html#org_zerock_mapper_MemberMapper_insertAuth_AuthVO_)

## org.zerock.mapper.MemberMapper.updateMember(MemberVO)

회원가입·학생 메일 인증·회원 정보: 이름과 선택적 새 비밀번호를 검증하여 수정한다.

MyBatis namespace org.zerock.mapper.MemberMapper의 statement updateMember에 연결한다. XML 존재·일치 여부는 DB 매핑 문서에서 확인한다. 확인된 XML: src/main/resources/org/zerock/mapper/MemberMapper.xml. SQL 종류: update; 참조 테이블: tbl_member.

- 입력: member (MemberVO): member 처리 데이터(MemberVO)
- 반환: SQL 실행으로 영향받은 행 수(대상 조건에 맞는 행이 없으면 0).
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_mapper_MemberMapper.html#org_zerock_mapper_MemberMapper_updateMember_MemberVO_)

## org.zerock.mapper.MenuMapper.getList()

음식 메뉴 조회: 목록을 조회한다.

MyBatis namespace org.zerock.mapper.MenuMapper의 statement getList에 연결한다. XML 존재·일치 여부는 DB 매핑 문서에서 확인한다. 확인된 XML: src/main/resources/org/zerock/mapper/MenuMapper.xml. SQL 종류: select; 참조 테이블: tbl_menu.

- 입력: 없음
- 반환: 조건에 해당하는 데이터 목록. 조회 결과가 없을 때의 빈 목록 처리는 구현 및 SQL을 참조한다.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_mapper_MenuMapper.html#org_zerock_mapper_MenuMapper_getList__)

## org.zerock.mapper.MenuMapper.getListByCategory(String,String)

음식 메뉴 조회: getListByCategory에서 지정 조건에 맞는 목록을 조회한다.

MyBatis namespace org.zerock.mapper.MenuMapper의 statement getListByCategory에 연결한다. XML 존재·일치 여부는 DB 매핑 문서에서 확인한다. 확인된 XML: src/main/resources/org/zerock/mapper/MenuMapper.xml. SQL 종류: select; 참조 테이블: tbl_bookmark, tbl_menu.

- 입력: category (String): 메뉴 카테고리 코드(MAIN, SIDE, DESSERT, DRINK, ETC); userid (String): 회원 식별 아이디
- 반환: 조건에 해당하는 데이터 목록. 조회 결과가 없을 때의 빈 목록 처리는 구현 및 SQL을 참조한다.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_mapper_MenuMapper.html#org_zerock_mapper_MenuMapper_getListByCategory_String_String_)

## org.zerock.mapper.MenuMapper.read(Long)

음식 메뉴 조회: 식별 조건으로 단건 정보를 조회한다.

MyBatis namespace org.zerock.mapper.MenuMapper의 statement read에 연결한다. XML 존재·일치 여부는 DB 매핑 문서에서 확인한다. 확인된 XML: src/main/resources/org/zerock/mapper/MenuMapper.xml. SQL 종류: select; 참조 테이블: tbl_menu.

- 입력: menuId (Long): 음식 메뉴 식별번호
- 반환: 조회된 대상 데이터. 단건 Mapper 조회에서 대상 행이 없으면 null일 수 있다.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_mapper_MenuMapper.html#org_zerock_mapper_MenuMapper_read_Long_)

## org.zerock.mapper.MenuMapper.getCountByCategory(String)

음식 메뉴 조회: getCountByCategory에서 조건에 맞는 건수 또는 존재 여부를 조회한다.

MyBatis namespace org.zerock.mapper.MenuMapper의 statement getCountByCategory에 연결한다. XML 존재·일치 여부는 DB 매핑 문서에서 확인한다. 확인된 XML: src/main/resources/org/zerock/mapper/MenuMapper.xml. SQL 종류: select; 참조 테이블: tbl_menu.

- 입력: category (String): 메뉴 카테고리 코드(MAIN, SIDE, DESSERT, DRINK, ETC)
- 반환: countByCategory 처리 데이터(int) 결과. 구체적인 반환식은 메서드 상세에 기록한다.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_mapper_MenuMapper.html#org_zerock_mapper_MenuMapper_getCountByCategory_String_)

## org.zerock.mapper.MenuMapper.getBookmarkedListByUserid(String)

음식 메뉴 조회: getBookmarkedListByUserid에서 대상 정보를 조회한다.

MyBatis namespace org.zerock.mapper.MenuMapper의 statement getBookmarkedListByUserid에 연결한다. XML 존재·일치 여부는 DB 매핑 문서에서 확인한다. 확인된 XML: src/main/resources/org/zerock/mapper/MenuMapper.xml. SQL 종류: select; 참조 테이블: tbl_bookmark, tbl_menu.

- 입력: userid (String): 회원 식별 아이디
- 반환: 조건에 해당하는 데이터 목록. 조회 결과가 없을 때의 빈 목록 처리는 구현 및 SQL을 참조한다.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_mapper_MenuMapper.html#org_zerock_mapper_MenuMapper_getBookmarkedListByUserid_String_)

## org.zerock.mapper.MenuReviewMapper.lockMenu(Long)

음식별 별점과 리뷰: lockMenu에서 조회 대상 행을 잠근다.

MyBatis namespace org.zerock.mapper.MenuReviewMapper의 statement lockMenu에 연결한다. XML 존재·일치 여부는 DB 매핑 문서에서 확인한다. 확인된 XML: src/main/resources/org/zerock/mapper/MenuReviewMapper.xml. SQL 종류: select; 참조 테이블: tbl_menu.

- 입력: menuId (Long): 음식 메뉴 식별번호
- 반환: lockMenu 처리 데이터(Long) 결과. 구체적인 반환식은 메서드 상세에 기록한다.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_mapper_MenuReviewMapper.html#org_zerock_mapper_MenuReviewMapper_lockMenu_Long_)

## org.zerock.mapper.MenuReviewMapper.getList(Long,long,long)

음식별 별점과 리뷰: 목록을 조회한다.

MyBatis namespace org.zerock.mapper.MenuReviewMapper의 statement getList에 연결한다. XML 존재·일치 여부는 DB 매핑 문서에서 확인한다. 확인된 XML: src/main/resources/org/zerock/mapper/MenuReviewMapper.xml. SQL 종류: select; 참조 테이블: tbl_menu_review, tbl_member.

- 입력: menuId (Long): 음식 메뉴 식별번호; start (long): 조회 시작 행 번호; end (long): 조회 마지막 행 번호
- 반환: 조건에 해당하는 데이터 목록. 조회 결과가 없을 때의 빈 목록 처리는 구현 및 SQL을 참조한다.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_mapper_MenuReviewMapper.html#org_zerock_mapper_MenuReviewMapper_getList_Long_long_long_)

## org.zerock.mapper.MenuReviewMapper.getListByUserid(String)

음식별 별점과 리뷰: getListByUserid에서 지정 조건에 맞는 목록을 조회한다.

MyBatis namespace org.zerock.mapper.MenuReviewMapper의 statement getListByUserid에 연결한다. XML 존재·일치 여부는 DB 매핑 문서에서 확인한다. 확인된 XML: src/main/resources/org/zerock/mapper/MenuReviewMapper.xml. SQL 종류: select; 참조 테이블: tbl_menu_review, tbl_member, tbl_menu.

- 입력: userid (String): 회원 식별 아이디
- 반환: 조건에 해당하는 데이터 목록. 조회 결과가 없을 때의 빈 목록 처리는 구현 및 SQL을 참조한다.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_mapper_MenuReviewMapper.html#org_zerock_mapper_MenuReviewMapper_getListByUserid_String_)

## org.zerock.mapper.MenuReviewMapper.read(Long)

음식별 별점과 리뷰: 식별 조건으로 단건 정보를 조회한다.

MyBatis namespace org.zerock.mapper.MenuReviewMapper의 statement read에 연결한다. XML 존재·일치 여부는 DB 매핑 문서에서 확인한다. 확인된 XML: src/main/resources/org/zerock/mapper/MenuReviewMapper.xml. SQL 종류: select; 참조 테이블: tbl_menu_review, tbl_member.

- 입력: reviewId (Long): 음식별 리뷰 식별번호
- 반환: 조회된 대상 데이터. 단건 Mapper 조회에서 대상 행이 없으면 null일 수 있다.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_mapper_MenuReviewMapper.html#org_zerock_mapper_MenuReviewMapper_read_Long_)

## org.zerock.mapper.MenuReviewMapper.countToday(Long,String)

음식별 별점과 리뷰: countToday에서 조건에 맞는 건수 또는 존재 여부를 조회한다.

MyBatis namespace org.zerock.mapper.MenuReviewMapper의 statement countToday에 연결한다. XML 존재·일치 여부는 DB 매핑 문서에서 확인한다. 확인된 XML: src/main/resources/org/zerock/mapper/MenuReviewMapper.xml. SQL 종류: select; 참조 테이블: tbl_menu_review.

- 입력: menuId (Long): 음식 메뉴 식별번호; userid (String): 회원 식별 아이디
- 반환: countToday 처리 데이터(int) 결과. 구체적인 반환식은 메서드 상세에 기록한다.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_mapper_MenuReviewMapper.html#org_zerock_mapper_MenuReviewMapper_countToday_Long_String_)

## org.zerock.mapper.MenuReviewMapper.getSummary(Long)

음식별 별점과 리뷰: 리뷰 별점 통계를 조회한다.

MyBatis namespace org.zerock.mapper.MenuReviewMapper의 statement getSummary에 연결한다. XML 존재·일치 여부는 DB 매핑 문서에서 확인한다. 확인된 XML: src/main/resources/org/zerock/mapper/MenuReviewMapper.xml. SQL 종류: select; 참조 테이블: tbl_menu_review.

- 입력: menuId (Long): 음식 메뉴 식별번호
- 반환: 평균 별점, 리뷰 개수와 별점별 개수를 포함하는 집계 결과.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_mapper_MenuReviewMapper.html#org_zerock_mapper_MenuReviewMapper_getSummary_Long_)

## org.zerock.mapper.MenuReviewMapper.insert(MenuReviewVO)

음식별 별점과 리뷰: 데이터를 저장한다.

MyBatis namespace org.zerock.mapper.MenuReviewMapper의 statement insert에 연결한다. XML 존재·일치 여부는 DB 매핑 문서에서 확인한다. 확인된 XML: src/main/resources/org/zerock/mapper/MenuReviewMapper.xml. SQL 종류: insert; 참조 테이블: tbl_menu_review.

- 입력: review (MenuReviewVO): 처리할 리뷰 데이터
- 반환: SQL 실행으로 영향받은 행 수(대상 조건에 맞는 행이 없으면 0).
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_mapper_MenuReviewMapper.html#org_zerock_mapper_MenuReviewMapper_insert_MenuReviewVO_)

## org.zerock.mapper.MenuReviewMapper.update(MenuReviewVO)

음식별 별점과 리뷰: 데이터를 갱신한다.

MyBatis namespace org.zerock.mapper.MenuReviewMapper의 statement update에 연결한다. XML 존재·일치 여부는 DB 매핑 문서에서 확인한다. 확인된 XML: src/main/resources/org/zerock/mapper/MenuReviewMapper.xml. SQL 종류: update; 참조 테이블: tbl_menu_review.

- 입력: review (MenuReviewVO): 처리할 리뷰 데이터
- 반환: SQL 실행으로 영향받은 행 수(대상 조건에 맞는 행이 없으면 0).
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_mapper_MenuReviewMapper.html#org_zerock_mapper_MenuReviewMapper_update_MenuReviewVO_)

## org.zerock.mapper.MenuReviewMapper.delete(Long,Long,String)

음식별 별점과 리뷰: 대상 데이터의 삭제 SQL을 실행한다.

MyBatis namespace org.zerock.mapper.MenuReviewMapper의 statement delete에 연결한다. XML 존재·일치 여부는 DB 매핑 문서에서 확인한다. 확인된 XML: src/main/resources/org/zerock/mapper/MenuReviewMapper.xml. SQL 종류: update; 참조 테이블: tbl_menu_review.

- 입력: menuId (Long): 음식 메뉴 식별번호; reviewId (Long): 음식별 리뷰 식별번호; userid (String): 회원 식별 아이디
- 반환: SQL 실행으로 영향받은 행 수(대상 조건에 맞는 행이 없으면 0).
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_mapper_MenuReviewMapper.html#org_zerock_mapper_MenuReviewMapper_delete_Long_Long_String_)

## org.zerock.mapper.MenuReviewMapper.refreshAverage(Long)

음식별 별점과 리뷰: refreshAverage에서 대상 데이터를 갱신한다.

MyBatis namespace org.zerock.mapper.MenuReviewMapper의 statement refreshAverage에 연결한다. XML 존재·일치 여부는 DB 매핑 문서에서 확인한다. 확인된 XML: src/main/resources/org/zerock/mapper/MenuReviewMapper.xml. SQL 종류: update; 참조 테이블: tbl_menu, tbl_menu_review.

- 입력: menuId (Long): 음식 메뉴 식별번호
- 반환: SQL 실행으로 영향받은 행 수(대상 조건에 맞는 행이 없으면 0).
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_mapper_MenuReviewMapper.html#org_zerock_mapper_MenuReviewMapper_refreshAverage_Long_)

## org.zerock.mapper.PreferredMenuMapper.list(String,Integer,String)

관리자 선호 메뉴 조회: 조건에 맞는 목록을 조회한다.

MyBatis namespace org.zerock.mapper.PreferredMenuMapper의 statement list에 연결한다. XML 존재·일치 여부는 DB 매핑 문서에서 확인한다. 확인된 XML: src/main/resources/org/zerock/mapper/PreferredMenuMapper.xml. SQL 종류: select; 참조 테이블: tbl_menu, tbl_menu_review, tbl_bookmark, tbl_daily_diet.

- 입력: category (String): 메뉴 카테고리 코드(MAIN, SIDE, DESSERT, DRINK, ETC); ratingBand (Integer): 평점 구간 필터; sort (String): 정렬 기준(recent, name, bookmarks)
- 반환: 조건에 해당하는 데이터 목록. 조회 결과가 없을 때의 빈 목록 처리는 구현 및 SQL을 참조한다.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_mapper_PreferredMenuMapper.html#org_zerock_mapper_PreferredMenuMapper_list_String_Integer_String_)

## org.zerock.mapper.ReplyMapper.insert(ReplyVO)

댓글 등록

MyBatis namespace org.zerock.mapper.ReplyMapper의 statement insert에 연결한다. XML 존재·일치 여부는 DB 매핑 문서에서 확인한다. 확인된 XML: src/main/resources/org/zerock/mapper/ReplyMapper.xml. SQL 종류: insert; 참조 테이블: tbl_reply.

- 입력: vo (ReplyVO): vo 처리 데이터(ReplyVO)
- 반환: SQL 실행으로 영향받은 행 수(대상 조건에 맞는 행이 없으면 0).
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_mapper_ReplyMapper.html#org_zerock_mapper_ReplyMapper_insert_ReplyVO_)

## org.zerock.mapper.ReplyMapper.read(Long)

댓글 상세 조회

MyBatis namespace org.zerock.mapper.ReplyMapper의 statement read에 연결한다. XML 존재·일치 여부는 DB 매핑 문서에서 확인한다. 확인된 XML: src/main/resources/org/zerock/mapper/ReplyMapper.xml. SQL 종류: select; 참조 테이블: tbl_member, tbl_reply.

- 입력: rno (Long): 댓글 식별번호
- 반환: 조회된 대상 데이터. 단건 Mapper 조회에서 대상 행이 없으면 null일 수 있다.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_mapper_ReplyMapper.html#org_zerock_mapper_ReplyMapper_read_Long_)

## org.zerock.mapper.ReplyMapper.delete(Long)

댓글 삭제

MyBatis namespace org.zerock.mapper.ReplyMapper의 statement delete에 연결한다. XML 존재·일치 여부는 DB 매핑 문서에서 확인한다. 확인된 XML: src/main/resources/org/zerock/mapper/ReplyMapper.xml. SQL 종류: delete; 참조 테이블: tbl_reply.

- 입력: rno (Long): 댓글 식별번호
- 반환: SQL 실행으로 영향받은 행 수(대상 조건에 맞는 행이 없으면 0).
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_mapper_ReplyMapper.html#org_zerock_mapper_ReplyMapper_delete_Long_)

## org.zerock.mapper.ReplyMapper.update(ReplyVO)

댓글 수정

MyBatis namespace org.zerock.mapper.ReplyMapper의 statement update에 연결한다. XML 존재·일치 여부는 DB 매핑 문서에서 확인한다. 확인된 XML: src/main/resources/org/zerock/mapper/ReplyMapper.xml. SQL 종류: update; 참조 테이블: tbl_reply.

- 입력: reply (ReplyVO): 댓글 데이터 또는 댓글 작성 제한 값
- 반환: SQL 실행으로 영향받은 행 수(대상 조건에 맞는 행이 없으면 0).
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_mapper_ReplyMapper.html#org_zerock_mapper_ReplyMapper_update_ReplyVO_)

## org.zerock.mapper.ReplyMapper.getList(Long)

특정 게시글의 댓글 전체 목록 조회

MyBatis namespace org.zerock.mapper.ReplyMapper의 statement getList에 연결한다. XML 존재·일치 여부는 DB 매핑 문서에서 확인한다. 확인된 XML: src/main/resources/org/zerock/mapper/ReplyMapper.xml. SQL 종류: select; 참조 테이블: tbl_member, tbl_reply.

- 입력: bno (Long): 게시글 식별번호
- 반환: 조건에 해당하는 데이터 목록. 조회 결과가 없을 때의 빈 목록 처리는 구현 및 SQL을 참조한다.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_mapper_ReplyMapper.html#org_zerock_mapper_ReplyMapper_getList_Long_)

## org.zerock.mapper.ReplyMapper.getListWithPaging(Criteria,Long)

특정 게시글의 댓글 목록 조회 (페이징)

MyBatis namespace org.zerock.mapper.ReplyMapper의 statement getListWithPaging에 연결한다. XML 존재·일치 여부는 DB 매핑 문서에서 확인한다. 확인된 XML: src/main/resources/org/zerock/mapper/ReplyMapper.xml. SQL 종류: select; 참조 테이블: tbl_reply, tbl_member.

- 입력: cri (Criteria): 페이징 및 검색 조건; bno (Long): 게시글 식별번호
- 반환: 조건에 해당하는 데이터 목록. 조회 결과가 없을 때의 빈 목록 처리는 구현 및 SQL을 참조한다.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_mapper_ReplyMapper.html#org_zerock_mapper_ReplyMapper_getListWithPaging_Criteria_Long_)

## org.zerock.mapper.ReplyMapper.getCountByBno(Long)

특정 게시글의 댓글 수 조회

MyBatis namespace org.zerock.mapper.ReplyMapper의 statement getCountByBno에 연결한다. XML 존재·일치 여부는 DB 매핑 문서에서 확인한다. 확인된 XML: src/main/resources/org/zerock/mapper/ReplyMapper.xml. SQL 종류: select; 참조 테이블: tbl_reply.

- 입력: bno (Long): 게시글 식별번호
- 반환: countByBno 처리 데이터(int) 결과. 구체적인 반환식은 메서드 상세에 기록한다.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_mapper_ReplyMapper.html#org_zerock_mapper_ReplyMapper_getCountByBno_Long_)

## org.zerock.mapper.ReplyMapper.deleteAll(Long)

특정 게시글의 댓글 전체 삭제 (게시글 삭제 시 외래키 제약조건 해소용)

MyBatis namespace org.zerock.mapper.ReplyMapper의 statement deleteAll에 연결한다. XML 존재·일치 여부는 DB 매핑 문서에서 확인한다. 확인된 XML: src/main/resources/org/zerock/mapper/ReplyMapper.xml. SQL 종류: delete; 참조 테이블: tbl_reply.

- 입력: bno (Long): 게시글 식별번호
- 반환: SQL 실행으로 영향받은 행 수(대상 조건에 맞는 행이 없으면 0).
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_mapper_ReplyMapper.html#org_zerock_mapper_ReplyMapper_deleteAll_Long_)

## org.zerock.mapper.ReplyMapper.getListByReplyer(String)

특정 작성자가 작성한 댓글 목록 조회 (마이페이지용)

MyBatis namespace org.zerock.mapper.ReplyMapper의 statement getListByReplyer에 연결한다. XML 존재·일치 여부는 DB 매핑 문서에서 확인한다. 확인된 XML: src/main/resources/org/zerock/mapper/ReplyMapper.xml. SQL 종류: select; 참조 테이블: tbl_reply.

- 입력: replyer (String): 댓글 작성자 아이디
- 반환: 조건에 해당하는 데이터 목록. 조회 결과가 없을 때의 빈 목록 처리는 구현 및 SQL을 참조한다.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_mapper_ReplyMapper.html#org_zerock_mapper_ReplyMapper_getListByReplyer_String_)

## org.zerock.security.AdminRoleRefreshFilter.AdminRoleRefreshFilter(UserManagementService)

회수된 관리자 권한의 세션 무효화 객체의 초기 상태와 의존 객체를 설정한다.

선언된 값을 사용하며 구현 소스의 반환·대입 절차를 따른다.

- 입력: users (UserManagementService): 회원 권한 조회·변경 서비스
- 반환: 없음
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_security_AdminRoleRefreshFilter.html#org_zerock_security_AdminRoleRefreshFilter_AdminRoleRefreshFilter_UserManagementService_)

## org.zerock.security.AdminRoleRefreshFilter.shouldNotFilter(HttpServletRequest)

회수된 관리자 권한의 세션 무효화: 정적 리소스 요청의 필터 제외 여부를 반환한다.

본문에서 호출하는 주요 처리: request.getServletPath().startsWith, request.getServletPath.

- 입력: request (HttpServletRequest): 현재 HTTP 요청
- 반환: 본문의 비교·검사 조건을 만족하면 true, 만족하지 않으면 false.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_security_AdminRoleRefreshFilter.html#org_zerock_security_AdminRoleRefreshFilter_shouldNotFilter_HttpServletRequest_)

## org.zerock.security.AdminRoleRefreshFilter.doFilterInternal(HttpServletRequest,HttpServletResponse,FilterChain)

회수된 관리자 권한의 세션 무효화: 회수된 관리자 권한을 검사하고 요청을 이어 처리한다.

본문에서 호출하는 주요 처리: SecurityContextHolder.getContext().getAuthentication, SecurityContextHolder.getContext, auth.getAuthorities().stream().anyMatch, auth.getAuthorities().stream, auth.getAuthorities, "ROLE_ADMIN".equals, a.getAuthority, users.isAdmin 등. 조건 분기 2개가 있으며 분기별 반환식과 예외는 메서드 상세 및 구현 소스를 참조한다. 현재 스레드의 Spring Security 인증 컨텍스트를 사용한다.

- 입력: request (HttpServletRequest): 현재 HTTP 요청; response (HttpServletResponse): 현재 HTTP 응답; chain (FilterChain): 다음 보안·서블릿 필터 체인
- 반환: 없음
- 명시 예외: ServletException, IOException
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_security_AdminRoleRefreshFilter.html#org_zerock_security_AdminRoleRefreshFilter_doFilterInternal_HttpServletRequest_HttpServletResponse_FilterChain_)

## org.zerock.security.CustomAccessDeniedHandler.handle(HttpServletRequest,HttpServletResponse,AccessDeniedException)

인가 실패 리다이렉트: 접근 거부 요청을 오류 화면으로 이동시킨다.

본문에서 호출하는 주요 처리: response.sendRedirect.

- 입력: request (HttpServletRequest): 현재 HTTP 요청; response (HttpServletResponse): 현재 HTTP 응답; accessException (AccessDeniedException): 인가 실패 예외
- 반환: 없음
- 명시 예외: IOException, ServletException
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_security_CustomAccessDeniedHandler.html#org_zerock_security_CustomAccessDeniedHandler_handle_HttpServletRequest_HttpServletResponse_AccessDeniedException_)

## org.zerock.security.CustomLoginSuccessHandler.onAuthenticationSuccess(HttpServletRequest,HttpServletResponse,Authentication)

인증 성공 후 권한별 이동: 인증 성공 권한에 따라 리다이렉트한다.

본문에서 호출하는 주요 처리: auth.getAuthorities().forEach, auth.getAuthorities, roleNames.add, authority.getAuthority, roleNames.contains, response.sendRedirect. 조건 분기 2개가 있으며 분기별 반환식과 예외는 메서드 상세 및 구현 소스를 참조한다.

- 입력: request (HttpServletRequest): 현재 HTTP 요청; response (HttpServletResponse): 현재 HTTP 응답; auth (Authentication): 회원 권한 코드
- 반환: 없음
- 명시 예외: IOException, ServletException
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_security_CustomLoginSuccessHandler.html#org_zerock_security_CustomLoginSuccessHandler_onAuthenticationSuccess_HttpServletRequest_HttpServletResponse_Authentication_)

## org.zerock.security.CustomNoOpPasswordEncoder.encode(CharSequence)

원문 비밀번호 인코더: 입력 원문 비밀번호를 문자열로 반환한다.

본문에서 호출하는 주요 처리: rawPassword.toString.

- 입력: rawPassword (CharSequence): 검증할 원문 비밀번호
- 반환: encode 처리 데이터(String) 결과. 구체적인 반환식은 메서드 상세에 기록한다.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_security_CustomNoOpPasswordEncoder.html#org_zerock_security_CustomNoOpPasswordEncoder_encode_CharSequence_)

## org.zerock.security.CustomNoOpPasswordEncoder.matches(CharSequence,String)

원문 비밀번호 인코더: 원문과 저장된 비밀번호의 일치 여부를 비교한다.

본문에서 호출하는 주요 처리: rawPassword.toString().equals, rawPassword.toString.

- 입력: rawPassword (CharSequence): 검증할 원문 비밀번호; encodedPassword (String): 저장된 비교 대상 비밀번호
- 반환: 본문의 비교·검사 조건을 만족하면 true, 만족하지 않으면 false.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_security_CustomNoOpPasswordEncoder.html#org_zerock_security_CustomNoOpPasswordEncoder_matches_CharSequence_String_)

## org.zerock.security.CustomUserDetailsService.loadUserByUsername(String)

DB 기반 인증 사용자 조회: 아이디로 회원과 권한을 읽어 인증 객체로 변환한다.

본문에서 호출하는 주요 처리: memberMapper.read.

- 입력: userName (String): 회원 표시 이름
- 반환: loadUserByUsername 처리 데이터(UserDetails) 결과. 구체적인 반환식은 메서드 상세에 기록한다.
- 명시 예외: UsernameNotFoundException
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_security_CustomUserDetailsService.html#org_zerock_security_CustomUserDetailsService_loadUserByUsername_String_)

## org.zerock.security.domain.CustomUser.CustomUser(String,String,Collection<? extends GrantedAuthority>)

회원 정보를 포함하는 인증 사용자 객체의 초기 상태와 의존 객체를 설정한다.

본문에서 호출하는 주요 처리: super.

- 입력: username (String): 인증 사용자 이름; password (String): 인증용 비밀번호(문서에 값은 노출하지 않음); authorities (Collection<? extends GrantedAuthority>): 인증 사용자 권한 목록
- 반환: 없음
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_security_domain_CustomUser.html#org_zerock_security_domain_CustomUser_CustomUser_String_String_Collection___extends_GrantedAuthority__)

## org.zerock.security.domain.CustomUser.CustomUser(MemberVO)

회원 정보를 포함하는 인증 사용자 객체의 초기 상태와 의존 객체를 설정한다.

본문에서 호출하는 주요 처리: super, vo.getUserid, vo.getUserpw, vo.getAuthList().stream().map((auth)->new SimpleGrantedAuthority(auth.getAuth())).collect, vo.getAuthList().stream().map, vo.getAuthList().stream, vo.getAuthList, auth.getAuth 등.

- 입력: vo (MemberVO): vo 처리 데이터(MemberVO)
- 반환: 없음
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_security_domain_CustomUser.html#org_zerock_security_domain_CustomUser_CustomUser_MemberVO_)

## org.zerock.service.ActualMenuService.ActualMenuService(DataSource)

실제 제공 메뉴 보정 객체의 초기 상태와 의존 객체를 설정한다.

선언된 값을 사용하며 구현 소스의 반환·대입 절차를 따른다.

- 입력: source (DataSource): 주입받는 데이터 소스 또는 조회 SQL 조각
- 반환: 없음
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_ActualMenuService.html#org_zerock_service_ActualMenuService_ActualMenuService_DataSource_)

## org.zerock.service.ActualMenuService.search(String)

실제 제공 메뉴 보정: 이름으로 메뉴 후보를 검색한다.

본문에서 호출하는 주요 처리: jdbc.queryForList, query.trim. JdbcTemplate을 통해 SQL을 직접 실행한다. MyBatis Mapper를 거치지 않는다.

- 입력: query (String): 메뉴 검색어
- 반환: 조건에 해당하는 데이터 목록. 조회 결과가 없을 때의 빈 목록 처리는 구현 및 SQL을 참조한다.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_ActualMenuService.html#org_zerock_service_ActualMenuService_search_String_)

## org.zerock.service.ActualMenuService.replace(long,long,String,Long)

실제 제공 메뉴 보정: 현재 메뉴 번호를 검사하고 실제 제공 메뉴를 교체한다.

Spring 트랜잭션 경계에서 변경을 수행한다. 본문에서 호출하는 주요 처리: input.trim, name.isEmpty, name.length, jdbc.execute, jdbc.queryForList, rows.isEmpty, rows.get, ((Number)row.get("CURRENT_ID")).longValue 등. 조건 분기 7개가 있으며 분기별 반환식과 예외는 메서드 상세 및 구현 소스를 참조한다. JdbcTemplate을 통해 SQL을 직접 실행한다. MyBatis Mapper를 거치지 않는다.

- 입력: dietId (long): 식단 행 식별번호; expected (long): 클라이언트가 알고 있는 현재 메뉴 번호(경합 검사); input (String): 실제 메뉴 이름 입력; selected (Long): 선택한 기존 메뉴 번호(null이면 이름으로 조회·생성)
- 반환: 없음
- 명시 예외: ResponseStatusException
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_ActualMenuService.html#org_zerock_service_ActualMenuService_replace_long_long_String_Long_)

## org.zerock.service.BoardService.register(BoardVO)

게시글 및 첨부파일 등록

구현 클래스에서 실행할 서비스 계약이며, 구현별 검증과 예외는 해당 구현을 참조한다.

- 입력: board (BoardVO): 게시글 데이터 또는 게시글 작성 제한 값
- 반환: 없음
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_BoardService.html#org_zerock_service_BoardService_register_BoardVO_)

## org.zerock.service.BoardService.get(Long)

게시글 상세 조회

구현 클래스에서 실행할 서비스 계약이며, 구현별 검증과 예외는 해당 구현을 참조한다.

- 입력: bno (Long): 게시글 식별번호
- 반환: 조회된 대상 데이터. 단건 Mapper 조회에서 대상 행이 없으면 null일 수 있다.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_BoardService.html#org_zerock_service_BoardService_get_Long_)

## org.zerock.service.BoardService.modify(BoardVO)

게시글 및 첨부파일 수정

구현 클래스에서 실행할 서비스 계약이며, 구현별 검증과 예외는 해당 구현을 참조한다.

- 입력: board (BoardVO): 게시글 데이터 또는 게시글 작성 제한 값
- 반환: 데이터 변경 성공 여부. 구현의 영향받은 행 수 또는 성공 조건이 충족되면 true, 아니면 false.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_BoardService.html#org_zerock_service_BoardService_modify_BoardVO_)

## org.zerock.service.BoardService.remove(Long)

게시글 삭제 (댓글 및 첨부파일 일괄 삭제 포함)

구현 클래스에서 실행할 서비스 계약이며, 구현별 검증과 예외는 해당 구현을 참조한다.

- 입력: bno (Long): 게시글 식별번호
- 반환: 데이터 변경 성공 여부. 구현의 영향받은 행 수 또는 성공 조건이 충족되면 true, 아니면 false.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_BoardService.html#org_zerock_service_BoardService_remove_Long_)

## org.zerock.service.BoardService.getList(Criteria)

페이징 및 검색 조건이 적용된 게시글 목록 조회

구현 클래스에서 실행할 서비스 계약이며, 구현별 검증과 예외는 해당 구현을 참조한다.

- 입력: cri (Criteria): 페이징 및 검색 조건
- 반환: 조건에 해당하는 데이터 목록. 조회 결과가 없을 때의 빈 목록 처리는 구현 및 SQL을 참조한다.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_BoardService.html#org_zerock_service_BoardService_getList_Criteria_)

## org.zerock.service.BoardService.getTotal(Criteria)

검색 조건에 해당하는 전체 게시글 수 조회

구현 클래스에서 실행할 서비스 계약이며, 구현별 검증과 예외는 해당 구현을 참조한다.

- 입력: cri (Criteria): 페이징 및 검색 조건
- 반환: 조회 대상 전체 행 수 결과. 구체적인 반환식은 메서드 상세에 기록한다.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_BoardService.html#org_zerock_service_BoardService_getTotal_Criteria_)

## org.zerock.service.BoardService.getAttachList(Long)

특정 게시글의 첨부파일 목록 조회

구현 클래스에서 실행할 서비스 계약이며, 구현별 검증과 예외는 해당 구현을 참조한다.

- 입력: bno (Long): 게시글 식별번호
- 반환: 조건에 해당하는 데이터 목록. 조회 결과가 없을 때의 빈 목록 처리는 구현 및 SQL을 참조한다.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_BoardService.html#org_zerock_service_BoardService_getAttachList_Long_)

## org.zerock.service.BoardService.removeAttach(Long)

특정 게시글의 첨부파일 전체 삭제

구현 클래스에서 실행할 서비스 계약이며, 구현별 검증과 예외는 해당 구현을 참조한다.

- 입력: bno (Long): 게시글 식별번호
- 반환: 없음
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_BoardService.html#org_zerock_service_BoardService_removeAttach_Long_)

## org.zerock.service.BoardService.getListByWriter(String)

특정 작성자가 작성한 게시글 목록 조회 (마이페이지용)

구현 클래스에서 실행할 서비스 계약이며, 구현별 검증과 예외는 해당 구현을 참조한다.

- 입력: writer (String): 게시글 작성자 아이디
- 반환: 조건에 해당하는 데이터 목록. 조회 결과가 없을 때의 빈 목록 처리는 구현 및 SQL을 참조한다.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_BoardService.html#org_zerock_service_BoardService_getListByWriter_String_)

## org.zerock.service.BoardService.getDailyReviewList(Criteria,String)

게시판 내 학식 리뷰 확인 목록 조회 (페이징 및 끼니 필터 포함)

구현 클래스에서 실행할 서비스 계약이며, 구현별 검증과 예외는 해당 구현을 참조한다.

- 입력: cri (Criteria): 페이징 및 검색 조건; mealTime (String): 끼니 코드(BREAKFAST 조식, LUNCH 중식; 조회 필터는 호출자 규약 참조)
- 반환: 조건에 해당하는 데이터 목록. 조회 결과가 없을 때의 빈 목록 처리는 구현 및 SQL을 참조한다.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_BoardService.html#org_zerock_service_BoardService_getDailyReviewList_Criteria_String_)

## org.zerock.service.BoardService.getDailyReviewTotal(Criteria,String)

오늘 작성된 학식 리뷰 개수 조회 (끼니 필터 선택 가능)

구현 클래스에서 실행할 서비스 계약이며, 구현별 검증과 예외는 해당 구현을 참조한다.

- 입력: cri (Criteria): 페이징 및 검색 조건; mealTime (String): 끼니 코드(BREAKFAST 조식, LUNCH 중식; 조회 필터는 호출자 규약 참조)
- 반환: dailyReviewTotal 처리 데이터(int) 결과. 구체적인 반환식은 메서드 상세에 기록한다.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_BoardService.html#org_zerock_service_BoardService_getDailyReviewTotal_Criteria_String_)

## org.zerock.service.BoardService.getDailyReviewSummary(String)

오늘 작성된 학식 리뷰의 평균 별점 및 별점 분포 요약 조회 (끼니 필터 선택 가능)

구현 클래스에서 실행할 서비스 계약이며, 구현별 검증과 예외는 해당 구현을 참조한다.

- 입력: mealTime (String): 끼니 코드(BREAKFAST 조식, LUNCH 중식; 조회 필터는 호출자 규약 참조)
- 반환: dailyReviewSummary 처리 데이터(DailyReviewSummary) 결과. 구체적인 반환식은 메서드 상세에 기록한다.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_BoardService.html#org_zerock_service_BoardService_getDailyReviewSummary_String_)

## org.zerock.service.BoardService.getDailyReview(Long)

특정 학식 리뷰 단건 조회

구현 클래스에서 실행할 서비스 계약이며, 구현별 검증과 예외는 해당 구현을 참조한다.

- 입력: dailyReviewId (Long): 당일 학식 리뷰 식별번호
- 반환: 조회된 대상 데이터. 단건 Mapper 조회에서 대상 행이 없으면 null일 수 있다.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_BoardService.html#org_zerock_service_BoardService_getDailyReview_Long_)

## org.zerock.service.BoardService.modifyDailyReview(DailyReviewVO)

당일 작성한 본인의 학식 리뷰 수정 (작성일이 오늘 SYSDATE 와 같을 때만 가능)

구현 클래스에서 실행할 서비스 계약이며, 구현별 검증과 예외는 해당 구현을 참조한다.

- 입력: review (DailyReviewVO): 처리할 리뷰 데이터
- 반환: 데이터 변경 성공 여부. 구현의 영향받은 행 수 또는 성공 조건이 충족되면 true, 아니면 false.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_BoardService.html#org_zerock_service_BoardService_modifyDailyReview_DailyReviewVO_)

## org.zerock.service.BoardService.removeDailyReview(Long)

학식 리뷰 삭제 (이전 날짜 리뷰도 본인 또는 관리자는 삭제 가능)

구현 클래스에서 실행할 서비스 계약이며, 구현별 검증과 예외는 해당 구현을 참조한다.

- 입력: dailyReviewId (Long): 당일 학식 리뷰 식별번호
- 반환: 데이터 변경 성공 여부. 구현의 영향받은 행 수 또는 성공 조건이 충족되면 true, 아니면 false.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_BoardService.html#org_zerock_service_BoardService_removeDailyReview_Long_)

## org.zerock.service.BoardServiceImpl.register(BoardVO)

게시글과 첨부파일을 함께 등록한다.

Spring 트랜잭션 경계에서 변경을 수행한다. 본문에서 호출하는 주요 처리: mapper.insertSelectKey, board.getAttachList, board.getAttachList().size, board.getAttachList().forEach, attach.setBno, board.getBno, attachMapper.insert. 조건 분기 1개가 있으며 분기별 반환식과 예외는 메서드 상세 및 구현 소스를 참조한다.

- 입력: board (BoardVO): 게시글 데이터 또는 게시글 작성 제한 값
- 반환: 없음
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_BoardServiceImpl.html#org_zerock_service_BoardServiceImpl_register_BoardVO_)

## org.zerock.service.BoardServiceImpl.get(Long)

특정 번호의 게시글을 상세 조회한다.

본문에서 호출하는 주요 처리: mapper.read.

- 입력: bno (Long): 게시글 식별번호
- 반환: 조회된 대상 데이터. 단건 Mapper 조회에서 대상 행이 없으면 null일 수 있다.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_BoardServiceImpl.html#org_zerock_service_BoardServiceImpl_get_Long_)

## org.zerock.service.BoardServiceImpl.modify(BoardVO)

게시글 본문과 첨부파일 목록을 수정한다.

Spring 트랜잭션 경계에서 변경을 수행한다. 본문에서 호출하는 주요 처리: attachMapper.deleteAll, board.getBno, mapper.update, board.getAttachList, board.getAttachList().forEach, attach.setBno, attachMapper.insert. 조건 분기 1개가 있으며 분기별 반환식과 예외는 메서드 상세 및 구현 소스를 참조한다.

- 입력: board (BoardVO): 게시글 데이터 또는 게시글 작성 제한 값
- 반환: 데이터 변경 성공 여부. 구현의 영향받은 행 수 또는 성공 조건이 충족되면 true, 아니면 false.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_BoardServiceImpl.html#org_zerock_service_BoardServiceImpl_modify_BoardVO_)

## org.zerock.service.BoardServiceImpl.remove(Long)

게시글 삭제 시 외래키로 연결된 댓글과 첨부파일을 먼저 삭제한 뒤 게시글을 삭제한다.

Spring 트랜잭션 경계에서 변경을 수행한다. 본문에서 호출하는 주요 처리: replyMapper.deleteAll, attachMapper.deleteAll, mapper.delete.

- 입력: bno (Long): 게시글 식별번호
- 반환: 데이터 변경 성공 여부. 구현의 영향받은 행 수 또는 성공 조건이 충족되면 true, 아니면 false.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_BoardServiceImpl.html#org_zerock_service_BoardServiceImpl_remove_Long_)

## org.zerock.service.BoardServiceImpl.getList(Criteria)

페이징 및 검색 조건에 맞는 게시글 목록을 조회한다.

본문에서 호출하는 주요 처리: mapper.getListWithPaging.

- 입력: cri (Criteria): 페이징 및 검색 조건
- 반환: 조건에 해당하는 데이터 목록. 조회 결과가 없을 때의 빈 목록 처리는 구현 및 SQL을 참조한다.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_BoardServiceImpl.html#org_zerock_service_BoardServiceImpl_getList_Criteria_)

## org.zerock.service.BoardServiceImpl.getTotal(Criteria)

검색 조건에 맞는 전체 게시글 수를 조회한다.

본문에서 호출하는 주요 처리: mapper.getTotalCount.

- 입력: cri (Criteria): 페이징 및 검색 조건
- 반환: 조회 대상 전체 행 수 결과. 구체적인 반환식은 메서드 상세에 기록한다.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_BoardServiceImpl.html#org_zerock_service_BoardServiceImpl_getTotal_Criteria_)

## org.zerock.service.BoardServiceImpl.getAttachList(Long)

특정 게시글에 속한 첨부파일 목록을 조회한다.

본문에서 호출하는 주요 처리: attachMapper.findByBno.

- 입력: bno (Long): 게시글 식별번호
- 반환: 조건에 해당하는 데이터 목록. 조회 결과가 없을 때의 빈 목록 처리는 구현 및 SQL을 참조한다.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_BoardServiceImpl.html#org_zerock_service_BoardServiceImpl_getAttachList_Long_)

## org.zerock.service.BoardServiceImpl.removeAttach(Long)

특정 게시글의 첨부파일을 DB에서 모두 삭제한다.

본문에서 호출하는 주요 처리: attachMapper.deleteAll.

- 입력: bno (Long): 게시글 식별번호
- 반환: 없음
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_BoardServiceImpl.html#org_zerock_service_BoardServiceImpl_removeAttach_Long_)

## org.zerock.service.BoardServiceImpl.getListByWriter(String)

게시판과 게시판 학식 리뷰: getListByWriter에서 지정 조건에 맞는 목록을 조회한다.

본문에서 호출하는 주요 처리: mapper.getListByWriter.

- 입력: writer (String): 게시글 작성자 아이디
- 반환: 조건에 해당하는 데이터 목록. 조회 결과가 없을 때의 빈 목록 처리는 구현 및 SQL을 참조한다.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_BoardServiceImpl.html#org_zerock_service_BoardServiceImpl_getListByWriter_String_)

## org.zerock.service.BoardServiceImpl.getDailyReviewList(Criteria,String)

페이징 및 끼니 필터 조건에 맞는 학식 리뷰 목록을 조회한다.

본문에서 호출하는 주요 처리: mapper.getDailyReviewListWithPaging.

- 입력: cri (Criteria): 페이징 및 검색 조건; mealTime (String): 끼니 코드(BREAKFAST 조식, LUNCH 중식; 조회 필터는 호출자 규약 참조)
- 반환: 조건에 해당하는 데이터 목록. 조회 결과가 없을 때의 빈 목록 처리는 구현 및 SQL을 참조한다.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_BoardServiceImpl.html#org_zerock_service_BoardServiceImpl_getDailyReviewList_Criteria_String_)

## org.zerock.service.BoardServiceImpl.getDailyReviewTotal(Criteria,String)

끼니 필터 조건에 맞는 오늘의 학식 리뷰 개수를 조회한다.

본문에서 호출하는 주요 처리: mapper.getDailyReviewTotalCount.

- 입력: cri (Criteria): 페이징 및 검색 조건; mealTime (String): 끼니 코드(BREAKFAST 조식, LUNCH 중식; 조회 필터는 호출자 규약 참조)
- 반환: dailyReviewTotal 처리 데이터(int) 결과. 구체적인 반환식은 메서드 상세에 기록한다.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_BoardServiceImpl.html#org_zerock_service_BoardServiceImpl_getDailyReviewTotal_Criteria_String_)

## org.zerock.service.BoardServiceImpl.getDailyReviewSummary(String)

오늘 작성된 학식 리뷰의 평균 별점 및 별점별 개수를 조회한다.

본문에서 호출하는 주요 처리: mapper.getDailyReviewSummary.

- 입력: mealTime (String): 끼니 코드(BREAKFAST 조식, LUNCH 중식; 조회 필터는 호출자 규약 참조)
- 반환: dailyReviewSummary 처리 데이터(DailyReviewSummary) 결과. 구체적인 반환식은 메서드 상세에 기록한다.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_BoardServiceImpl.html#org_zerock_service_BoardServiceImpl_getDailyReviewSummary_String_)

## org.zerock.service.BoardServiceImpl.getDailyReview(Long)

특정 학식 리뷰를 단건 조회한다.

본문에서 호출하는 주요 처리: mapper.readDailyReview.

- 입력: dailyReviewId (Long): 당일 학식 리뷰 식별번호
- 반환: 조회된 대상 데이터. 단건 Mapper 조회에서 대상 행이 없으면 null일 수 있다.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_BoardServiceImpl.html#org_zerock_service_BoardServiceImpl_getDailyReview_Long_)

## org.zerock.service.BoardServiceImpl.modifyDailyReview(DailyReviewVO)

당일 작성한 본인의 학식 리뷰를 수정한다.

Spring 트랜잭션 경계에서 변경을 수행한다. 본문에서 호출하는 주요 처리: mapper.updateDailyReview.

- 입력: review (DailyReviewVO): 처리할 리뷰 데이터
- 반환: 데이터 변경 성공 여부. 구현의 영향받은 행 수 또는 성공 조건이 충족되면 true, 아니면 false.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_BoardServiceImpl.html#org_zerock_service_BoardServiceImpl_modifyDailyReview_DailyReviewVO_)

## org.zerock.service.BoardServiceImpl.removeDailyReview(Long)

학식 리뷰를 삭제한다. (이전 날짜 리뷰도 삭제 가능)

Spring 트랜잭션 경계에서 변경을 수행한다. 본문에서 호출하는 주요 처리: mapper.deleteDailyReview.

- 입력: dailyReviewId (Long): 당일 학식 리뷰 식별번호
- 반환: 데이터 변경 성공 여부. 구현의 영향받은 행 수 또는 성공 조건이 충족되면 true, 아니면 false.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_BoardServiceImpl.html#org_zerock_service_BoardServiceImpl_removeDailyReview_Long_)

## org.zerock.service.BookmarkService.add(Long)

메뉴 북마크: add에서 데이터를 추가한다.

구현 클래스에서 실행할 서비스 계약이며, 구현별 검증과 예외는 해당 구현을 참조한다.

- 입력: menuId (Long): 음식 메뉴 식별번호
- 반환: 메뉴 번호, 현재 사용자 북마크 여부, DB에서 계산한 북마크 개수.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_BookmarkService.html#org_zerock_service_BookmarkService_add_Long_)

## org.zerock.service.BookmarkService.remove(Long)

메뉴 북마크: 대상 데이터를 삭제한다.

구현 클래스에서 실행할 서비스 계약이며, 구현별 검증과 예외는 해당 구현을 참조한다.

- 입력: menuId (Long): 음식 메뉴 식별번호
- 반환: 메뉴 번호, 현재 사용자 북마크 여부, DB에서 계산한 북마크 개수.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_BookmarkService.html#org_zerock_service_BookmarkService_remove_Long_)

## org.zerock.service.BookmarkService.getStatus(Long)

메뉴 북마크: 메뉴의 현재 북마크 상태를 조회한다.

구현 클래스에서 실행할 서비스 계약이며, 구현별 검증과 예외는 해당 구현을 참조한다.

- 입력: menuId (Long): 음식 메뉴 식별번호
- 반환: 메뉴 번호, 현재 사용자 북마크 여부, DB에서 계산한 북마크 개수.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_BookmarkService.html#org_zerock_service_BookmarkService_getStatus_Long_)

## org.zerock.service.BookmarkService.getMyBookmarks()

메뉴 북마크: 현재 로그인 사용자의 북마크 목록을 조회한다.

구현 클래스에서 실행할 서비스 계약이며, 구현별 검증과 예외는 해당 구현을 참조한다.

- 입력: 없음
- 반환: 조건에 해당하는 데이터 목록. 조회 결과가 없을 때의 빈 목록 처리는 구현 및 SQL을 참조한다.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_BookmarkService.html#org_zerock_service_BookmarkService_getMyBookmarks__)

## org.zerock.service.BookmarkServiceImpl.BookmarkServiceImpl(MenuMapper,BookmarkMapper)

메뉴 북마크 객체의 초기 상태와 의존 객체를 설정한다.

선언된 값을 사용하며 구현 소스의 반환·대입 절차를 따른다.

- 입력: menus (MenuMapper): 메뉴 데이터 접근 또는 처리 의존 객체; bookmarks (BookmarkMapper): 북마크 데이터 접근 객체
- 반환: 없음
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_BookmarkServiceImpl.html#org_zerock_service_BookmarkServiceImpl_BookmarkServiceImpl_MenuMapper_BookmarkMapper_)

## org.zerock.service.BookmarkServiceImpl.currentUser()

메뉴 북마크: 로그인 사용자 아이디 또는 null을 반환한다.

본문에서 호출하는 주요 처리: SecurityContextHolder.getContext().getAuthentication, SecurityContextHolder.getContext, auth.isAuthenticated, auth.getName. 현재 스레드의 Spring Security 인증 컨텍스트를 사용한다.

- 입력: 없음
- 반환: 인증된 회원 아이디. 인증이 없거나 익명 사용자이면 null.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_BookmarkServiceImpl.html#org_zerock_service_BookmarkServiceImpl_currentUser__)

## org.zerock.service.BookmarkServiceImpl.authenticatedUser()

메뉴 북마크: 로그인 여부를 확인하고 사용자 아이디를 반환한다.

본문에서 호출하는 주요 처리: currentUser. 조건 분기 1개가 있으며 분기별 반환식과 예외는 메서드 상세 및 구현 소스를 참조한다.

- 입력: 없음
- 반환: 인증된 회원 아이디. 미인증 요청은 예외로 거부한다.
- 명시 예외: ResponseStatusException
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_BookmarkServiceImpl.html#org_zerock_service_BookmarkServiceImpl_authenticatedUser__)

## org.zerock.service.BookmarkServiceImpl.validateId(Long)

메뉴 북마크: validateId에서 선언된 입력에 대한 처리 절차를 수행한다.

조건 분기 1개가 있으며 분기별 반환식과 예외는 메서드 상세 및 구현 소스를 참조한다.

- 입력: menuId (Long): 음식 메뉴 식별번호
- 반환: 없음
- 명시 예외: ResponseStatusException
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_BookmarkServiceImpl.html#org_zerock_service_BookmarkServiceImpl_validateId_Long_)

## org.zerock.service.BookmarkServiceImpl.add(Long)

메뉴 북마크: add에서 데이터를 추가한다.

Spring 트랜잭션 경계에서 변경을 수행한다. 본문에서 호출하는 주요 처리: change.

- 입력: menuId (Long): 음식 메뉴 식별번호
- 반환: 메뉴 번호, 현재 사용자 북마크 여부, DB에서 계산한 북마크 개수.
- 명시 예외: ResponseStatusException, IllegalStateException
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_BookmarkServiceImpl.html#org_zerock_service_BookmarkServiceImpl_add_Long_)

## org.zerock.service.BookmarkServiceImpl.remove(Long)

메뉴 북마크: 대상 데이터를 삭제한다.

Spring 트랜잭션 경계에서 변경을 수행한다. 본문에서 호출하는 주요 처리: change.

- 입력: menuId (Long): 음식 메뉴 식별번호
- 반환: 메뉴 번호, 현재 사용자 북마크 여부, DB에서 계산한 북마크 개수.
- 명시 예외: ResponseStatusException, IllegalStateException
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_BookmarkServiceImpl.html#org_zerock_service_BookmarkServiceImpl_remove_Long_)

## org.zerock.service.BookmarkServiceImpl.change(Long,boolean)

메뉴 행을 잠그고 북마크를 멱등 변경한 후 실제 개수로 캐시를 갱신한다.

본문에서 호출하는 주요 처리: authenticatedUser, validateId, bookmarks.lockMenu, bookmarks.exists, row.setUserid, row.setMenuId, bookmarks.insert, bookmarks.delete 등. 조건 분기 6개가 있으며 분기별 반환식과 예외는 메서드 상세 및 구현 소스를 참조한다.

- 입력: menuId (Long): 음식 메뉴 식별번호; add (boolean): 북마크 추가 여부(false이면 삭제)
- 반환: 메뉴 번호, 현재 사용자 북마크 여부, DB에서 계산한 북마크 개수.
- 명시 예외: ResponseStatusException, IllegalStateException
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_BookmarkServiceImpl.html#org_zerock_service_BookmarkServiceImpl_change_Long_boolean_)

## org.zerock.service.BookmarkServiceImpl.status(Long,String)

메뉴 북마크: 현재 상태를 조회한다.

본문에서 호출하는 주요 처리: bookmarks.exists, bookmarks.countByMenu.

- 입력: menuId (Long): 음식 메뉴 식별번호; userid (String): 회원 식별 아이디
- 반환: 메뉴 번호, 현재 사용자 북마크 여부, DB에서 계산한 북마크 개수.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_BookmarkServiceImpl.html#org_zerock_service_BookmarkServiceImpl_status_Long_String_)

## org.zerock.service.BookmarkServiceImpl.getStatus(Long)

메뉴 북마크: 메뉴의 현재 북마크 상태를 조회한다.

읽기 전용 트랜잭션에서 실행한다. 본문에서 호출하는 주요 처리: validateId, menus.read, status, currentUser. 조건 분기 1개가 있으며 분기별 반환식과 예외는 메서드 상세 및 구현 소스를 참조한다.

- 입력: menuId (Long): 음식 메뉴 식별번호
- 반환: 메뉴 번호, 현재 사용자 북마크 여부, DB에서 계산한 북마크 개수.
- 명시 예외: ResponseStatusException
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_BookmarkServiceImpl.html#org_zerock_service_BookmarkServiceImpl_getStatus_Long_)

## org.zerock.service.BookmarkServiceImpl.getMyBookmarks()

메뉴 북마크: 현재 로그인 사용자의 북마크 목록을 조회한다.

읽기 전용 트랜잭션에서 실행한다. 본문에서 호출하는 주요 처리: bookmarks.getListByUser, authenticatedUser.

- 입력: 없음
- 반환: 조건에 해당하는 데이터 목록. 조회 결과가 없을 때의 빈 목록 처리는 구현 및 SQL을 참조한다.
- 명시 예외: ResponseStatusException
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_BookmarkServiceImpl.html#org_zerock_service_BookmarkServiceImpl_getMyBookmarks__)

## org.zerock.service.DailyDietService.getDietList(int,String)

DailyDiet: getDietList에서 대상 정보를 조회한다.

구현 클래스에서 실행할 서비스 계약이며, 구현별 검증과 예외는 해당 구현을 참조한다.

- 입력: dayOffset (int): DB 기준 오늘로부터의 날짜 차이(홈에서는 0과 1 사용); userid (String): 회원 식별 아이디
- 반환: 조건에 해당하는 데이터 목록. 조회 결과가 없을 때의 빈 목록 처리는 구현 및 SQL을 참조한다.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_DailyDietService.html#org_zerock_service_DailyDietService_getDietList_int_String_)

## org.zerock.service.DailyDietServiceImpl.getDietList(int,String)

DailyDiet: getDietList에서 대상 정보를 조회한다.

본문에서 호출하는 주요 처리: mapper.getDietList.

- 입력: dayOffset (int): DB 기준 오늘로부터의 날짜 차이(홈에서는 0과 1 사용); userid (String): 회원 식별 아이디
- 반환: 조건에 해당하는 데이터 목록. 조회 결과가 없을 때의 빈 목록 처리는 구현 및 SQL을 참조한다.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_DailyDietServiceImpl.html#org_zerock_service_DailyDietServiceImpl_getDietList_int_String_)

## org.zerock.service.DailyReviewService.getPage(int,String)

당일 끼니별 학식 리뷰: 리뷰 목록과 통계를 페이지 단위로 조회한다.

구현 클래스에서 실행할 서비스 계약이며, 구현별 검증과 예외는 해당 구현을 참조한다.

- 입력: requestedPage (int): 사용자가 요청한 페이지 번호(서비스에서 유효 범위로 보정); mealTime (String): 끼니 코드(BREAKFAST 조식, LUNCH 중식; 조회 필터는 호출자 규약 참조)
- 반환: 조회 대상, 별점 집계, 보정한 페이지 번호 및 해당 페이지 리뷰 목록.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_DailyReviewService.html#org_zerock_service_DailyReviewService_getPage_int_String_)

## org.zerock.service.DailyReviewService.register(Integer,String,String)

당일 끼니별 학식 리뷰: 데이터를 등록한다.

구현 클래스에서 실행할 서비스 계약이며, 구현별 검증과 예외는 해당 구현을 참조한다.

- 입력: score (Integer): 요청 별점(리뷰 서비스에서 1~5 검증); text (String): 입력 리뷰 본문; mealTime (String): 끼니 코드(BREAKFAST 조식, LUNCH 중식; 조회 필터는 호출자 규약 참조)
- 반환: 없음
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_DailyReviewService.html#org_zerock_service_DailyReviewService_register_Integer_String_String_)

## org.zerock.service.DailyReviewService.modify(Long,Integer,String)

당일 끼니별 학식 리뷰: 데이터를 수정한다.

구현 클래스에서 실행할 서비스 계약이며, 구현별 검증과 예외는 해당 구현을 참조한다.

- 입력: reviewId (Long): 당일 끼니별 학식 리뷰 식별번호; score (Integer): 요청 별점(리뷰 서비스에서 1~5 검증); text (String): 입력 리뷰 본문
- 반환: 없음
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_DailyReviewService.html#org_zerock_service_DailyReviewService_modify_Long_Integer_String_)

## org.zerock.service.DailyReviewService.remove(Long)

당일 끼니별 학식 리뷰: 대상 데이터를 삭제한다.

구현 클래스에서 실행할 서비스 계약이며, 구현별 검증과 예외는 해당 구현을 참조한다.

- 입력: reviewId (Long): 당일 끼니별 학식 리뷰 식별번호
- 반환: 없음
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_DailyReviewService.html#org_zerock_service_DailyReviewService_remove_Long_)

## org.zerock.service.DailyReviewServiceImpl.DailyReviewServiceImpl(DailyReviewMapper)

당일 끼니별 학식 리뷰 객체의 초기 상태와 의존 객체를 설정한다.

선언된 값을 사용하며 구현 소스의 반환·대입 절차를 따른다.

- 입력: reviews (DailyReviewMapper): 리뷰 목록 또는 리뷰 데이터 접근 객체
- 반환: 없음
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_DailyReviewServiceImpl.html#org_zerock_service_DailyReviewServiceImpl_DailyReviewServiceImpl_DailyReviewMapper_)

## org.zerock.service.DailyReviewServiceImpl.currentUser()

당일 끼니별 학식 리뷰: 로그인 사용자 아이디 또는 null을 반환한다.

본문에서 호출하는 주요 처리: SecurityContextHolder.getContext().getAuthentication, SecurityContextHolder.getContext, auth.isAuthenticated, auth.getName. 현재 스레드의 Spring Security 인증 컨텍스트를 사용한다.

- 입력: 없음
- 반환: 인증된 회원 아이디. 인증이 없거나 익명 사용자이면 null.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_DailyReviewServiceImpl.html#org_zerock_service_DailyReviewServiceImpl_currentUser__)

## org.zerock.service.DailyReviewServiceImpl.authenticatedUser()

당일 끼니별 학식 리뷰: 로그인 여부를 확인하고 사용자 아이디를 반환한다.

본문에서 호출하는 주요 처리: currentUser, failure. 조건 분기 1개가 있으며 분기별 반환식과 예외는 메서드 상세 및 구현 소스를 참조한다.

- 입력: 없음
- 반환: 인증된 회원 아이디. 미인증 요청은 예외로 거부한다.
- 명시 예외: ResponseStatusException
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_DailyReviewServiceImpl.html#org_zerock_service_DailyReviewServiceImpl_authenticatedUser__)

## org.zerock.service.DailyReviewServiceImpl.validate(Integer,String)

당일 끼니별 학식 리뷰: 별점과 리뷰 본문을 검증하고 앞뒤 공백을 제거한다.

본문에서 호출하는 주요 처리: failure, text.codePoints().allMatch, text.codePoints, Character.isWhitespace, Character.isSpaceChar, text.codePointCount, text.length, text.trim. 조건 분기 3개가 있으며 분기별 반환식과 예외는 메서드 상세 및 구현 소스를 참조한다.

- 입력: score (Integer): 요청 별점(리뷰 서비스에서 1~5 검증); text (String): 입력 리뷰 본문
- 반환: 앞뒤 공백을 제거한 리뷰 본문. 유효하지 않은 입력은 정상 반환하지 않고 예외를 발생시킨다.
- 명시 예외: ResponseStatusException
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_DailyReviewServiceImpl.html#org_zerock_service_DailyReviewServiceImpl_validate_Integer_String_)

## org.zerock.service.DailyReviewServiceImpl.lock(String)

당일 끼니별 학식 리뷰: 변경 경합을 막기 위해 부모 행을 잠근다.

본문에서 호출하는 주요 처리: reviews.lockUser, failure. 조건 분기 1개가 있으며 분기별 반환식과 예외는 메서드 상세 및 구현 소스를 참조한다.

- 입력: userid (String): 회원 식별 아이디
- 반환: 없음
- 명시 예외: ResponseStatusException
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_DailyReviewServiceImpl.html#org_zerock_service_DailyReviewServiceImpl_lock_String_)

## org.zerock.service.DailyReviewServiceImpl.owned(Long,String,boolean)

당일 끼니별 학식 리뷰: 대상 리뷰의 소유권과 관리자 허용 조건을 확인한다.

본문에서 호출하는 주요 처리: reviews.read, failure, userid.equals, review.getUserid, SecurityContextHolder.getContext().getAuthentication().getAuthorities().stream().anyMatch, SecurityContextHolder.getContext().getAuthentication().getAuthorities().stream, SecurityContextHolder.getContext().getAuthentication().getAuthorities, SecurityContextHolder.getContext().getAuthentication 등. 조건 분기 2개가 있으며 분기별 반환식과 예외는 메서드 상세 및 구현 소스를 참조한다. 현재 스레드의 Spring Security 인증 컨텍스트를 사용한다.

- 입력: reviewId (Long): 당일 끼니별 학식 리뷰 식별번호; userid (String): 회원 식별 아이디; allowAdmin (boolean): 관리자에게 다른 작성자의 데이터 접근을 허용할지 여부
- 반환: 존재와 소유권 검사를 통과한 리뷰. 대상이 없으면 404, 허용되지 않은 작성자이면 403 예외를 발생시킨다.
- 명시 예외: ResponseStatusException
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_DailyReviewServiceImpl.html#org_zerock_service_DailyReviewServiceImpl_owned_Long_String_boolean_)

## org.zerock.service.DailyReviewServiceImpl.getPage(int,String)

당일 끼니별 학식 리뷰: 리뷰 목록과 통계를 페이지 단위로 조회한다.

읽기 전용 트랜잭션에서 실행한다. 본문에서 호출하는 주요 처리: reviews.today, result.setServeDate, result.setSummary, reviews.getSummary, Math.max, result.getSummary().getReviewCount, result.getSummary, Math.min 등. 조건 분기 1개가 있으며 분기별 반환식과 예외는 메서드 상세 및 구현 소스를 참조한다.

- 입력: requestedPage (int): 사용자가 요청한 페이지 번호(서비스에서 유효 범위로 보정); mealTime (String): 끼니 코드(BREAKFAST 조식, LUNCH 중식; 조회 필터는 호출자 규약 참조)
- 반환: 조회 대상, 별점 집계, 보정한 페이지 번호 및 해당 페이지 리뷰 목록.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_DailyReviewServiceImpl.html#org_zerock_service_DailyReviewServiceImpl_getPage_int_String_)

## org.zerock.service.DailyReviewServiceImpl.register(Integer,String,String)

끼니·별점·본문을 검사하여 해당 날짜·회원·끼니의 리뷰를 등록한다.

Spring 트랜잭션 경계에서 변경을 수행한다. 본문에서 호출하는 주요 처리: authenticatedUser, "BREAKFAST".equals, "LUNCH".equals, failure, validate, lock, reviews.today, reviews.findOwn 등. 조건 분기 3개가 있으며 분기별 반환식과 예외는 메서드 상세 및 구현 소스를 참조한다.

- 입력: score (Integer): 요청 별점(리뷰 서비스에서 1~5 검증); text (String): 입력 리뷰 본문; mealTime (String): 끼니 코드(BREAKFAST 조식, LUNCH 중식; 조회 필터는 호출자 규약 참조)
- 반환: 없음
- 명시 예외: ResponseStatusException
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_DailyReviewServiceImpl.html#org_zerock_service_DailyReviewServiceImpl_register_Integer_String_String_)

## org.zerock.service.DailyReviewServiceImpl.modify(Long,Integer,String)

작성자와 당일 조건을 확인하여 학식 리뷰를 수정한다.

Spring 트랜잭션 경계에서 변경을 수행한다. 본문에서 호출하는 주요 처리: authenticatedUser, validate, lock, owned, review.isEditable, failure, review.setStarScore, review.setReviewText 등. 조건 분기 2개가 있으며 분기별 반환식과 예외는 메서드 상세 및 구현 소스를 참조한다.

- 입력: reviewId (Long): 당일 끼니별 학식 리뷰 식별번호; score (Integer): 요청 별점(리뷰 서비스에서 1~5 검증); text (String): 입력 리뷰 본문
- 반환: 없음
- 명시 예외: ResponseStatusException
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_DailyReviewServiceImpl.html#org_zerock_service_DailyReviewServiceImpl_modify_Long_Integer_String_)

## org.zerock.service.DailyReviewServiceImpl.remove(Long)

작성자 또는 관리자가 학식 리뷰를 삭제한다.

Spring 트랜잭션 경계에서 변경을 수행한다. 본문에서 호출하는 주요 처리: authenticatedUser, lock, owned, reviews.delete, review.getUserid, failure. 조건 분기 1개가 있으며 분기별 반환식과 예외는 메서드 상세 및 구현 소스를 참조한다.

- 입력: reviewId (Long): 당일 끼니별 학식 리뷰 식별번호
- 반환: 없음
- 명시 예외: ResponseStatusException
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_DailyReviewServiceImpl.html#org_zerock_service_DailyReviewServiceImpl_remove_Long_)

## org.zerock.service.DailyReviewServiceImpl.failure(HttpStatus,String)

당일 끼니별 학식 리뷰: HTTP 상태를 포함하는 예외 객체를 생성한다.

선언된 값을 사용하며 구현 소스의 반환·대입 절차를 따른다.

- 입력: status (HttpStatus): 응답 HTTP 상태; message (String): 오류 설명
- 반환: 전달받은 HTTP 상태와 메시지를 보관하는 ResponseStatusException 객체. 이 메서드 자체는 객체를 반환한다.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_DailyReviewServiceImpl.html#org_zerock_service_DailyReviewServiceImpl_failure_HttpStatus_String_)

## org.zerock.service.MemberService.isIdDuplicate(String)

회원가입·학생 메일 인증·회원 정보: 회원 아이디 중복 여부를 조회한다.

구현 클래스에서 실행할 서비스 계약이며, 구현별 검증과 예외는 해당 구현을 참조한다.

- 입력: userid (String): 회원 식별 아이디
- 반환: 해당 아이디의 DB 건수가 양수이면 true, 아니면 false.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_MemberService.html#org_zerock_service_MemberService_isIdDuplicate_String_)

## org.zerock.service.MemberService.register(MemberVO)

회원가입·학생 메일 인증·회원 정보: 데이터를 등록한다.

구현 클래스에서 실행할 서비스 계약이며, 구현별 검증과 예외는 해당 구현을 참조한다.

- 입력: member (MemberVO): member 처리 데이터(MemberVO)
- 반환: 없음
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_MemberService.html#org_zerock_service_MemberService_register_MemberVO_)

## org.zerock.service.MemberService.sendSchoolEmailCode(String)

회원가입·학생 메일 인증·회원 정보: 6자리 인증번호를 생성하여 학교 메일로 전송한다.

구현 클래스에서 실행할 서비스 계약이며, 구현별 검증과 예외는 해당 구현을 참조한다.

- 입력: schoolEmail (String): 학생 인증 메일 수신 주소
- 반환: 메일로 발송한 6자리 인증번호 문자열. 컨트롤러가 세션에 저장한다.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_MemberService.html#org_zerock_service_MemberService_sendSchoolEmailCode_String_)

## org.zerock.service.MemberService.verifySchoolEmailCode(String,String)

회원가입·학생 메일 인증·회원 정보: 입력 인증번호와 저장된 인증번호를 비교한다.

구현 클래스에서 실행할 서비스 계약이며, 구현별 검증과 예외는 해당 구현을 참조한다.

- 입력: inputCode (String): 사용자가 입력한 인증번호; savedCode (String): 세션에 보관한 인증번호
- 반환: 두 값이 null이 아니고 입력 앞뒤 공백을 제거한 값이 저장 코드와 같으면 true, 아니면 false.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_MemberService.html#org_zerock_service_MemberService_verifySchoolEmailCode_String_String_)

## org.zerock.service.MemberService.get(String)

회원가입·학생 메일 인증·회원 정보: 단건 정보를 조회한다.

구현 클래스에서 실행할 서비스 계약이며, 구현별 검증과 예외는 해당 구현을 참조한다.

- 입력: userid (String): 회원 식별 아이디
- 반환: 조회된 대상 데이터. 단건 Mapper 조회에서 대상 행이 없으면 null일 수 있다.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_MemberService.html#org_zerock_service_MemberService_get_String_)

## org.zerock.service.MemberService.modify(MemberVO)

회원가입·학생 메일 인증·회원 정보: 데이터를 수정한다.

구현 클래스에서 실행할 서비스 계약이며, 구현별 검증과 예외는 해당 구현을 참조한다.

- 입력: member (MemberVO): member 처리 데이터(MemberVO)
- 반환: 데이터 변경 성공 여부. 구현의 영향받은 행 수 또는 성공 조건이 충족되면 true, 아니면 false.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_MemberService.html#org_zerock_service_MemberService_modify_MemberVO_)

## org.zerock.service.MemberServiceImpl.isIdDuplicate(String)

회원가입·학생 메일 인증·회원 정보: 회원 아이디 중복 여부를 조회한다.

본문에서 호출하는 주요 처리: memberMapper.checkId.

- 입력: userid (String): 회원 식별 아이디
- 반환: 해당 아이디의 DB 건수가 양수이면 true, 아니면 false.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_MemberServiceImpl.html#org_zerock_service_MemberServiceImpl_isIdDuplicate_String_)

## org.zerock.service.MemberServiceImpl.register(MemberVO)

비밀번호를 인코딩하고 회원과 ROLE_USER 권한을 한 트랜잭션으로 등록한다.

Spring 트랜잭션 경계에서 변경을 수행한다. 본문에서 호출하는 주요 처리: member.getUserid, pwencoder.encode, member.getUserpw, member.setUserpw, memberMapper.insertMember, auth.setUserid, auth.setAuth, memberMapper.insertAuth.

- 입력: member (MemberVO): member 처리 데이터(MemberVO)
- 반환: 없음
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_MemberServiceImpl.html#org_zerock_service_MemberServiceImpl_register_MemberVO_)

## org.zerock.service.MemberServiceImpl.sendSchoolEmailCode(String)

회원가입·학생 메일 인증·회원 정보: 6자리 인증번호를 생성하여 학교 메일로 전송한다.

본문에서 호출하는 주요 처리: String.valueOf, ((JavaMailSenderImpl)mailSender).getUsername, fromUser.isEmpty, message.setFrom, message.setTo, message.setSubject, message.setText, mailSender.send. 조건 분기 3개가 있으며 분기별 반환식과 예외는 메서드 상세 및 구현 소스를 참조한다.

- 입력: schoolEmail (String): 학생 인증 메일 수신 주소
- 반환: 메일로 발송한 6자리 인증번호 문자열. 컨트롤러가 세션에 저장한다.
- 명시 예외: IllegalStateException
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_MemberServiceImpl.html#org_zerock_service_MemberServiceImpl_sendSchoolEmailCode_String_)

## org.zerock.service.MemberServiceImpl.verifySchoolEmailCode(String,String)

회원가입·학생 메일 인증·회원 정보: 입력 인증번호와 저장된 인증번호를 비교한다.

본문에서 호출하는 주요 처리: savedCode.equals, inputCode.trim. 조건 분기 1개가 있으며 분기별 반환식과 예외는 메서드 상세 및 구현 소스를 참조한다.

- 입력: inputCode (String): 사용자가 입력한 인증번호; savedCode (String): 세션에 보관한 인증번호
- 반환: 두 값이 null이 아니고 입력 앞뒤 공백을 제거한 값이 저장 코드와 같으면 true, 아니면 false.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_MemberServiceImpl.html#org_zerock_service_MemberServiceImpl_verifySchoolEmailCode_String_String_)

## org.zerock.service.MemberServiceImpl.get(String)

회원가입·학생 메일 인증·회원 정보: 단건 정보를 조회한다.

본문에서 호출하는 주요 처리: memberMapper.read.

- 입력: userid (String): 회원 식별 아이디
- 반환: 조회된 대상 데이터. 단건 Mapper 조회에서 대상 행이 없으면 null일 수 있다.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_MemberServiceImpl.html#org_zerock_service_MemberServiceImpl_get_String_)

## org.zerock.service.MemberServiceImpl.modify(MemberVO)

회원가입·학생 메일 인증·회원 정보: 데이터를 수정한다.

본문에서 호출하는 주요 처리: member.getUserpw, member.getUserpw().trim().isEmpty, member.getUserpw().trim, member.setUserpw, pwencoder.encode, memberMapper.updateMember. 조건 분기 1개가 있으며 분기별 반환식과 예외는 메서드 상세 및 구현 소스를 참조한다.

- 입력: member (MemberVO): member 처리 데이터(MemberVO)
- 반환: 데이터 변경 성공 여부. 구현의 영향받은 행 수 또는 성공 조건이 충족되면 true, 아니면 false.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_MemberServiceImpl.html#org_zerock_service_MemberServiceImpl_modify_MemberVO_)

## org.zerock.service.MenuReviewService.getPage(Long,int)

음식별 별점과 리뷰: 리뷰 목록과 통계를 페이지 단위로 조회한다.

구현 클래스에서 실행할 서비스 계약이며, 구현별 검증과 예외는 해당 구현을 참조한다.

- 입력: menuId (Long): 음식 메뉴 식별번호; page (int): 요청 또는 응답 페이지 번호
- 반환: 조회 대상, 별점 집계, 보정한 페이지 번호 및 해당 페이지 리뷰 목록.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_MenuReviewService.html#org_zerock_service_MenuReviewService_getPage_Long_int_)

## org.zerock.service.MenuReviewService.getSummary(Long)

음식별 별점과 리뷰: 리뷰 별점 통계를 조회한다.

구현 클래스에서 실행할 서비스 계약이며, 구현별 검증과 예외는 해당 구현을 참조한다.

- 입력: menuId (Long): 음식 메뉴 식별번호
- 반환: 평균 별점, 리뷰 개수와 별점별 개수를 포함하는 집계 결과.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_MenuReviewService.html#org_zerock_service_MenuReviewService_getSummary_Long_)

## org.zerock.service.MenuReviewService.getListByUserid(String)

음식별 별점과 리뷰: getListByUserid에서 지정 조건에 맞는 목록을 조회한다.

구현 클래스에서 실행할 서비스 계약이며, 구현별 검증과 예외는 해당 구현을 참조한다.

- 입력: userid (String): 회원 식별 아이디
- 반환: 조건에 해당하는 데이터 목록. 조회 결과가 없을 때의 빈 목록 처리는 구현 및 SQL을 참조한다.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_MenuReviewService.html#org_zerock_service_MenuReviewService_getListByUserid_String_)

## org.zerock.service.MenuReviewService.register(Long,Integer,String)

음식별 별점과 리뷰: 데이터를 등록한다.

구현 클래스에서 실행할 서비스 계약이며, 구현별 검증과 예외는 해당 구현을 참조한다.

- 입력: menuId (Long): 음식 메뉴 식별번호; score (Integer): 요청 별점(리뷰 서비스에서 1~5 검증); text (String): 입력 리뷰 본문
- 반환: 없음
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_MenuReviewService.html#org_zerock_service_MenuReviewService_register_Long_Integer_String_)

## org.zerock.service.MenuReviewService.modify(Long,Long,Integer,String)

음식별 별점과 리뷰: 데이터를 수정한다.

구현 클래스에서 실행할 서비스 계약이며, 구현별 검증과 예외는 해당 구현을 참조한다.

- 입력: menuId (Long): 음식 메뉴 식별번호; reviewId (Long): 음식별 리뷰 식별번호; score (Integer): 요청 별점(리뷰 서비스에서 1~5 검증); text (String): 입력 리뷰 본문
- 반환: 없음
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_MenuReviewService.html#org_zerock_service_MenuReviewService_modify_Long_Long_Integer_String_)

## org.zerock.service.MenuReviewService.remove(Long,Long)

음식별 별점과 리뷰: 대상 데이터를 삭제한다.

구현 클래스에서 실행할 서비스 계약이며, 구현별 검증과 예외는 해당 구현을 참조한다.

- 입력: menuId (Long): 음식 메뉴 식별번호; reviewId (Long): 음식별 리뷰 식별번호
- 반환: 없음
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_MenuReviewService.html#org_zerock_service_MenuReviewService_remove_Long_Long_)

## org.zerock.service.MenuReviewServiceImpl.MenuReviewServiceImpl(MenuMapper,MenuReviewMapper)

음식별 별점과 리뷰 객체의 초기 상태와 의존 객체를 설정한다.

선언된 값을 사용하며 구현 소스의 반환·대입 절차를 따른다.

- 입력: menus (MenuMapper): 메뉴 데이터 접근 또는 처리 의존 객체; reviews (MenuReviewMapper): 리뷰 목록 또는 리뷰 데이터 접근 객체
- 반환: 없음
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_MenuReviewServiceImpl.html#org_zerock_service_MenuReviewServiceImpl_MenuReviewServiceImpl_MenuMapper_MenuReviewMapper_)

## org.zerock.service.MenuReviewServiceImpl.requireMenu(Long)

음식별 별점과 리뷰: 메뉴의 존재를 확인한다.

본문에서 호출하는 주요 처리: failure, menus.read. 조건 분기 2개가 있으며 분기별 반환식과 예외는 메서드 상세 및 구현 소스를 참조한다.

- 입력: menuId (Long): 음식 메뉴 식별번호
- 반환: 존재가 확인된 메뉴 객체. 메뉴가 없거나 식별번호가 유효하지 않으면 404 예외를 발생시킨다.
- 명시 예외: ResponseStatusException
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_MenuReviewServiceImpl.html#org_zerock_service_MenuReviewServiceImpl_requireMenu_Long_)

## org.zerock.service.MenuReviewServiceImpl.lock(Long)

음식별 별점과 리뷰: 변경 경합을 막기 위해 부모 행을 잠근다.

본문에서 호출하는 주요 처리: reviews.lockMenu, failure. 조건 분기 1개가 있으며 분기별 반환식과 예외는 메서드 상세 및 구현 소스를 참조한다.

- 입력: menuId (Long): 음식 메뉴 식별번호
- 반환: 없음
- 명시 예외: ResponseStatusException
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_MenuReviewServiceImpl.html#org_zerock_service_MenuReviewServiceImpl_lock_Long_)

## org.zerock.service.MenuReviewServiceImpl.authenticatedUser()

음식별 별점과 리뷰: 로그인 여부를 확인하고 사용자 아이디를 반환한다.

본문에서 호출하는 주요 처리: SecurityContextHolder.getContext().getAuthentication, SecurityContextHolder.getContext, auth.isAuthenticated, failure, auth.getName. 조건 분기 1개가 있으며 분기별 반환식과 예외는 메서드 상세 및 구현 소스를 참조한다. 현재 스레드의 Spring Security 인증 컨텍스트를 사용한다.

- 입력: 없음
- 반환: 인증된 회원 아이디. 미인증 요청은 예외로 거부한다.
- 명시 예외: ResponseStatusException
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_MenuReviewServiceImpl.html#org_zerock_service_MenuReviewServiceImpl_authenticatedUser__)

## org.zerock.service.MenuReviewServiceImpl.validate(Integer,String)

음식별 별점과 리뷰: 별점과 리뷰 본문을 검증하고 앞뒤 공백을 제거한다.

본문에서 호출하는 주요 처리: failure, text.codePoints().allMatch, text.codePoints, Character.isWhitespace, Character.isSpaceChar, text.codePointCount, text.length, text.trim. 조건 분기 3개가 있으며 분기별 반환식과 예외는 메서드 상세 및 구현 소스를 참조한다.

- 입력: score (Integer): 요청 별점(리뷰 서비스에서 1~5 검증); text (String): 입력 리뷰 본문
- 반환: 앞뒤 공백을 제거한 리뷰 본문. 유효하지 않은 입력은 정상 반환하지 않고 예외를 발생시킨다.
- 명시 예외: ResponseStatusException
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_MenuReviewServiceImpl.html#org_zerock_service_MenuReviewServiceImpl_validate_Integer_String_)

## org.zerock.service.MenuReviewServiceImpl.owned(Long,Long,String,boolean)

음식별 별점과 리뷰: 대상 리뷰의 소유권과 관리자 허용 조건을 확인한다.

본문에서 호출하는 주요 처리: reviews.read, menuId.equals, review.getMenuId, failure, userid.equals, review.getUserid, SecurityContextHolder.getContext().getAuthentication().getAuthorities().stream().anyMatch, SecurityContextHolder.getContext().getAuthentication().getAuthorities().stream 등. 조건 분기 2개가 있으며 분기별 반환식과 예외는 메서드 상세 및 구현 소스를 참조한다. 현재 스레드의 Spring Security 인증 컨텍스트를 사용한다.

- 입력: menuId (Long): 음식 메뉴 식별번호; reviewId (Long): 음식별 리뷰 식별번호; userid (String): 회원 식별 아이디; allowAdmin (boolean): 관리자에게 다른 작성자의 데이터 접근을 허용할지 여부
- 반환: 존재와 소유권 검사를 통과한 리뷰. 대상이 없으면 404, 허용되지 않은 작성자이면 403 예외를 발생시킨다.
- 명시 예외: ResponseStatusException
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_MenuReviewServiceImpl.html#org_zerock_service_MenuReviewServiceImpl_owned_Long_Long_String_boolean_)

## org.zerock.service.MenuReviewServiceImpl.getPage(Long,int)

음식별 별점과 리뷰: 리뷰 목록과 통계를 페이지 단위로 조회한다.

읽기 전용 트랜잭션에서 실행한다. 본문에서 호출하는 주요 처리: result.setMenu, requireMenu, reviews.getSummary, result.setSummary, Math.max, summary.getReviewCount, Math.min, result.setPage 등.

- 입력: menuId (Long): 음식 메뉴 식별번호; requestedPage (int): 사용자가 요청한 페이지 번호(서비스에서 유효 범위로 보정)
- 반환: 조회 대상, 별점 집계, 보정한 페이지 번호 및 해당 페이지 리뷰 목록.
- 명시 예외: ResponseStatusException
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_MenuReviewServiceImpl.html#org_zerock_service_MenuReviewServiceImpl_getPage_Long_int_)

## org.zerock.service.MenuReviewServiceImpl.getSummary(Long)

음식별 별점과 리뷰: 리뷰 별점 통계를 조회한다.

읽기 전용 트랜잭션에서 실행한다. 본문에서 호출하는 주요 처리: requireMenu, reviews.getSummary.

- 입력: menuId (Long): 음식 메뉴 식별번호
- 반환: 평균 별점, 리뷰 개수와 별점별 개수를 포함하는 집계 결과.
- 명시 예외: ResponseStatusException
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_MenuReviewServiceImpl.html#org_zerock_service_MenuReviewServiceImpl_getSummary_Long_)

## org.zerock.service.MenuReviewServiceImpl.getListByUserid(String)

음식별 별점과 리뷰: getListByUserid에서 지정 조건에 맞는 목록을 조회한다.

읽기 전용 트랜잭션에서 실행한다. 본문에서 호출하는 주요 처리: reviews.getListByUserid.

- 입력: userid (String): 회원 식별 아이디
- 반환: 조건에 해당하는 데이터 목록. 조회 결과가 없을 때의 빈 목록 처리는 구현 및 SQL을 참조한다.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_MenuReviewServiceImpl.html#org_zerock_service_MenuReviewServiceImpl_getListByUserid_String_)

## org.zerock.service.MenuReviewServiceImpl.register(Long,Integer,String)

로그인 사용자 기준 하루 한 건을 확인하고 리뷰와 메뉴 평균을 트랜잭션으로 저장한다.

Spring 트랜잭션 경계에서 변경을 수행한다. 본문에서 호출하는 주요 처리: authenticatedUser, validate, lock, reviews.countToday, failure, review.setMenuId, review.setUserid, review.setStarScore 등. 조건 분기 2개가 있으며 분기별 반환식과 예외는 메서드 상세 및 구현 소스를 참조한다.

- 입력: menuId (Long): 음식 메뉴 식별번호; score (Integer): 요청 별점(리뷰 서비스에서 1~5 검증); text (String): 입력 리뷰 본문
- 반환: 없음
- 명시 예외: ResponseStatusException, IllegalStateException
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_MenuReviewServiceImpl.html#org_zerock_service_MenuReviewServiceImpl_register_Long_Integer_String_)

## org.zerock.service.MenuReviewServiceImpl.modify(Long,Long,Integer,String)

작성자와 당일 수정 가능 여부를 확인하고 리뷰 및 메뉴 평균을 갱신한다.

Spring 트랜잭션 경계에서 변경을 수행한다. 본문에서 호출하는 주요 처리: authenticatedUser, validate, lock, owned, review.isEditable, failure, review.setStarScore, review.setReviewText 등. 조건 분기 2개가 있으며 분기별 반환식과 예외는 메서드 상세 및 구현 소스를 참조한다.

- 입력: menuId (Long): 음식 메뉴 식별번호; reviewId (Long): 음식별 리뷰 식별번호; score (Integer): 요청 별점(리뷰 서비스에서 1~5 검증); text (String): 입력 리뷰 본문
- 반환: 없음
- 명시 예외: ResponseStatusException, IllegalStateException
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_MenuReviewServiceImpl.html#org_zerock_service_MenuReviewServiceImpl_modify_Long_Long_Integer_String_)

## org.zerock.service.MenuReviewServiceImpl.remove(Long,Long)

작성자 또는 관리자 권한으로 리뷰를 논리 삭제하고 메뉴 평균을 갱신한다.

Spring 트랜잭션 경계에서 변경을 수행한다. 본문에서 호출하는 주요 처리: authenticatedUser, lock, owned, reviews.delete, review.getUserid, failure, refresh. 조건 분기 1개가 있으며 분기별 반환식과 예외는 메서드 상세 및 구현 소스를 참조한다.

- 입력: menuId (Long): 음식 메뉴 식별번호; reviewId (Long): 음식별 리뷰 식별번호
- 반환: 없음
- 명시 예외: ResponseStatusException, IllegalStateException
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_MenuReviewServiceImpl.html#org_zerock_service_MenuReviewServiceImpl_remove_Long_Long_)

## org.zerock.service.MenuReviewServiceImpl.refresh(Long)

삭제되지 않은 리뷰를 기준으로 메뉴 평균 별점을 다시 저장한다.

본문에서 호출하는 주요 처리: reviews.refreshAverage. 조건 분기 1개가 있으며 분기별 반환식과 예외는 메서드 상세 및 구현 소스를 참조한다.

- 입력: menuId (Long): 음식 메뉴 식별번호
- 반환: 없음
- 명시 예외: IllegalStateException
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_MenuReviewServiceImpl.html#org_zerock_service_MenuReviewServiceImpl_refresh_Long_)

## org.zerock.service.MenuReviewServiceImpl.failure(HttpStatus,String)

음식별 별점과 리뷰: HTTP 상태를 포함하는 예외 객체를 생성한다.

선언된 값을 사용하며 구현 소스의 반환·대입 절차를 따른다.

- 입력: status (HttpStatus): 응답 HTTP 상태; message (String): 오류 설명
- 반환: 전달받은 HTTP 상태와 메시지를 보관하는 ResponseStatusException 객체. 이 메서드 자체는 객체를 반환한다.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_MenuReviewServiceImpl.html#org_zerock_service_MenuReviewServiceImpl_failure_HttpStatus_String_)

## org.zerock.service.MenuService.getList()

음식 메뉴 조회: 목록을 조회한다.

구현 클래스에서 실행할 서비스 계약이며, 구현별 검증과 예외는 해당 구현을 참조한다.

- 입력: 없음
- 반환: 조건에 해당하는 데이터 목록. 조회 결과가 없을 때의 빈 목록 처리는 구현 및 SQL을 참조한다.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_MenuService.html#org_zerock_service_MenuService_getList__)

## org.zerock.service.MenuService.getListByCategory(String)

음식 메뉴 조회: getListByCategory에서 지정 조건에 맞는 목록을 조회한다.

구현 클래스에서 실행할 서비스 계약이며, 구현별 검증과 예외는 해당 구현을 참조한다.

- 입력: category (String): 메뉴 카테고리 코드(MAIN, SIDE, DESSERT, DRINK, ETC)
- 반환: 조건에 해당하는 데이터 목록. 조회 결과가 없을 때의 빈 목록 처리는 구현 및 SQL을 참조한다.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_MenuService.html#org_zerock_service_MenuService_getListByCategory_String_)

## org.zerock.service.MenuService.get(Long)

음식 메뉴 조회: 단건 정보를 조회한다.

구현 클래스에서 실행할 서비스 계약이며, 구현별 검증과 예외는 해당 구현을 참조한다.

- 입력: menuId (Long): 음식 메뉴 식별번호
- 반환: 조회된 대상 데이터. 단건 Mapper 조회에서 대상 행이 없으면 null일 수 있다.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_MenuService.html#org_zerock_service_MenuService_get_Long_)

## org.zerock.service.MenuService.getCountByCategory(String)

음식 메뉴 조회: getCountByCategory에서 조건에 맞는 건수 또는 존재 여부를 조회한다.

구현 클래스에서 실행할 서비스 계약이며, 구현별 검증과 예외는 해당 구현을 참조한다.

- 입력: category (String): 메뉴 카테고리 코드(MAIN, SIDE, DESSERT, DRINK, ETC)
- 반환: countByCategory 처리 데이터(int) 결과. 구체적인 반환식은 메서드 상세에 기록한다.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_MenuService.html#org_zerock_service_MenuService_getCountByCategory_String_)

## org.zerock.service.MenuService.getBookmarkedListByUserid(String)

음식 메뉴 조회: getBookmarkedListByUserid에서 대상 정보를 조회한다.

구현 클래스에서 실행할 서비스 계약이며, 구현별 검증과 예외는 해당 구현을 참조한다.

- 입력: userid (String): 회원 식별 아이디
- 반환: 조건에 해당하는 데이터 목록. 조회 결과가 없을 때의 빈 목록 처리는 구현 및 SQL을 참조한다.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_MenuService.html#org_zerock_service_MenuService_getBookmarkedListByUserid_String_)

## org.zerock.service.MenuServiceImpl.getList()

음식 메뉴 조회: 목록을 조회한다.

본문에서 호출하는 주요 처리: mapper.getList.

- 입력: 없음
- 반환: 조건에 해당하는 데이터 목록. 조회 결과가 없을 때의 빈 목록 처리는 구현 및 SQL을 참조한다.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_MenuServiceImpl.html#org_zerock_service_MenuServiceImpl_getList__)

## org.zerock.service.MenuServiceImpl.getListByCategory(String)

음식 메뉴 조회: getListByCategory에서 지정 조건에 맞는 목록을 조회한다.

본문에서 호출하는 주요 처리: MenuCategory.fromCode, SecurityContextHolder.getContext().getAuthentication, SecurityContextHolder.getContext, auth.isAuthenticated, auth.getName, mapper.getListByCategory. 현재 스레드의 Spring Security 인증 컨텍스트를 사용한다.

- 입력: category (String): 메뉴 카테고리 코드(MAIN, SIDE, DESSERT, DRINK, ETC)
- 반환: 조건에 해당하는 데이터 목록. 조회 결과가 없을 때의 빈 목록 처리는 구현 및 SQL을 참조한다.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_MenuServiceImpl.html#org_zerock_service_MenuServiceImpl_getListByCategory_String_)

## org.zerock.service.MenuServiceImpl.get(Long)

음식 메뉴 조회: 단건 정보를 조회한다.

본문에서 호출하는 주요 처리: mapper.read. 조건 분기 1개가 있으며 분기별 반환식과 예외는 메서드 상세 및 구현 소스를 참조한다.

- 입력: menuId (Long): 음식 메뉴 식별번호
- 반환: 조회된 대상 데이터. 단건 Mapper 조회에서 대상 행이 없으면 null일 수 있다.
- 명시 예외: IllegalArgumentException
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_MenuServiceImpl.html#org_zerock_service_MenuServiceImpl_get_Long_)

## org.zerock.service.MenuServiceImpl.getCountByCategory(String)

음식 메뉴 조회: getCountByCategory에서 조건에 맞는 건수 또는 존재 여부를 조회한다.

본문에서 호출하는 주요 처리: MenuCategory.fromCode, mapper.getCountByCategory.

- 입력: category (String): 메뉴 카테고리 코드(MAIN, SIDE, DESSERT, DRINK, ETC)
- 반환: countByCategory 처리 데이터(int) 결과. 구체적인 반환식은 메서드 상세에 기록한다.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_MenuServiceImpl.html#org_zerock_service_MenuServiceImpl_getCountByCategory_String_)

## org.zerock.service.MenuServiceImpl.getBookmarkedListByUserid(String)

음식 메뉴 조회: getBookmarkedListByUserid에서 대상 정보를 조회한다.

본문에서 호출하는 주요 처리: userid.trim().isEmpty, userid.trim, Collections.emptyList, mapper.getBookmarkedListByUserid. 조건 분기 1개가 있으며 분기별 반환식과 예외는 메서드 상세 및 구현 소스를 참조한다.

- 입력: userid (String): 회원 식별 아이디
- 반환: 조건에 해당하는 데이터 목록. 조회 결과가 없을 때의 빈 목록 처리는 구현 및 SQL을 참조한다.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_MenuServiceImpl.html#org_zerock_service_MenuServiceImpl_getBookmarkedListByUserid_String_)

## org.zerock.service.ReplyService.register(ReplyVO)

댓글 등록 및 게시글 댓글 수 증가

구현 클래스에서 실행할 서비스 계약이며, 구현별 검증과 예외는 해당 구현을 참조한다.

- 입력: vo (ReplyVO): vo 처리 데이터(ReplyVO)
- 반환: register 처리 데이터(int) 결과. 구체적인 반환식은 메서드 상세에 기록한다.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_ReplyService.html#org_zerock_service_ReplyService_register_ReplyVO_)

## org.zerock.service.ReplyService.get(Long)

댓글 상세 조회

구현 클래스에서 실행할 서비스 계약이며, 구현별 검증과 예외는 해당 구현을 참조한다.

- 입력: rno (Long): 댓글 식별번호
- 반환: 조회된 대상 데이터. 단건 Mapper 조회에서 대상 행이 없으면 null일 수 있다.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_ReplyService.html#org_zerock_service_ReplyService_get_Long_)

## org.zerock.service.ReplyService.modify(ReplyVO)

댓글 수정

구현 클래스에서 실행할 서비스 계약이며, 구현별 검증과 예외는 해당 구현을 참조한다.

- 입력: vo (ReplyVO): vo 처리 데이터(ReplyVO)
- 반환: modify 처리 데이터(int) 결과. 구체적인 반환식은 메서드 상세에 기록한다.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_ReplyService.html#org_zerock_service_ReplyService_modify_ReplyVO_)

## org.zerock.service.ReplyService.remove(Long)

댓글 삭제 및 게시글 댓글 수 차감

구현 클래스에서 실행할 서비스 계약이며, 구현별 검증과 예외는 해당 구현을 참조한다.

- 입력: rno (Long): 댓글 식별번호
- 반환: remove 처리 데이터(int) 결과. 구체적인 반환식은 메서드 상세에 기록한다.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_ReplyService.html#org_zerock_service_ReplyService_remove_Long_)

## org.zerock.service.ReplyService.getList(Criteria,Long)

특정 게시글의 댓글 목록 조회

구현 클래스에서 실행할 서비스 계약이며, 구현별 검증과 예외는 해당 구현을 참조한다.

- 입력: cri (Criteria): 페이징 및 검색 조건; bno (Long): 게시글 식별번호
- 반환: 조건에 해당하는 데이터 목록. 조회 결과가 없을 때의 빈 목록 처리는 구현 및 SQL을 참조한다.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_ReplyService.html#org_zerock_service_ReplyService_getList_Criteria_Long_)

## org.zerock.service.ReplyService.getListPage(Criteria,Long)

특정 게시글의 댓글 수와 페이징된 댓글 목록 조회

구현 클래스에서 실행할 서비스 계약이며, 구현별 검증과 예외는 해당 구현을 참조한다.

- 입력: cri (Criteria): 페이징 및 검색 조건; bno (Long): 게시글 식별번호
- 반환: listPage 처리 데이터(ReplyPageDTO) 결과. 구체적인 반환식은 메서드 상세에 기록한다.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_ReplyService.html#org_zerock_service_ReplyService_getListPage_Criteria_Long_)

## org.zerock.service.ReplyService.getListByReplyer(String)

특정 작성자가 작성한 댓글 목록 조회 (마이페이지용)

구현 클래스에서 실행할 서비스 계약이며, 구현별 검증과 예외는 해당 구현을 참조한다.

- 입력: replyer (String): 댓글 작성자 아이디
- 반환: 조건에 해당하는 데이터 목록. 조회 결과가 없을 때의 빈 목록 처리는 구현 및 SQL을 참조한다.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_ReplyService.html#org_zerock_service_ReplyService_getListByReplyer_String_)

## org.zerock.service.ReplyServiceImpl.register(ReplyVO)

댓글을 등록하고 해당 게시글의 댓글 수를 1 증가시킨다.

Spring 트랜잭션 경계에서 변경을 수행한다. 본문에서 호출하는 주요 처리: boardMapper.updateReplyCnt, vo.getBno, mapper.insert.

- 입력: vo (ReplyVO): vo 처리 데이터(ReplyVO)
- 반환: register 처리 데이터(int) 결과. 구체적인 반환식은 메서드 상세에 기록한다.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_ReplyServiceImpl.html#org_zerock_service_ReplyServiceImpl_register_ReplyVO_)

## org.zerock.service.ReplyServiceImpl.get(Long)

특정 댓글을 상세 조회한다.

본문에서 호출하는 주요 처리: mapper.read.

- 입력: rno (Long): 댓글 식별번호
- 반환: 조회된 대상 데이터. 단건 Mapper 조회에서 대상 행이 없으면 null일 수 있다.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_ReplyServiceImpl.html#org_zerock_service_ReplyServiceImpl_get_Long_)

## org.zerock.service.ReplyServiceImpl.modify(ReplyVO)

댓글 내용을 수정한다.

본문에서 호출하는 주요 처리: mapper.update.

- 입력: vo (ReplyVO): vo 처리 데이터(ReplyVO)
- 반환: modify 처리 데이터(int) 결과. 구체적인 반환식은 메서드 상세에 기록한다.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_ReplyServiceImpl.html#org_zerock_service_ReplyServiceImpl_modify_ReplyVO_)

## org.zerock.service.ReplyServiceImpl.remove(Long)

댓글을 삭제하고 해당 게시글의 댓글 수를 1 감소시킨다.

Spring 트랜잭션 경계에서 변경을 수행한다. 본문에서 호출하는 주요 처리: mapper.read, boardMapper.updateReplyCnt, vo.getBno, mapper.delete.

- 입력: rno (Long): 댓글 식별번호
- 반환: remove 처리 데이터(int) 결과. 구체적인 반환식은 메서드 상세에 기록한다.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_ReplyServiceImpl.html#org_zerock_service_ReplyServiceImpl_remove_Long_)

## org.zerock.service.ReplyServiceImpl.getList(Criteria,Long)

특정 게시글의 페이징된 댓글 목록을 조회한다.

본문에서 호출하는 주요 처리: mapper.getListWithPaging.

- 입력: cri (Criteria): 페이징 및 검색 조건; bno (Long): 게시글 식별번호
- 반환: 조건에 해당하는 데이터 목록. 조회 결과가 없을 때의 빈 목록 처리는 구현 및 SQL을 참조한다.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_ReplyServiceImpl.html#org_zerock_service_ReplyServiceImpl_getList_Criteria_Long_)

## org.zerock.service.ReplyServiceImpl.getListPage(Criteria,Long)

특정 게시글의 전체 댓글 수와 페이징된 댓글 목록을 함께 조회한다.

본문에서 호출하는 주요 처리: mapper.getCountByBno, mapper.getListWithPaging.

- 입력: cri (Criteria): 페이징 및 검색 조건; bno (Long): 게시글 식별번호
- 반환: listPage 처리 데이터(ReplyPageDTO) 결과. 구체적인 반환식은 메서드 상세에 기록한다.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_ReplyServiceImpl.html#org_zerock_service_ReplyServiceImpl_getListPage_Criteria_Long_)

## org.zerock.service.ReplyServiceImpl.getListByReplyer(String)

게시판 댓글: getListByReplyer에서 지정 조건에 맞는 목록을 조회한다.

본문에서 호출하는 주요 처리: mapper.getListByReplyer.

- 입력: replyer (String): 댓글 작성자 아이디
- 반환: 조건에 해당하는 데이터 목록. 조회 결과가 없을 때의 빈 목록 처리는 구현 및 SQL을 참조한다.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_ReplyServiceImpl.html#org_zerock_service_ReplyServiceImpl_getListByReplyer_String_)

## org.zerock.service.SchoolMenuImport.SchoolMenuImport(DataSource)

수집 식단의 데이터베이스 저장 객체의 초기 상태와 의존 객체를 설정한다.

선언된 값을 사용하며 구현 소스의 반환·대입 절차를 따른다.

- 입력: dataSource (DataSource): DB 연결을 제공하는 데이터 소스
- 반환: 없음
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_SchoolMenuImport.html#org_zerock_service_SchoolMenuImport_SchoolMenuImport_DataSource_)

## org.zerock.service.SchoolMenuImport.save(Map<LocalDate, List<DailyDietVO>>)

수집 식단의 데이터베이스 저장: 기존 끼니를 보존하면서 수집 식단과 메뉴를 저장한다.

Spring 트랜잭션 경계에서 변경을 수행한다. 본문에서 호출하는 주요 처리: jdbc.execute, week.entrySet, Date.valueOf, day.getKey, jdbc.queryForList, day.getValue, existing.contains, row.getMealTime 등. 조건 분기 3개가 있으며 분기별 반환식과 예외는 메서드 상세 및 구현 소스를 참조한다. JdbcTemplate을 통해 SQL을 직접 실행한다. MyBatis Mapper를 거치지 않는다.

- 입력: week (Map<LocalDate, List<DailyDietVO>>): 날짜별 수집 식단 목록
- 반환: 없음
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_SchoolMenuImport.html#org_zerock_service_SchoolMenuImport_save_Map_LocalDate__List_DailyDietVO___)

## org.zerock.service.SchoolMenuWeek.refresh(LocalDate)

수집 성공 시 15분, 실패 시 1분 뒤 재시도하도록 식단 갱신을 제어한다.

본문에서 호출하는 주요 처리: System.currentTimeMillis, today.equals, importer.save, fetchWeek. 조건 분기 1개가 있으며 분기별 반환식과 예외는 메서드 상세 및 구현 소스를 참조한다.

- 입력: today (LocalDate): 주간 식단 계산 기준 날짜
- 반환: 없음
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_SchoolMenuWeek.html#org_zerock_service_SchoolMenuWeek_refresh_LocalDate_)

## org.zerock.service.SchoolMenuWeek.targetMonday(LocalDate)

학교 홈페이지 주간 식단 수집: 기준일에 이틀을 더한 날짜가 속하는 주의 월요일을 구한다.

본문에서 호출하는 주요 처리: today.plusDays(2).with, today.plusDays.

- 입력: today (LocalDate): 주간 식단 계산 기준 날짜
- 반환: 기준일에 이틀을 더한 날짜가 속한 주의 월요일.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_SchoolMenuWeek.html#org_zerock_service_SchoolMenuWeek_targetMonday_LocalDate_)

## org.zerock.service.SchoolMenuWeek.fetchWeek(LocalDate)

학교 홈페이지 주간 식단 수집: 학교 홈페이지에서 대상 주 식단 HTML을 수집한다.

본문에서 호출하는 주요 처리: targetMonday, Jsoup.connect(URL).timeout(5000).get, Jsoup.connect(URL).timeout, Jsoup.connect, parse, week.containsKey, target.isAfter, page.selectFirst 등. 조건 분기 3개가 있으며 분기별 반환식과 예외는 메서드 상세 및 구현 소스를 참조한다.

- 입력: today (LocalDate): 주간 식단 계산 기준 날짜
- 반환: 날짜를 키로 하고 해당 날짜의 조식·중식 메뉴 목록을 값으로 하는 주간 식단 맵.
- 명시 예외: IOException
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_SchoolMenuWeek.html#org_zerock_service_SchoolMenuWeek_fetchWeek_LocalDate_)

## org.zerock.service.SchoolMenuWeek.parse(Document)

학교 홈페이지 주간 식단 수집: 주간 식단 HTML의 날짜와 두 끼니를 검증하여 변환한다.

본문에서 호출하는 주요 처리: doc.selectFirst, widget.selectFirst, LocalDate.parse, monday.val, DateTimeFormatter.ofPattern, widget.select, days.size, date.format(DateTimeFormatter.ofPattern("MM.dd")).equals 등. 조건 분기 7개가 있으며 분기별 반환식과 예외는 메서드 상세 및 구현 소스를 참조한다.

- 입력: doc (Document): 파싱할 학교 식단 HTML 문서
- 반환: 날짜를 키로 하고 해당 날짜의 조식·중식 메뉴 목록을 값으로 하는 주간 식단 맵.
- 명시 예외: IOException
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_SchoolMenuWeek.html#org_zerock_service_SchoolMenuWeek_parse_Document_)

## org.zerock.service.UserManagementService.UserManagementService(DataSource)

회원 권한과 작성 제한 객체의 초기 상태와 의존 객체를 설정한다.

선언된 값을 사용하며 구현 소스의 반환·대입 절차를 따른다.

- 입력: source (DataSource): 주입받는 데이터 소스 또는 조회 SQL 조각
- 반환: 없음
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_UserManagementService.html#org_zerock_service_UserManagementService_UserManagementService_DataSource_)

## org.zerock.service.UserManagementService.canWrite(String,String)

회원 권한과 작성 제한: 해당 회원의 작성 제한 여부를 DB에서 확인한다.

본문에서 호출하는 주요 처리: db.queryForObject, Writing.valueOf. JdbcTemplate을 통해 SQL을 직접 실행한다. MyBatis Mapper를 거치지 않는다.

- 입력: userid (String): 회원 식별 아이디; kind (String): 작성 제한 종류(BOARD, REPLY, REVIEW)
- 반환: 회원이 존재하고 해당 작성 제한 컬럼이 N이면 true, 아니면 false.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_UserManagementService.html#org_zerock_service_UserManagementService_canWrite_String_String_)

## org.zerock.service.UserManagementService.isAdmin(String)

회원 권한과 작성 제한: DB에 관리자 권한이 존재하는지 확인한다.

본문에서 호출하는 주요 처리: db.queryForObject. JdbcTemplate을 통해 SQL을 직접 실행한다. MyBatis Mapper를 거치지 않는다.

- 입력: userid (String): 회원 식별 아이디
- 반환: 해당 회원의 ROLE_ADMIN 권한 행이 하나 이상이면 true, 아니면 false.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_UserManagementService.html#org_zerock_service_UserManagementService_isAdmin_String_)

## org.zerock.service.UserManagementService.list(String,int)

회원 권한과 작성 제한: 조건에 맞는 목록을 조회한다.

본문에서 호출하는 주요 처리: db.queryForList. JdbcTemplate을 통해 SQL을 직접 실행한다. MyBatis Mapper를 거치지 않는다.

- 입력: search (String): 회원 아이디 또는 이름 검색어; page (int): 요청 또는 응답 페이지 번호
- 반환: 조건에 해당하는 데이터 목록. 조회 결과가 없을 때의 빈 목록 처리는 구현 및 SQL을 참조한다.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_UserManagementService.html#org_zerock_service_UserManagementService_list_String_int_)

## org.zerock.service.UserManagementService.update(String,String,boolean,boolean,boolean,boolean)

관리자 자격과 자기 권한 해제 금지를 확인하고 회원 권한·작성 제한을 변경한다.

Spring 트랜잭션 경계에서 변경을 수행한다. 본문에서 호출하는 주요 처리: db.execute, isAdmin, actor.equals, db.update. 조건 분기 5개가 있으며 분기별 반환식과 예외는 메서드 상세 및 구현 소스를 참조한다. JdbcTemplate을 통해 SQL을 직접 실행한다. MyBatis Mapper를 거치지 않는다.

- 입력: actor (String): 관리 작업을 수행하는 사용자 아이디; userid (String): 회원 식별 아이디; admin (boolean): 관리자 권한 부여 여부; board (boolean): 게시글 작성 제한 여부(true이면 차단); reply (boolean): 댓글 작성 제한 여부(true이면 차단); review (boolean): 리뷰 작성 제한 여부(true이면 차단)
- 반환: 없음
- 명시 예외: ResponseStatusException
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_UserManagementService.html#org_zerock_service_UserManagementService_update_String_String_boolean_boolean_boolean_boolean_)

## org.zerock.service.UserManagementService.Writing.Writing(String)

작성 제한 종류별 DB 컬럼 객체의 초기 상태와 의존 객체를 설정한다.

선언된 값을 사용하며 구현 소스의 반환·대입 절차를 따른다.

- 입력: column (String): 작성 제한에 대응하는 DB 컬럼명
- 반환: 없음
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_UserManagementService_Writing.html#org_zerock_service_UserManagementService_Writing_Writing_String_)

## org.zerock.controller.AdminControllerTests.pageAndStatusUseCurrentSessionCountAndRealMemoryUsage()

pageAndStatusUseCurrentSessionCountAndRealMemoryUsage 시나리오의 결과와 예외를 검증한다.

본문에서 호출하는 주요 처리: listener.contextInitialized, listener.sessionCreated, request.setSession, assertEquals, controller.admin, model.get, controller.status, response.getHeader 등. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.

- 입력: 없음
- 반환: 없음
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_controller_AdminControllerTests.html#org_zerock_controller_AdminControllerTests_pageAndStatusUseCurrentSessionCountAndRealMemoryUsage__)

## org.zerock.controller.BookmarkControllerTest.setup()

BookmarkControllerTest: setup에서 테스트 실행에 필요한 상태와 의존 객체를 준비한다.

본문에서 호출하는 주요 처리: Proxy.newProxyInstance, getClass().getClassLoader, getClass, m.getName().equals, m.getName, MockMvcBuilders.standaloneSetup(new BookmarkController(service)).build, MockMvcBuilders.standaloneSetup. 조건 분기 1개가 있으며 분기별 반환식과 예외는 메서드 상세 및 구현 소스를 참조한다. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.

- 입력: 없음
- 반환: 없음
- 명시 예외: ResponseStatusException
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_controller_BookmarkControllerTest.html#org_zerock_controller_BookmarkControllerTest_setup__)

## org.zerock.controller.BookmarkControllerTest.writesReturnCommittedJsonAndIgnoreSuppliedUserid()

writesReturnCommittedJsonAndIgnoreSuppliedUserid 시나리오의 결과와 예외를 검증한다.

본문에서 호출하는 주요 처리: mvc.perform(post("[비공개 테스트 값]").param("[비공개 테스트 값]", "[비공개 테스트 값]")).andExpect(status().isOk()).andReturn().getResponse().getContentAsString, mvc.perform(post("[비공개 테스트 값]").param("[비공개 테스트 값]", "[비공개 테스트 값]")).andExpect(status().isOk()).andReturn().getResponse, mvc.perform(post("[비공개 테스트 값]").param("[비공개 테스트 값]", "[비공개 테스트 값]")).andExpect(status().isOk()).andReturn, mvc.perform(post("[비공개 테스트 값]").param("[비공개 테스트 값]", "[비공개 테스트 값]")).andExpect, mvc.perform, post("[비공개 테스트 값]").param, post, status().isOk 등. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.

- 입력: 없음
- 반환: 없음
- 명시 예외: Exception
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_controller_BookmarkControllerTest.html#org_zerock_controller_BookmarkControllerTest_writesReturnCommittedJsonAndIgnoreSuppliedUserid__)

## org.zerock.controller.BookmarkControllerTest.getNeverChangesBookmarks()

getNeverChangesBookmarks 시나리오의 결과와 예외를 검증한다.

본문에서 호출하는 주요 처리: mvc.perform(get("[비공개 테스트 값]")).andExpect, mvc.perform, get, status().isMethodNotAllowed, status, mvc.perform(get("[비공개 테스트 값]")).andExpect, assertNull. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.

- 입력: 없음
- 반환: 없음
- 명시 예외: Exception
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_controller_BookmarkControllerTest.html#org_zerock_controller_BookmarkControllerTest_getNeverChangesBookmarks__)

## org.zerock.controller.BookmarkControllerTest.missingMenuReturns404AndUnauthenticatedServiceReturns401()

missingMenuReturns404AndUnauthenticatedServiceReturns401 시나리오의 결과와 예외를 검증한다.

본문에서 호출하는 주요 처리: mvc.perform(post("[비공개 테스트 값]")).andExpect, mvc.perform, post, status().isNotFound, status, mvc.perform(post("[비공개 테스트 값]")).andExpect, status().isUnauthorized. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.

- 입력: 없음
- 반환: 없음
- 명시 예외: Exception
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_controller_BookmarkControllerTest.html#org_zerock_controller_BookmarkControllerTest_missingMenuReturns404AndUnauthenticatedServiceReturns401__)

## org.zerock.controller.CategoryControllerTest.setUp()

CategoryControllerTest: setUp에서 테스트 실행에 필요한 상태와 의존 객체를 준비한다.

본문에서 호출하는 주요 처리: MenuCategory.values, row.setMenuId, category.ordinal, row.setCategory, category.name, row.setMenuName, category.getLabel, row.setAvgRating 등. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.

- 입력: 없음
- 반환: 없음
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_controller_CategoryControllerTest.html#org_zerock_controller_CategoryControllerTest_setUp__)

## org.zerock.controller.CategoryControllerTest.defaultCategoryIsMain()

defaultCategoryIsMain 시나리오의 결과와 예외를 검증한다.

본문에서 호출하는 주요 처리: mvc.perform(get("[비공개 테스트 값]")).andExpect(status().isOk()).andExpect(view().name("[비공개 테스트 값]")).andExpect(model().attribute("[비공개 테스트 값]", "[비공개 테스트 값]")).andExpect, mvc.perform(get("[비공개 테스트 값]")).andExpect(status().isOk()).andExpect(view().name("[비공개 테스트 값]")).andExpect, mvc.perform(get("[비공개 테스트 값]")).andExpect(status().isOk()).andExpect, mvc.perform(get("[비공개 테스트 값]")).andExpect, mvc.perform, get, status().isOk, status 등. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.

- 입력: 없음
- 반환: 없음
- 명시 예외: Exception
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_controller_CategoryControllerTest.html#org_zerock_controller_CategoryControllerTest_defaultCategoryIsMain__)

## org.zerock.controller.CategoryControllerTest.allFiveCategoriesRetainRatingsAndBookmarks()

allFiveCategoriesRetainRatingsAndBookmarks 시나리오의 결과와 예외를 검증한다.

본문에서 호출하는 주요 처리: MenuCategory.values, mvc.perform(get("[비공개 테스트 값]").param("[비공개 테스트 값]", category.getType())).andExpect(status().isOk()).andExpect(model().attribute("[비공개 테스트 값]", category.getType())).andExpect(model().attribute("[비공개 테스트 값]", 1)).andReturn, mvc.perform(get("[비공개 테스트 값]").param("[비공개 테스트 값]", category.getType())).andExpect(status().isOk()).andExpect(model().attribute("[비공개 테스트 값]", category.getType())).andExpect, mvc.perform(get("[비공개 테스트 값]").param("[비공개 테스트 값]", category.getType())).andExpect(status().isOk()).andExpect, mvc.perform(get("[비공개 테스트 값]").param("[비공개 테스트 값]", category.getType())).andExpect, mvc.perform, get("[비공개 테스트 값]").param, get 등. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.

- 입력: 없음
- 반환: 없음
- 명시 예외: Exception
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_controller_CategoryControllerTest.html#org_zerock_controller_CategoryControllerTest_allFiveCategoriesRetainRatingsAndBookmarks__)

## org.zerock.controller.CategoryControllerTest.emptyCategoryIsSuccessfulEmptyList()

emptyCategoryIsSuccessfulEmptyList 시나리오의 결과와 예외를 검증한다.

본문에서 호출하는 주요 처리: mapper.rows.clear, mvc.perform(get("[비공개 테스트 값]").param("[비공개 테스트 값]", "[비공개 테스트 값]")).andExpect(status().isOk()).andExpect(model().attribute("[비공개 테스트 값]", 0)).andReturn, mvc.perform(get("[비공개 테스트 값]").param("[비공개 테스트 값]", "[비공개 테스트 값]")).andExpect(status().isOk()).andExpect, mvc.perform(get("[비공개 테스트 값]").param("[비공개 테스트 값]", "[비공개 테스트 값]")).andExpect, mvc.perform, get("[비공개 테스트 값]").param, get, status().isOk 등. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.

- 입력: 없음
- 반환: 없음
- 명시 예외: Exception
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_controller_CategoryControllerTest.html#org_zerock_controller_CategoryControllerTest_emptyCategoryIsSuccessfulEmptyList__)

## org.zerock.controller.CategoryControllerTest.invalidCategoriesNeverReachMapper()

invalidCategoriesNeverReachMapper 시나리오의 결과와 예외를 검증한다.

본문에서 호출하는 주요 처리: mvc.perform(get("[비공개 테스트 값]").param("[비공개 테스트 값]", value)).andExpect(status().isBadRequest()).andExpect(view().name("[비공개 테스트 값]")).andExpect, mvc.perform(get("[비공개 테스트 값]").param("[비공개 테스트 값]", value)).andExpect(status().isBadRequest()).andExpect, mvc.perform(get("[비공개 테스트 값]").param("[비공개 테스트 값]", value)).andExpect, mvc.perform, get("[비공개 테스트 값]").param, get, status().isBadRequest, status 등. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.

- 입력: 없음
- 반환: 없음
- 명시 예외: Exception
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_controller_CategoryControllerTest.html#org_zerock_controller_CategoryControllerTest_invalidCategoriesNeverReachMapper__)

## org.zerock.controller.CategoryControllerTest.databaseFailureReturnsGenericError()

databaseFailureReturnsGenericError 시나리오의 결과와 예외를 검증한다.

본문에서 호출하는 주요 처리: mvc.perform(get("[비공개 테스트 값]")).andExpect(status().isInternalServerError()).andExpect(view().name("[비공개 테스트 값]")).andExpect(model().attribute("[비공개 테스트 값]", "[비공개 테스트 값]")).andReturn, mvc.perform(get("[비공개 테스트 값]")).andExpect(status().isInternalServerError()).andExpect(view().name("[비공개 테스트 값]")).andExpect, mvc.perform(get("[비공개 테스트 값]")).andExpect(status().isInternalServerError()).andExpect, mvc.perform(get("[비공개 테스트 값]")).andExpect, mvc.perform, get, status().isInternalServerError, status 등. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.

- 입력: 없음
- 반환: 없음
- 명시 예외: Exception
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_controller_CategoryControllerTest.html#org_zerock_controller_CategoryControllerTest_databaseFailureReturnsGenericError__)

## org.zerock.controller.CategoryControllerTest.existingHomeMappingsStillResolve()

existingHomeMappingsStillResolve 시나리오의 결과와 예외를 검증한다.

본문에서 호출하는 주요 처리: mvc.perform(get("[비공개 테스트 값]")).andExpect, mvc.perform, get, view().name, view, mvc.perform(get("[비공개 테스트 값]" + page)).andExpect(status().isOk()).andExpect, mvc.perform(get("[비공개 테스트 값]" + page)).andExpect, status().isOk 등. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.

- 입력: 없음
- 반환: 없음
- 명시 예외: Exception
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_controller_CategoryControllerTest.html#org_zerock_controller_CategoryControllerTest_existingHomeMappingsStillResolve__)

## org.zerock.controller.CategoryControllerTest.homeWithDietService()

CategoryControllerTest: homeWithDietService에서 선언된 입력에 대한 처리 절차를 수행한다.

본문에서 호출하는 주요 처리: java.lang.reflect.Proxy.newProxyInstance, getClass().getClassLoader, getClass, java.util.Collections.emptyList, org.springframework.test.util.ReflectionTestUtils.setField. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.

- 입력: 없음
- 반환: HomeController 형태의 테스트 보조 결과. 분기별 반환식은 구현 소스를 참조한다.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_controller_CategoryControllerTest.html#org_zerock_controller_CategoryControllerTest_homeWithDietService__)

## org.zerock.controller.DailyReviewControllerTest.setup()

DailyReviewControllerTest: setup에서 테스트 실행에 필요한 상태와 의존 객체를 준비한다.

본문에서 호출하는 주요 처리: Proxy.newProxyInstance, getClass().getClassLoader, getClass, MockMvcBuilders.standaloneSetup(new DailyReviewController(service)).build, MockMvcBuilders.standaloneSetup. 조건 분기 1개가 있으며 분기별 반환식과 예외는 메서드 상세 및 구현 소스를 참조한다. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.

- 입력: 없음
- 반환: 없음
- 명시 예외: ResponseStatusException
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_controller_DailyReviewControllerTest.html#org_zerock_controller_DailyReviewControllerTest_setup__)

## org.zerock.controller.DailyReviewControllerTest.registrationUsesPrgAndIgnoresForgedUserDateAndMenu()

registrationUsesPrgAndIgnoresForgedUserDateAndMenu 시나리오의 결과와 예외를 검증한다.

본문에서 호출하는 주요 처리: mvc.perform(post("[비공개 테스트 값]").param("[비공개 테스트 값]", "[비공개 테스트 값]").param("[비공개 테스트 값]", "[비공개 테스트 값]").param("[비공개 테스트 값]", "[비공개 테스트 값]").param("[비공개 테스트 값]", "[비공개 테스트 값]").param("[비공개 테스트 값]", "[비공개 테스트 값]").param("[비공개 테스트 값]", "[비공개 테스트 값]")).andExpect(status().is3xxRedirection()).andExpect(redirectedUrl("[비공개 테스트 값]")).andExpect, mvc.perform(post("[비공개 테스트 값]").param("[비공개 테스트 값]", "[비공개 테스트 값]").param("[비공개 테스트 값]", "[비공개 테스트 값]").param("[비공개 테스트 값]", "[비공개 테스트 값]").param("[비공개 테스트 값]", "[비공개 테스트 값]").param("[비공개 테스트 값]", "[비공개 테스트 값]").param("[비공개 테스트 값]", "[비공개 테스트 값]")).andExpect(status().is3xxRedirection()).andExpect, mvc.perform(post("[비공개 테스트 값]").param("[비공개 테스트 값]", "[비공개 테스트 값]").param("[비공개 테스트 값]", "[비공개 테스트 값]").param("[비공개 테스트 값]", "[비공개 테스트 값]").param("[비공개 테스트 값]", "[비공개 테스트 값]").param("[비공개 테스트 값]", "[비공개 테스트 값]").param("[비공개 테스트 값]", "[비공개 테스트 값]")).andExpect, mvc.perform, post("[비공개 테스트 값]").param("[비공개 테스트 값]", "[비공개 테스트 값]").param("[비공개 테스트 값]", "[비공개 테스트 값]").param("[비공개 테스트 값]", "[비공개 테스트 값]").param("[비공개 테스트 값]", "[비공개 테스트 값]").param("[비공개 테스트 값]", "[비공개 테스트 값]").param, post("[비공개 테스트 값]").param("[비공개 테스트 값]", "[비공개 테스트 값]").param("[비공개 테스트 값]", "[비공개 테스트 값]").param("[비공개 테스트 값]", "[비공개 테스트 값]").param("[비공개 테스트 값]", "[비공개 테스트 값]").param, post("[비공개 테스트 값]").param("[비공개 테스트 값]", "[비공개 테스트 값]").param("[비공개 테스트 값]", "[비공개 테스트 값]").param("[비공개 테스트 값]", "[비공개 테스트 값]").param, post("[비공개 테스트 값]").param("[비공개 테스트 값]", "[비공개 테스트 값]").param("[비공개 테스트 값]", "[비공개 테스트 값]").param 등. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.

- 입력: 없음
- 반환: 없음
- 명시 예외: Exception
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_controller_DailyReviewControllerTest.html#org_zerock_controller_DailyReviewControllerTest_registrationUsesPrgAndIgnoresForgedUserDateAndMenu__)

## org.zerock.controller.DailyReviewControllerTest.invalidScoreAndDuplicateReturnErrorFlash()

invalidScoreAndDuplicateReturnErrorFlash 시나리오의 결과와 예외를 검증한다.

본문에서 호출하는 주요 처리: mvc.perform(post("[비공개 테스트 값]").param("[비공개 테스트 값]", "[비공개 테스트 값]").param("[비공개 테스트 값]", "[비공개 테스트 값]")).andExpect, mvc.perform, post("[비공개 테스트 값]").param("[비공개 테스트 값]", "[비공개 테스트 값]").param, post("[비공개 테스트 값]").param, post, flash().attributeExists, flash, assertNull 등. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.

- 입력: 없음
- 반환: 없음
- 명시 예외: Exception
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_controller_DailyReviewControllerTest.html#org_zerock_controller_DailyReviewControllerTest_invalidScoreAndDuplicateReturnErrorFlash__)

## org.zerock.controller.DailyReviewControllerTest.ownershipFailuresAreNotReportedAsSuccess()

ownershipFailuresAreNotReportedAsSuccess 시나리오의 결과와 예외를 검증한다.

본문에서 호출하는 주요 처리: mvc.perform(post("[비공개 테스트 값]").param("[비공개 테스트 값]", "[비공개 테스트 값]")).andExpect, mvc.perform, post("[비공개 테스트 값]").param, post, status().isForbidden, status, mvc.perform(post("[비공개 테스트 값]")).andExpect. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.

- 입력: 없음
- 반환: 없음
- 명시 예외: Exception
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_controller_DailyReviewControllerTest.html#org_zerock_controller_DailyReviewControllerTest_ownershipFailuresAreNotReportedAsSuccess__)

## org.zerock.controller.DailyReviewControllerTest.writesRedirectAndListingIsPublicGet()

writesRedirectAndListingIsPublicGet 시나리오의 결과와 예외를 검증한다.

본문에서 호출하는 주요 처리: mvc.perform(post("[비공개 테스트 값]").param("[비공개 테스트 값]", "[비공개 테스트 값]").param("[비공개 테스트 값]", "[비공개 테스트 값]")).andExpect, mvc.perform, post("[비공개 테스트 값]").param("[비공개 테스트 값]", "[비공개 테스트 값]").param, post("[비공개 테스트 값]").param, post, redirectedUrl, assertArrayEquals, mvc.perform(post("[비공개 테스트 값]")).andExpect 등. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.

- 입력: 없음
- 반환: 없음
- 명시 예외: Exception
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_controller_DailyReviewControllerTest.html#org_zerock_controller_DailyReviewControllerTest_writesRedirectAndListingIsPublicGet__)

## org.zerock.controller.HomeControllerTests.mvc(List<String>)

HomeControllerTests: mvc에서 선언된 입력에 대한 처리 절차를 수행한다.

본문에서 호출하는 주요 처리: Proxy.newProxyInstance, getClass().getClassLoader, getClass, method.getName().equals, method.getName, calls.add, Collections.emptyList, ReflectionTestUtils.setField 등. 조건 분기 1개가 있으며 분기별 반환식과 예외는 메서드 상세 및 구현 소스를 참조한다. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.

- 입력: calls (List<String>): calls 테스트 상태 또는 검증 입력(List<String>)
- 반환: MockMvc 형태의 테스트 보조 결과. 분기별 반환식은 구현 소스를 참조한다.
- 명시 예외: AssertionError
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_controller_HomeControllerTests.html#org_zerock_controller_HomeControllerTests_mvc_List_String__)

## org.zerock.controller.HomeControllerTests.homeOnlyLoadsTodayAndTomorrowForCurrentUser()

homeOnlyLoadsTodayAndTomorrowForCurrentUser 시나리오의 결과와 예외를 검증한다.

본문에서 호출하는 주요 처리: mvc(calls).perform(get("[비공개 테스트 값]").principal(()->"[비공개 테스트 값]").param("[비공개 테스트 값]", "[비공개 테스트 값]")).andExpect(status().isOk()).andExpect(view().name("[비공개 테스트 값]")).andExpect(model().attributeExists("[비공개 테스트 값]", "[비공개 테스트 값]", "[비공개 테스트 값]", "[비공개 테스트 값]")).andExpect, mvc(calls).perform(get("[비공개 테스트 값]").principal(()->"[비공개 테스트 값]").param("[비공개 테스트 값]", "[비공개 테스트 값]")).andExpect(status().isOk()).andExpect(view().name("[비공개 테스트 값]")).andExpect, mvc(calls).perform(get("[비공개 테스트 값]").principal(()->"[비공개 테스트 값]").param("[비공개 테스트 값]", "[비공개 테스트 값]")).andExpect(status().isOk()).andExpect, mvc(calls).perform(get("[비공개 테스트 값]").principal(()->"[비공개 테스트 값]").param("[비공개 테스트 값]", "[비공개 테스트 값]")).andExpect, mvc(calls).perform, mvc, get("[비공개 테스트 값]").principal(()->"[비공개 테스트 값]").param, get("[비공개 테스트 값]").principal 등. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.

- 입력: 없음
- 반환: 없음
- 명시 예외: Exception, AssertionError
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_controller_HomeControllerTests.html#org_zerock_controller_HomeControllerTests_homeOnlyLoadsTodayAndTomorrowForCurrentUser__)

## org.zerock.controller.HomeControllerTests.anonymousHomeKeepsMenuAccess()

anonymousHomeKeepsMenuAccess 시나리오의 결과와 예외를 검증한다.

본문에서 호출하는 주요 처리: mvc(calls).perform(get("[비공개 테스트 값]")).andExpect, mvc(calls).perform, mvc, get, status().isOk, status, assertEquals, calls.toString. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.

- 입력: 없음
- 반환: 없음
- 명시 예외: Exception, AssertionError
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_controller_HomeControllerTests.html#org_zerock_controller_HomeControllerTests_anonymousHomeKeepsMenuAccess__)

## org.zerock.controller.HomeControllerTests.removedDietReviewRoutesHaveNoHandler()

removedDietReviewRoutesHaveNoHandler 시나리오의 결과와 예외를 검증한다.

본문에서 호출하는 주요 처리: mvc, mvc.perform(post(path).principal(()->"[비공개 테스트 값]")).andExpect, mvc.perform, post(path).principal, post, status().isNotFound, status. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.

- 입력: 없음
- 반환: 없음
- 명시 예외: Exception, AssertionError
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_controller_HomeControllerTests.html#org_zerock_controller_HomeControllerTests_removedDietReviewRoutesHaveNoHandler__)

## org.zerock.controller.HomeControllerTests.anonymous_41.refresh(java.time.LocalDate)

anonymous_41: 관련 상태를 갱신한다.

테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.

- 입력: today (java.time.LocalDate): 주간 식단 계산 기준 날짜
- 반환: 없음
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_controller_HomeControllerTests_anonymous_41.html#org_zerock_controller_HomeControllerTests_anonymous_41_refresh_java_time_LocalDate_)

## org.zerock.controller.MenuControllerTest.setUp()

MenuControllerTest: setUp에서 테스트 실행에 필요한 상태와 의존 객체를 준비한다.

본문에서 호출하는 주요 처리: MockMvcBuilders.standaloneSetup(new HomeController(), new MenuController(service), new MenuPopupReviewController(service)).setViewResolvers(new InternalResourceViewResolver("[비공개 테스트 값]", "[비공개 테스트 값]")).build, MockMvcBuilders.standaloneSetup(new HomeController(), new MenuController(service), new MenuPopupReviewController(service)).setViewResolvers, MockMvcBuilders.standaloneSetup. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.

- 입력: 없음
- 반환: 없음
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_controller_MenuControllerTest.html#org_zerock_controller_MenuControllerTest_setUp__)

## org.zerock.controller.MenuControllerTest.anonymousDetailIsIndependentPopupView()

anonymousDetailIsIndependentPopupView 시나리오의 결과와 예외를 검증한다.

본문에서 호출하는 주요 처리: mvc.perform(get("[비공개 테스트 값]")).andExpect(status().isOk()).andExpect(view().name("[비공개 테스트 값]")).andExpect(header().string("[비공개 테스트 값]", "[비공개 테스트 값]")).andExpect, mvc.perform(get("[비공개 테스트 값]")).andExpect(status().isOk()).andExpect(view().name("[비공개 테스트 값]")).andExpect, mvc.perform(get("[비공개 테스트 값]")).andExpect(status().isOk()).andExpect, mvc.perform(get("[비공개 테스트 값]")).andExpect, mvc.perform, get, status().isOk, status 등. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.

- 입력: 없음
- 반환: 없음
- 명시 예외: Exception
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_controller_MenuControllerTest.html#org_zerock_controller_MenuControllerTest_anonymousDetailIsIndependentPopupView__)

## org.zerock.controller.MenuControllerTest.missingAndMalformedMenuIdsDoNotOpenWrongFood()

missingAndMalformedMenuIdsDoNotOpenWrongFood 시나리오의 결과와 예외를 검증한다.

본문에서 호출하는 주요 처리: mvc.perform(get("[비공개 테스트 값]")).andExpect, mvc.perform, get, status().isNotFound, status, mvc.perform(get("[비공개 테스트 값]")).andExpect, mvc.perform(get("[비공개 테스트 값]")).andExpect, status().isBadRequest. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.

- 입력: 없음
- 반환: 없음
- 명시 예외: Exception
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_controller_MenuControllerTest.html#org_zerock_controller_MenuControllerTest_missingAndMalformedMenuIdsDoNotOpenWrongFood__)

## org.zerock.controller.MenuControllerTest.allMutationsUsePrgAndSuccessFlash()

allMutationsUsePrgAndSuccessFlash 시나리오의 결과와 예외를 검증한다.

본문에서 호출하는 주요 처리: Arrays.asList, mvc.perform(post(path).param("[비공개 테스트 값]", "[비공개 테스트 값]").param("[비공개 테스트 값]", "[비공개 테스트 값]")).andExpect(status().is3xxRedirection()).andExpect(redirectedUrl("[비공개 테스트 값]")).andExpect, mvc.perform(post(path).param("[비공개 테스트 값]", "[비공개 테스트 값]").param("[비공개 테스트 값]", "[비공개 테스트 값]")).andExpect(status().is3xxRedirection()).andExpect, mvc.perform(post(path).param("[비공개 테스트 값]", "[비공개 테스트 값]").param("[비공개 테스트 값]", "[비공개 테스트 값]")).andExpect, mvc.perform, post(path).param("[비공개 테스트 값]", "[비공개 테스트 값]").param, post(path).param, post 등. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.

- 입력: 없음
- 반환: 없음
- 명시 예외: Exception
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_controller_MenuControllerTest.html#org_zerock_controller_MenuControllerTest_allMutationsUsePrgAndSuccessFlash__)

## org.zerock.controller.MenuControllerTest.validationErrorsNeverEmitSuccessFlag()

validationErrorsNeverEmitSuccessFlag 시나리오의 결과와 예외를 검증한다.

본문에서 호출하는 주요 처리: mvc.perform(post("[비공개 테스트 값]").param("[비공개 테스트 값]", "[비공개 테스트 값]").param("[비공개 테스트 값]", "[비공개 테스트 값]")).andExpect(redirectedUrl("[비공개 테스트 값]")).andReturn, mvc.perform(post("[비공개 테스트 값]").param("[비공개 테스트 값]", "[비공개 테스트 값]").param("[비공개 테스트 값]", "[비공개 테스트 값]")).andExpect, mvc.perform, post("[비공개 테스트 값]").param("[비공개 테스트 값]", "[비공개 테스트 값]").param, post("[비공개 테스트 값]").param, post, redirectedUrl, assertFalse 등. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.

- 입력: 없음
- 반환: 없음
- 명시 예외: Exception
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_controller_MenuControllerTest.html#org_zerock_controller_MenuControllerTest_validationErrorsNeverEmitSuccessFlag__)

## org.zerock.controller.MenuControllerTest.forbiddenMutationsRemainForbidden()

forbiddenMutationsRemainForbidden 시나리오의 결과와 예외를 검증한다.

본문에서 호출하는 주요 처리: mvc.perform(post("[비공개 테스트 값]")).andExpect, mvc.perform, post, status().isForbidden, status. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.

- 입력: 없음
- 반환: 없음
- 명시 예외: Exception
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_controller_MenuControllerTest.html#org_zerock_controller_MenuControllerTest_forbiddenMutationsRemainForbidden__)

## org.zerock.controller.MenuControllerTest.anonymous_44.getPage(Long,int)

anonymous_44: 리뷰 목록과 통계를 페이지 단위로 조회한다.

본문에서 호출하는 주요 처리: menu.setMenuId, menu.setCategory, menu.setMenuName, p.setMenu, p.setSummary, getSummary, p.setReviews, Collections.emptyList 등. 조건 분기 1개가 있으며 분기별 반환식과 예외는 메서드 상세 및 구현 소스를 참조한다. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.

- 입력: id (Long): 대상 식별번호; page (int): 요청 또는 응답 페이지 번호
- 반환: MenuReviewPage 형태의 테스트 보조 결과. 분기별 반환식은 구현 소스를 참조한다.
- 명시 예외: ResponseStatusException
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_controller_MenuControllerTest_anonymous_44.html#org_zerock_controller_MenuControllerTest_anonymous_44_getPage_Long_int_)

## org.zerock.controller.MenuControllerTest.anonymous_44.getSummary(Long)

anonymous_44: 리뷰 별점 통계를 조회한다.

본문에서 호출하는 주요 처리: s.setMenuId. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.

- 입력: id (Long): 대상 식별번호
- 반환: MenuReviewSummary 형태의 테스트 보조 결과. 분기별 반환식은 구현 소스를 참조한다.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_controller_MenuControllerTest_anonymous_44.html#org_zerock_controller_MenuControllerTest_anonymous_44_getSummary_Long_)

## org.zerock.controller.MenuControllerTest.anonymous_44.getListByUserid(String)

anonymous_44: getListByUserid에서 지정 조건에 맞는 목록을 조회한다.

본문에서 호출하는 주요 처리: Collections.emptyList. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.

- 입력: userid (String): 회원 식별 아이디
- 반환: List<MenuReviewVO> 형태의 테스트 보조 결과. 분기별 반환식은 구현 소스를 참조한다.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_controller_MenuControllerTest_anonymous_44.html#org_zerock_controller_MenuControllerTest_anonymous_44_getListByUserid_String_)

## org.zerock.controller.MenuControllerTest.anonymous_44.register(Long,Integer,String)

anonymous_44: 데이터를 등록한다.

조건 분기 1개가 있으며 분기별 반환식과 예외는 메서드 상세 및 구현 소스를 참조한다. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.

- 입력: id (Long): 대상 식별번호; score (Integer): 요청 별점(리뷰 서비스에서 1~5 검증); text (String): 입력 리뷰 본문
- 반환: 없음
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_controller_MenuControllerTest_anonymous_44.html#org_zerock_controller_MenuControllerTest_anonymous_44_register_Long_Integer_String_)

## org.zerock.controller.MenuControllerTest.anonymous_44.modify(Long,Long,Integer,String)

anonymous_44: 데이터를 수정한다.

본문에서 호출하는 주요 처리: register. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.

- 입력: id (Long): 대상 식별번호; rid (Long): rid 테스트 상태 또는 검증 입력(Long); score (Integer): 요청 별점(리뷰 서비스에서 1~5 검증); text (String): 입력 리뷰 본문
- 반환: 없음
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_controller_MenuControllerTest_anonymous_44.html#org_zerock_controller_MenuControllerTest_anonymous_44_modify_Long_Long_Integer_String_)

## org.zerock.controller.MenuControllerTest.anonymous_44.remove(Long,Long)

anonymous_44: 대상 데이터를 삭제한다.

본문에서 호출하는 주요 처리: register. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.

- 입력: id (Long): 대상 식별번호; rid (Long): rid 테스트 상태 또는 검증 입력(Long)
- 반환: 없음
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_controller_MenuControllerTest_anonymous_44.html#org_zerock_controller_MenuControllerTest_anonymous_44_remove_Long_Long_)

## org.zerock.listener.SessionListenerTests.countsLiveSessionsWithoutCountingIdChangesAsNewVisitors()

countsLiveSessionsWithoutCountingIdChangesAsNewVisitors 시나리오의 결과와 예외를 검증한다.

본문에서 호출하는 주요 처리: listener.contextInitialized, listener.sessionCreated, session.changeSessionId, assertEquals, SessionListener.getActiveUserCnt, listener.sessionDestroyed. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.

- 입력: 없음
- 반환: 없음
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_listener_SessionListenerTests.html#org_zerock_listener_SessionListenerTests_countsLiveSessionsWithoutCountingIdChangesAsNewVisitors__)

## org.zerock.listener.SessionListenerTests.concurrentSessionsRemainAccurateAndContextsAreIsolated()

concurrentSessionsRemainAccurateAndContextsAreIsolated 시나리오의 결과와 예외를 검증한다.

본문에서 호출하는 주요 처리: listener.contextInitialized, Executors.newFixedThreadPool, events.add, work.add, pool.submit, listener.sessionCreated, future.get, assertEquals 등. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.

- 입력: 없음
- 반환: 없음
- 명시 예외: Exception
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_listener_SessionListenerTests.html#org_zerock_listener_SessionListenerTests_concurrentSessionsRemainAccurateAndContextsAreIsolated__)

## org.zerock.mapper.BookmarkMapperXmlTest.allOperationsBindUserAndMenuAndDoNotAlterReviews()

allOperationsBindUserAndMenuAndDoNotAlterReviews 시나리오의 결과와 예외를 검증한다.

본문에서 호출하는 주요 처리: c.addMapper, p.put, BookmarkMapper.class.getMethods, c.getMappedStatement(BookmarkMapper.class.getName() + "[비공개 테스트 값]" + m.getName()).getBoundSql, c.getMappedStatement, BookmarkMapper.class.getName, m.getName, assertFalse 등. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.

- 입력: 없음
- 반환: 없음
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_mapper_BookmarkMapperXmlTest.html#org_zerock_mapper_BookmarkMapperXmlTest_allOperationsBindUserAndMenuAndDoNotAlterReviews__)

## org.zerock.mapper.BookmarkMapperXmlTest.categoryQueryIncludesUserStateAndActualTotalTogether()

categoryQueryIncludesUserStateAndActualTotalTogether 시나리오의 결과와 예외를 검증한다.

본문에서 호출하는 주요 처리: c.addMapper, p.put, c.getMappedStatement(MenuMapper.class.getName() + "[비공개 테스트 값]").getBoundSql, c.getMappedStatement, MenuMapper.class.getName, assertTrue, sql.getSql().contains, sql.getSql 등. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.

- 입력: 없음
- 반환: 없음
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_mapper_BookmarkMapperXmlTest.html#org_zerock_mapper_BookmarkMapperXmlTest_categoryQueryIncludesUserStateAndActualTotalTogether__)

## org.zerock.mapper.DailyDietMapperTests.homeQueryBindsUserAndDateWithoutReviewDependency()

homeQueryBindsUserAndDateWithoutReviewDependency 시나리오의 결과와 예외를 검증한다.

본문에서 호출하는 주요 처리: config.addMapper, params.put, config.getMappedStatement(DailyDietMapper.class.getName() + "[비공개 테스트 값]").getBoundSql, config.getMappedStatement, DailyDietMapper.class.getName, assertFalse, sql.getSql().contains, sql.getSql 등. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.

- 입력: 없음
- 반환: 없음
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_mapper_DailyDietMapperTests.html#org_zerock_mapper_DailyDietMapperTests_homeQueryBindsUserAndDateWithoutReviewDependency__)

## org.zerock.mapper.DailyReviewMapperXmlTest.statementsBindValuesAndNeverTouchMenuOrDietData()

statementsBindValuesAndNeverTouchMenuOrDietData 시나리오의 결과와 예외를 검증한다.

본문에서 호출하는 주요 처리: c.addMapper, p.put, DailyReviewMapper.class.getMethods, c.getMappedStatement(DailyReviewMapper.class.getName() + "[비공개 테스트 값]" + method.getName()).getBoundSql, c.getMappedStatement, DailyReviewMapper.class.getName, method.getName, assertFalse 등. 조건 분기 1개가 있으며 분기별 반환식과 예외는 메서드 상세 및 구현 소스를 참조한다. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.

- 입력: 없음
- 반환: 없음
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_mapper_DailyReviewMapperXmlTest.html#org_zerock_mapper_DailyReviewMapperXmlTest_statementsBindValuesAndNeverTouchMenuOrDietData__)

## org.zerock.mapper.MenuMapperXmlTest.loadMapperFromClasspath()

MenuMapperXmlTest: loadMapperFromClasspath에서 선언된 입력에 대한 처리 절차를 수행한다.

본문에서 호출하는 주요 처리: configuration.addMapper. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.

- 입력: 없음
- 반환: 없음
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_mapper_MenuMapperXmlTest.html#org_zerock_mapper_MenuMapperXmlTest_loadMapperFromClasspath__)

## org.zerock.mapper.MenuMapperXmlTest.explicitResultMapIncludesEveryColumn()

explicitResultMapIncludesEveryColumn 시나리오의 결과와 예외를 검증한다.

본문에서 호출하는 주요 처리: configuration.getResultMap, assertEquals, resultMap.getType, resultMap.getResultMappings, actual.put, mapping.getColumn, mapping.getProperty, actual.size 등. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.

- 입력: 없음
- 반환: 없음
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_mapper_MenuMapperXmlTest.html#org_zerock_mapper_MenuMapperXmlTest_explicitResultMapIncludesEveryColumn__)

## org.zerock.mapper.MenuMapperXmlTest.categoryQueriesBindValuesRatherThanInterpolateSql()

categoryQueriesBindValuesRatherThanInterpolateSql 시나리오의 결과와 예외를 검증한다.

본문에서 호출하는 주요 처리: params.put, configuration.getMappedStatement(PREFIX + statement).getBoundSql, configuration.getMappedStatement, bound.getSql().replaceAll("[비공개 테스트 값]", "[비공개 테스트 값]").trim, bound.getSql().replaceAll, bound.getSql, assertTrue, sql.contains 등. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.

- 입력: 없음
- 반환: 없음
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_mapper_MenuMapperXmlTest.html#org_zerock_mapper_MenuMapperXmlTest_categoryQueriesBindValuesRatherThanInterpolateSql__)

## org.zerock.mapper.MenuMapperXmlTest.listOrderingAndDetailParameterAreRegistered()

listOrderingAndDetailParameterAreRegistered 시나리오의 결과와 예외를 검증한다.

본문에서 호출하는 주요 처리: configuration.getMappedStatement(PREFIX + statement).getBoundSql(null).getSql, configuration.getMappedStatement(PREFIX + statement).getBoundSql, configuration.getMappedStatement, assertTrue, sql.contains, configuration.getMappedStatement(PREFIX + "[비공개 테스트 값]").getBoundSql, detail.getSql().contains, detail.getSql 등. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.

- 입력: 없음
- 반환: 없음
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_mapper_MenuMapperXmlTest.html#org_zerock_mapper_MenuMapperXmlTest_listOrderingAndDetailParameterAreRegistered__)

## org.zerock.mapper.MenuMapperXmlTest.bookmarkedListQueryBindsUseridAndJoinsMenusInRecentOrder()

bookmarkedListQueryBindsUseridAndJoinsMenusInRecentOrder 시나리오의 결과와 예외를 검증한다.

본문에서 호출하는 주요 처리: params.put, configuration.getMappedStatement(PREFIX + "[비공개 테스트 값]").getBoundSql, configuration.getMappedStatement, bound.getSql().replaceAll("[비공개 테스트 값]", "[비공개 테스트 값]").trim, bound.getSql().replaceAll, bound.getSql, assertTrue, sql.contains 등. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.

- 입력: 없음
- 반환: 없음
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_mapper_MenuMapperXmlTest.html#org_zerock_mapper_MenuMapperXmlTest_bookmarkedListQueryBindsUseridAndJoinsMenusInRecentOrder__)

## org.zerock.mapper.MenuReviewMapperTests.mapperParsesAndBindsAnonymousListingAndWrites()

mapperParsesAndBindsAnonymousListingAndWrites 시나리오의 결과와 예외를 검증한다.

본문에서 호출하는 주요 처리: getClass().getClassLoader().getResourceAsStream, getClass().getClassLoader, getClass, assertNotNull, config.getSqlFragments, assertFalse, config.hasStatement, MenuReviewMapper.class.getName 등. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.

- 입력: 없음
- 반환: 없음
- 명시 예외: Exception
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_mapper_MenuReviewMapperTests.html#org_zerock_mapper_MenuReviewMapperTests_mapperParsesAndBindsAnonymousListingAndWrites__)

## org.zerock.mapper.MenuReviewMapperXmlTest.allStatementsLoadAndBindUntrustedValues()

allStatementsLoadAndBindUntrustedValues 시나리오의 결과와 예외를 검증한다.

본문에서 호출하는 주요 처리: c.addMapper, p.put, Arrays.asList, c.getMappedStatement("[비공개 테스트 값]" + id).getBoundSql, c.getMappedStatement, assertFalse, sql.getSql().contains, sql.getSql 등. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.

- 입력: 없음
- 반환: 없음
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_mapper_MenuReviewMapperXmlTest.html#org_zerock_mapper_MenuReviewMapperXmlTest_allStatementsLoadAndBindUntrustedValues__)

## org.zerock.menu.StubMenuMapper.getList()

StubMenu: 목록을 조회한다.

테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.

- 입력: 없음
- 반환: List<MenuVO> 형태의 테스트 보조 결과. 분기별 반환식은 구현 소스를 참조한다.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_menu_StubMenuMapper.html#org_zerock_menu_StubMenuMapper_getList__)

## org.zerock.menu.StubMenuMapper.getListByCategory(String,String)

StubMenu: getListByCategory에서 지정 조건에 맞는 목록을 조회한다.

본문에서 호출하는 주요 처리: rows.stream().filter((row)->category.equals(row.getCategory())).collect, rows.stream().filter, rows.stream, category.equals, row.getCategory, Collectors.toList. 조건 분기 1개가 있으며 분기별 반환식과 예외는 메서드 상세 및 구현 소스를 참조한다. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.

- 입력: category (String): 메뉴 카테고리 코드(MAIN, SIDE, DESSERT, DRINK, ETC); userid (String): 회원 식별 아이디
- 반환: List<MenuVO> 형태의 테스트 보조 결과. 분기별 반환식은 구현 소스를 참조한다.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_menu_StubMenuMapper.html#org_zerock_menu_StubMenuMapper_getListByCategory_String_String_)

## org.zerock.menu.StubMenuMapper.read(Long)

StubMenu: 식별 조건으로 단건 정보를 조회한다.

본문에서 호출하는 주요 처리: rows.stream().filter((row)->menuId.equals(row.getMenuId())).findFirst().orElse, rows.stream().filter((row)->menuId.equals(row.getMenuId())).findFirst, rows.stream().filter, rows.stream, menuId.equals, row.getMenuId. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.

- 입력: menuId (Long): 음식 메뉴 식별번호
- 반환: MenuVO 형태의 테스트 보조 결과. 분기별 반환식은 구현 소스를 참조한다.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_menu_StubMenuMapper.html#org_zerock_menu_StubMenuMapper_read_Long_)

## org.zerock.menu.StubMenuMapper.getCountByCategory(String)

StubMenu: getCountByCategory에서 조건에 맞는 건수 또는 존재 여부를 조회한다.

본문에서 호출하는 주요 처리: getListByCategory(category, null).size, getListByCategory. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.

- 입력: category (String): 메뉴 카테고리 코드(MAIN, SIDE, DESSERT, DRINK, ETC)
- 반환: int 형태의 테스트 보조 결과. 분기별 반환식은 구현 소스를 참조한다.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_menu_StubMenuMapper.html#org_zerock_menu_StubMenuMapper_getCountByCategory_String_)

## org.zerock.menu.StubMenuMapper.getBookmarkedListByUserid(String)

StubMenu: getBookmarkedListByUserid에서 대상 정보를 조회한다.

본문에서 호출하는 주요 처리: rows.stream().filter(MenuVO::isBookmarked).collect, rows.stream().filter, rows.stream, Collectors.toList. 조건 분기 1개가 있으며 분기별 반환식과 예외는 메서드 상세 및 구현 소스를 참조한다. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.

- 입력: userid (String): 회원 식별 아이디
- 반환: List<MenuVO> 형태의 테스트 보조 결과. 분기별 반환식은 구현 소스를 참조한다.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_menu_StubMenuMapper.html#org_zerock_menu_StubMenuMapper_getBookmarkedListByUserid_String_)

## org.zerock.security.MemberTests.testInsertMember()

testInsertMember 시나리오의 결과와 예외를 검증한다.

본문에서 호출하는 주요 처리: ds.getConnection, con.prepareStatement, pstmt.setString, pwencoder.encode, pstmt.executeUpdate, e.printStackTrace, pstmt.close, con.close. 조건 분기 4개가 있으며 분기별 반환식과 예외는 메서드 상세 및 구현 소스를 참조한다. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.

- 입력: 없음
- 반환: 없음
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_security_MemberTests.html#org_zerock_security_MemberTests_testInsertMember__)

## org.zerock.security.MemberTests.testInsertAuth()

testInsertAuth 시나리오의 결과와 예외를 검증한다.

본문에서 호출하는 주요 처리: ds.getConnection, con.prepareStatement, pstmt.setString, pstmt.executeUpdate, e.printStackTrace, pstmt.close, con.close. 조건 분기 4개가 있으며 분기별 반환식과 예외는 메서드 상세 및 구현 소스를 참조한다. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.

- 입력: 없음
- 반환: 없음
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_security_MemberTests.html#org_zerock_security_MemberTests_testInsertAuth__)

## org.zerock.security.MenuReviewSecurityTests.setUp()

MenuReviewSecurityTests: setUp에서 테스트 실행에 필요한 상태와 의존 객체를 준비한다.

본문에서 호출하는 주요 처리: AnnotationConfigUtils.registerAnnotationConfigProcessors, context.getBeanFactory().registerSingleton, context.getBeanFactory, Proxy.newProxyInstance, DataSource.class.getClassLoader, MemberMapper.class.getClassLoader, context.refresh, context.getBean. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.

- 입력: 없음
- 반환: 없음
- 명시 예외: AssertionError
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_security_MenuReviewSecurityTests.html#org_zerock_security_MenuReviewSecurityTests_setUp__)

## org.zerock.security.MenuReviewSecurityTests.close()

MenuReviewSecurityTests: close에서 테스트 실행 후 상태 또는 자원을 정리한다.

본문에서 호출하는 주요 처리: context.close. 조건 분기 1개가 있으며 분기별 반환식과 예외는 메서드 상세 및 구현 소스를 참조한다. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.

- 입력: 없음
- 반환: 없음
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_security_MenuReviewSecurityTests.html#org_zerock_security_MenuReviewSecurityTests_close__)

## org.zerock.security.MenuReviewSecurityTests.request(String,boolean,boolean)

MenuReviewSecurityTests: request에서 선언된 입력에 대한 처리 절차를 수행한다.

본문에서 호출하는 주요 처리: request.setServletPath, request.setSession, request.getSession().setAttribute, request.getSession, AuthorityUtils.createAuthorityList, repository.generateToken, repository.saveToken, request.setParameter 등. 조건 분기 2개가 있으며 분기별 반환식과 예외는 메서드 상세 및 구현 소스를 참조한다. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.

- 입력: path (String): path 테스트 상태 또는 검증 입력(String); loggedIn (boolean): loggedIn 테스트 상태 또는 검증 입력(boolean); csrf (boolean): csrf 테스트 상태 또는 검증 입력(boolean)
- 반환: MockHttpServletRequest 형태의 테스트 보조 결과. 분기별 반환식은 구현 소스를 참조한다.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_security_MenuReviewSecurityTests.html#org_zerock_security_MenuReviewSecurityTests_request_String_boolean_boolean_)

## org.zerock.security.MenuReviewSecurityTests.anonymousCannotReachAnyWriteEndpoint()

anonymousCannotReachAnyWriteEndpoint 시나리오의 결과와 예외를 검증한다.

본문에서 호출하는 주요 처리: filter.doFilter, request, reached.set, assertFalse, reached.get, assertEquals, response.getStatus, assertTrue 등. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.

- 입력: 없음
- 반환: 없음
- 명시 예외: Exception
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_security_MenuReviewSecurityTests.html#org_zerock_security_MenuReviewSecurityTests_anonymousCannotReachAnyWriteEndpoint__)

## org.zerock.security.MenuReviewSecurityTests.authenticatedWriteRequiresCsrf()

authenticatedWriteRequiresCsrf 시나리오의 결과와 예외를 검증한다.

본문에서 호출하는 주요 처리: filter.doFilter, request, reached.set, assertFalse, reached.get, assertEquals, response.getStatus, response.getRedirectedUrl 등. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.

- 입력: 없음
- 반환: 없음
- 명시 예외: Exception
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_security_MenuReviewSecurityTests.html#org_zerock_security_MenuReviewSecurityTests_authenticatedWriteRequiresCsrf__)

## org.zerock.security.MenuReviewSecurityTests.adminRoutesRejectAnonymousAndRegularMembers()

adminRoutesRejectAnonymousAndRegularMembers 시나리오의 결과와 예외를 검증한다.

본문에서 호출하는 주요 처리: request, request.setMethod, filter.doFilter, reached.set, assertFalse, reached.get, assertEquals, response.getStatus 등. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.

- 입력: 없음
- 반환: 없음
- 명시 예외: Exception
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_security_MenuReviewSecurityTests.html#org_zerock_security_MenuReviewSecurityTests_adminRoutesRejectAnonymousAndRegularMembers__)

## org.zerock.security.MenuReviewSecurityTests.anonymousCanReadBothReviewSystems()

anonymousCanReadBothReviewSystems 시나리오의 결과와 예외를 검증한다.

본문에서 호출하는 주요 처리: request, request.setMethod, filter.doFilter, reached.set, assertTrue, reached.get. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.

- 입력: 없음
- 반환: 없음
- 명시 예외: Exception
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_security_MenuReviewSecurityTests.html#org_zerock_security_MenuReviewSecurityTests_anonymousCanReadBothReviewSystems__)

## org.zerock.security.MenuReviewSecurityTests.adminRoutesAllowAdminAndStillRequireCsrfForWrites()

adminRoutesAllowAdminAndStillRequireCsrfForWrites 시나리오의 결과와 예외를 검증한다.

본문에서 호출하는 주요 처리: request, request.setMethod, request.getSession().setAttribute, request.getSession, AuthorityUtils.createAuthorityList, filter.doFilter, reached.set, assertEquals 등. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.

- 입력: 없음
- 반환: 없음
- 명시 예외: Exception
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_security_MenuReviewSecurityTests.html#org_zerock_security_MenuReviewSecurityTests_adminRoutesAllowAdminAndStillRequireCsrfForWrites__)

## org.zerock.service.BookmarkBrowserIT.categoryHeartsAndReadOnlyHomeStateWorkInRealBrowser()

categoryHeartsAndReadOnlyHomeStateWorkInRealBrowser 시나리오의 결과와 예외를 검증한다.

본문에서 호출하는 주요 처리: Assume.assumeTrue, Boolean.getBoolean, MenuReviewOracleIT.connect, fixture.fixture, UUID.randomUUID().toString, UUID.randomUUID, Arrays.asList, MenuReviewOracleIT.jdbc.update 등. 조건 분기 5개가 있으며 분기별 반환식과 예외는 메서드 상세 및 구현 소스를 참조한다. JdbcTemplate을 통해 SQL을 직접 실행한다. MyBatis Mapper를 거치지 않는다. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.

- 입력: 없음
- 반환: 없음
- 명시 예외: Exception
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_BookmarkBrowserIT.html#org_zerock_service_BookmarkBrowserIT_categoryHeartsAndReadOnlyHomeStateWorkInRealBrowser__)

## org.zerock.service.BookmarkOracleIT.connect()

BookmarkOracleIT: connect에서 테스트 실행에 필요한 상태와 의존 객체를 준비한다.

본문에서 호출하는 주요 처리: Assume.assumeTrue, Boolean.getBoolean, MenuReviewOracleIT.connect, factory.setDataSource, config.addMapper, factory.setConfiguration, factory.getObject, session.getMapper. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.

- 입력: 없음
- 반환: 없음
- 명시 예외: Exception
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_BookmarkOracleIT.html#org_zerock_service_BookmarkOracleIT_connect__)

## org.zerock.service.BookmarkOracleIT.setup()

BookmarkOracleIT: setup에서 테스트 실행에 필요한 상태와 의존 객체를 준비한다.

본문에서 호출하는 주요 처리: fixture.fixture, transactional. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.

- 입력: 없음
- 반환: 없음
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_BookmarkOracleIT.html#org_zerock_service_BookmarkOracleIT_setup__)

## org.zerock.service.BookmarkOracleIT.transactional(BookmarkMapper)

BookmarkOracleIT: transactional에서 선언된 입력에 대한 처리 절차를 수행한다.

본문에서 호출하는 주요 처리: proxy.addAdvice, proxy.getProxy. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.

- 입력: delegate (BookmarkMapper): BookmarkMapper 처리 의존 객체
- 반환: BookmarkService 형태의 테스트 보조 결과. 분기별 반환식은 구현 소스를 참조한다.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_BookmarkOracleIT.html#org_zerock_service_BookmarkOracleIT_transactional_BookmarkMapper_)

## org.zerock.service.BookmarkOracleIT.cleanup()

BookmarkOracleIT: cleanup에서 테스트 실행 후 상태 또는 자원을 정리한다.

본문에서 호출하는 주요 처리: MenuReviewOracleIT.jdbc.update, Arrays.asList, fixture.cleanup. 조건 분기 3개가 있으며 분기별 반환식과 예외는 메서드 상세 및 구현 소스를 참조한다. JdbcTemplate을 통해 SQL을 직접 실행한다. MyBatis Mapper를 거치지 않는다. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.

- 입력: 없음
- 반환: 없음
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_BookmarkOracleIT.html#org_zerock_service_BookmarkOracleIT_cleanup__)

## org.zerock.service.BookmarkOracleIT.storedCount()

BookmarkOracleIT: storedCount에서 선언된 입력에 대한 처리 절차를 수행한다.

본문에서 호출하는 주요 처리: MenuReviewOracleIT.jdbc.queryForObject. JdbcTemplate을 통해 SQL을 직접 실행한다. MyBatis Mapper를 거치지 않는다. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.

- 입력: 없음
- 반환: int 형태의 테스트 보조 결과. 분기별 반환식은 구현 소스를 참조한다.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_BookmarkOracleIT.html#org_zerock_service_BookmarkOracleIT_storedCount__)

## org.zerock.service.BookmarkOracleIT.addRemoveAndRepeatedRequestsKeepAuthoritativeCount()

addRemoveAndRepeatedRequestsKeepAuthoritativeCount 시나리오의 결과와 예외를 검증한다.

본문에서 호출하는 주요 처리: MenuReviewOracleIT.jdbc.update, assertEquals, service.add(fixture.menuId).getBookmarkCnt, service.add, storedCount, service.getMyBookmarks().size, service.getMyBookmarks, assertFalse 등. JdbcTemplate을 통해 SQL을 직접 실행한다. MyBatis Mapper를 거치지 않는다. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.

- 입력: 없음
- 반환: 없음
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_BookmarkOracleIT.html#org_zerock_service_BookmarkOracleIT_addRemoveAndRepeatedRequestsKeepAuthoritativeCount__)

## org.zerock.service.BookmarkOracleIT.usersAreIndependentAndCategoryLoadsBothStateAndCount()

usersAreIndependentAndCategoryLoadsBothStateAndCount 시나리오의 결과와 예외를 검증한다.

본문에서 호출하는 주요 처리: service.add, fixture.login, assertFalse, service.getStatus(fixture.menuId).isBookmarked, service.getStatus, assertEquals, service.getStatus(fixture.menuId).getBookmarkCnt, service.remove(fixture.menuId).getBookmarkCnt 등. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.

- 입력: 없음
- 반환: 없음
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_BookmarkOracleIT.html#org_zerock_service_BookmarkOracleIT_usersAreIndependentAndCategoryLoadsBothStateAndCount__)

## org.zerock.service.BookmarkOracleIT.missingMenuAndAnonymousWritesAreBlocked()

missingMenuAndAnonymousWritesAreBlocked 시나리오의 결과와 예외를 검증한다.

본문에서 호출하는 주요 처리: fixture.expect, service.add, service.remove, SecurityContextHolder.clearContext, assertEquals, storedCount. 현재 스레드의 Spring Security 인증 컨텍스트를 사용한다. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.

- 입력: 없음
- 반환: 없음
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_BookmarkOracleIT.html#org_zerock_service_BookmarkOracleIT_missingMenuAndAnonymousWritesAreBlocked__)

## org.zerock.service.BookmarkOracleIT.uniqueConstraintStopsOutOfServiceDuplicate()

uniqueConstraintStopsOutOfServiceDuplicate 시나리오의 결과와 예외를 검증한다.

본문에서 호출하는 주요 처리: service.add, MenuReviewOracleIT.jdbc.update, fail, assertEquals, storedCount, mapper.countByMenu. JdbcTemplate을 통해 SQL을 직접 실행한다. MyBatis Mapper를 거치지 않는다. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.

- 입력: 없음
- 반환: 없음
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_BookmarkOracleIT.html#org_zerock_service_BookmarkOracleIT_uniqueConstraintStopsOutOfServiceDuplicate__)

## org.zerock.service.BookmarkOracleIT.countFailureRollsBackInsertAndDelete()

countFailureRollsBackInsertAndDelete 시나리오의 결과와 예외를 검증한다.

본문에서 호출하는 주요 처리: Proxy.newProxyInstance, getClass().getClassLoader, getClass, m.getName().equals, m.getName, m.invoke, e.getCause, transactional(failing).add 등. 조건 분기 1개가 있으며 분기별 반환식과 예외는 메서드 상세 및 구현 소스를 참조한다. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.

- 입력: 없음
- 반환: 없음
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_BookmarkOracleIT.html#org_zerock_service_BookmarkOracleIT_countFailureRollsBackInsertAndDelete__)

## org.zerock.service.BookmarkOracleIT.bookmarkDoesNotChangeFoodReviewsAndDietReadsTheSameState()

bookmarkDoesNotChangeFoodReviewsAndDietReadsTheSameState 시나리오의 결과와 예외를 검증한다.

본문에서 호출하는 주요 처리: fixture.service.register, service.add, assertEquals, fixture.storedAverage, fixture.service.getSummary(fixture.menuId).getReviewCount, fixture.service.getSummary, MenuReviewOracleIT.jdbc.queryForObject, MenuReviewOracleIT.jdbc.update 등. JdbcTemplate을 통해 SQL을 직접 실행한다. MyBatis Mapper를 거치지 않는다. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.

- 입력: 없음
- 반환: 없음
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_BookmarkOracleIT.html#org_zerock_service_BookmarkOracleIT_bookmarkDoesNotChangeFoodReviewsAndDietReadsTheSameState__)

## org.zerock.service.BookmarkOracleIT.simultaneous(String,String,boolean)

BookmarkOracleIT: simultaneous에서 선언된 입력에 대한 처리 절차를 수행한다.

본문에서 호출하는 주요 처리: Executors.newFixedThreadPool, futures.add, pool.submit, fixture.login, ready.countDown, assertTrue, go.await, service.remove 등. 조건 분기 1개가 있으며 분기별 반환식과 예외는 메서드 상세 및 구현 소스를 참조한다. 현재 스레드의 Spring Security 인증 컨텍스트를 사용한다. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.

- 입력: first (String): first 테스트 상태 또는 검증 입력(String); second (String): second 테스트 상태 또는 검증 입력(String); removeFirst (boolean): removeFirst 테스트 상태 또는 검증 입력(boolean)
- 반환: 없음
- 명시 예외: Exception
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_BookmarkOracleIT.html#org_zerock_service_BookmarkOracleIT_simultaneous_String_String_boolean_)

## org.zerock.service.BookmarkOracleIT.concurrentDuplicateHasExactlyOneRow()

concurrentDuplicateHasExactlyOneRow 시나리오의 결과와 예외를 검증한다.

본문에서 호출하는 주요 처리: simultaneous, assertEquals, storedCount. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.

- 입력: 없음
- 반환: 없음
- 명시 예외: Exception
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_BookmarkOracleIT.html#org_zerock_service_BookmarkOracleIT_concurrentDuplicateHasExactlyOneRow__)

## org.zerock.service.BookmarkOracleIT.concurrentDifferentUsersAndMixedMutationsKeepCount()

concurrentDifferentUsersAndMixedMutationsKeepCount 시나리오의 결과와 예외를 검증한다.

본문에서 호출하는 주요 처리: simultaneous, assertEquals, storedCount, fixture.login, service.remove. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.

- 입력: 없음
- 반환: 없음
- 명시 예외: Exception
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_BookmarkOracleIT.html#org_zerock_service_BookmarkOracleIT_concurrentDifferentUsersAndMixedMutationsKeepCount__)

## org.zerock.service.BookmarkServiceTest.setup()

BookmarkServiceTest: setup에서 테스트 실행에 필요한 상태와 의존 객체를 준비한다.

본문에서 호출하는 주요 처리: SecurityContextHolder.getContext().setAuthentication, SecurityContextHolder.getContext, Collections.emptyList, menu.setMenuId, menus.rows.add, Proxy.newProxyInstance, getClass().getClassLoader, getClass 등. 현재 스레드의 Spring Security 인증 컨텍스트를 사용한다. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.

- 입력: 없음
- 반환: 없음
- 명시 예외: AssertionError
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_BookmarkServiceTest.html#org_zerock_service_BookmarkServiceTest_setup__)

## org.zerock.service.BookmarkServiceTest.clear()

BookmarkServiceTest: clear에서 테스트 실행 후 상태 또는 자원을 정리한다.

본문에서 호출하는 주요 처리: SecurityContextHolder.clearContext. 현재 스레드의 Spring Security 인증 컨텍스트를 사용한다. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.

- 입력: 없음
- 반환: 없음
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_BookmarkServiceTest.html#org_zerock_service_BookmarkServiceTest_clear__)

## org.zerock.service.BookmarkServiceTest.expect(HttpStatus,Runnable)

BookmarkServiceTest: expect에서 선언된 입력에 대한 처리 절차를 수행한다.

본문에서 호출하는 주요 처리: action.run, fail, assertEquals, e.getStatus. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.

- 입력: status (HttpStatus): 응답 HTTP 상태; action (Runnable): action 테스트 상태 또는 검증 입력(Runnable)
- 반환: 없음
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_BookmarkServiceTest.html#org_zerock_service_BookmarkServiceTest_expect_HttpStatus_Runnable_)

## org.zerock.service.BookmarkServiceTest.writesAndPrivateListRequireAuthentication()

writesAndPrivateListRequireAuthentication 시나리오의 결과와 예외를 검증한다.

본문에서 호출하는 주요 처리: SecurityContextHolder.clearContext, expect, service.add, service.remove, service.getMyBookmarks, assertTrue, calls.isEmpty, assertFalse 등. 현재 스레드의 Spring Security 인증 컨텍스트를 사용한다. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.

- 입력: 없음
- 반환: 없음
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_BookmarkServiceTest.html#org_zerock_service_BookmarkServiceTest_writesAndPrivateListRequireAuthentication__)

## org.zerock.service.BookmarkServiceTest.repeatedAddIsIdempotentAndUsesAuthenticatedUser()

repeatedAddIsIdempotentAndUsesAuthenticatedUser 시나리오의 결과와 예외를 검증한다.

본문에서 호출하는 주요 처리: service.add, assertTrue, first.isBookmarked, assertEquals, first.getBookmarkCnt, inserted.getUserid, Collections.frequency, calls.get 등. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.

- 입력: 없음
- 반환: 없음
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_BookmarkServiceTest.html#org_zerock_service_BookmarkServiceTest_repeatedAddIsIdempotentAndUsesAuthenticatedUser__)

## org.zerock.service.BookmarkServiceTest.removalCannotDeleteAnotherUserAndNeverMakesCountNegative()

removalCannotDeleteAnotherUserAndNeverMakesCountNegative 시나리오의 결과와 예외를 검증한다.

본문에서 호출하는 주요 처리: service.remove, assertFalse, state.isBookmarked, assertEquals, state.getBookmarkCnt, service.remove(1L).getBookmarkCnt. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.

- 입력: 없음
- 반환: 없음
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_BookmarkServiceTest.html#org_zerock_service_BookmarkServiceTest_removalCannotDeleteAnotherUserAndNeverMakesCountNegative__)

## org.zerock.service.BookmarkServiceTest.invalidAndMissingMenusReturn404BeforeWriting()

invalidAndMissingMenusReturn404BeforeWriting 시나리오의 결과와 예외를 검증한다.

본문에서 호출하는 주요 처리: expect, service.add, assertTrue, calls.isEmpty, service.remove, assertFalse, calls.contains, service.getStatus. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.

- 입력: 없음
- 반환: 없음
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_BookmarkServiceTest.html#org_zerock_service_BookmarkServiceTest_invalidAndMissingMenusReturn404BeforeWriting__)

## org.zerock.service.BookmarkServiceTest.readsReturnActualCountAndUserList()

readsReturnActualCountAndUserList 시나리오의 결과와 예외를 검증한다.

본문에서 호출하는 주요 처리: assertEquals, service.getStatus(1L).getBookmarkCnt, service.getStatus, assertTrue, service.getStatus(1L).isBookmarked, service.getMyBookmarks().isEmpty, service.getMyBookmarks. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.

- 입력: 없음
- 반환: 없음
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_BookmarkServiceTest.html#org_zerock_service_BookmarkServiceTest_readsReturnActualCountAndUserList__)

## org.zerock.service.DailyReviewBrowserIT.realBrowserCrudHoverKeyboardTouchAndIsolation()

realBrowserCrudHoverKeyboardTouchAndIsolation 시나리오의 결과와 예외를 검증한다.

본문에서 호출하는 주요 처리: Assume.assumeTrue, Boolean.getBoolean, MenuReviewOracleIT.connect, fixture.fixture, UUID.randomUUID().toString, UUID.randomUUID, Arrays.asList, MenuReviewOracleIT.jdbc.update 등. 조건 분기 2개가 있으며 분기별 반환식과 예외는 메서드 상세 및 구현 소스를 참조한다. JdbcTemplate을 통해 SQL을 직접 실행한다. MyBatis Mapper를 거치지 않는다. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.

- 입력: 없음
- 반환: 없음
- 명시 예외: Exception
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_DailyReviewBrowserIT.html#org_zerock_service_DailyReviewBrowserIT_realBrowserCrudHoverKeyboardTouchAndIsolation__)

## org.zerock.service.DailyReviewOracleIT.connect()

DailyReviewOracleIT: connect에서 테스트 실행에 필요한 상태와 의존 객체를 준비한다.

본문에서 호출하는 주요 처리: Assume.assumeTrue, Boolean.getBoolean, MenuReviewOracleIT.connect, factory.setDataSource, config.addMapper, factory.setConfiguration, factory.getObject. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.

- 입력: 없음
- 반환: 없음
- 명시 예외: Exception
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_DailyReviewOracleIT.html#org_zerock_service_DailyReviewOracleIT_connect__)

## org.zerock.service.DailyReviewOracleIT.setup()

DailyReviewOracleIT: setup에서 테스트 실행에 필요한 상태와 의존 객체를 준비한다.

본문에서 호출하는 주요 처리: fixture.fixture, Arrays.asList, MenuReviewOracleIT.jdbc.update, proxy.addAdvice, proxy.getProxy, service.getPage(1, "[비공개 테스트 값]").getSummary().getReviewCount, service.getPage(1, "[비공개 테스트 값]").getSummary, service.getPage. JdbcTemplate을 통해 SQL을 직접 실행한다. MyBatis Mapper를 거치지 않는다. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.

- 입력: 없음
- 반환: 없음
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_DailyReviewOracleIT.html#org_zerock_service_DailyReviewOracleIT_setup__)

## org.zerock.service.DailyReviewOracleIT.cleanup()

DailyReviewOracleIT: cleanup에서 테스트 실행 후 상태 또는 자원을 정리한다.

본문에서 호출하는 주요 처리: users.add, MenuReviewOracleIT.jdbc.update, fixture.cleanup. 조건 분기 2개가 있으며 분기별 반환식과 예외는 메서드 상세 및 구현 소스를 참조한다. JdbcTemplate을 통해 SQL을 직접 실행한다. MyBatis Mapper를 거치지 않는다. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.

- 입력: 없음
- 반환: 없음
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_DailyReviewOracleIT.html#org_zerock_service_DailyReviewOracleIT_cleanup__)

## org.zerock.service.DailyReviewOracleIT.ownId()

DailyReviewOracleIT: ownId에서 선언된 입력에 대한 처리 절차를 수행한다.

본문에서 호출하는 주요 처리: service.getPage(1, "[비공개 테스트 값]").getOwnReview().getDailyReviewId, service.getPage(1, "[비공개 테스트 값]").getOwnReview, service.getPage. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.

- 입력: 없음
- 반환: Long 형태의 테스트 보조 결과. 분기별 반환식은 구현 소스를 참조한다.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_DailyReviewOracleIT.html#org_zerock_service_DailyReviewOracleIT_ownId__)

## org.zerock.service.DailyReviewOracleIT.expect(HttpStatus,Runnable)

DailyReviewOracleIT: expect에서 선언된 입력에 대한 처리 절차를 수행한다.

본문에서 호출하는 주요 처리: fixture.expect. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.

- 입력: status (HttpStatus): 응답 HTTP 상태; action (Runnable): action 테스트 상태 또는 검증 입력(Runnable)
- 반환: 없음
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_DailyReviewOracleIT.html#org_zerock_service_DailyReviewOracleIT_expect_HttpStatus_Runnable_)

## org.zerock.service.DailyReviewOracleIT.breakfastAndLunchHaveIndependentDailyLimits()

breakfastAndLunchHaveIndependentDailyLimits 시나리오의 결과와 예외를 검증한다.

본문에서 호출하는 주요 처리: service.register, assertEquals, service.getPage(1, "[비공개 테스트 값]").getOwnReview().getReviewText, service.getPage(1, "[비공개 테스트 값]").getOwnReview, service.getPage, service.getPage(1, "[비공개 테스트 값]").getOwnReview().getReviewText, service.getPage(1, "[비공개 테스트 값]").getOwnReview, expect. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.

- 입력: 없음
- 반환: 없음
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_DailyReviewOracleIT.html#org_zerock_service_DailyReviewOracleIT_breakfastAndLunchHaveIndependentDailyLimits__)

## org.zerock.service.DailyReviewOracleIT.wholeMealAndFoodReviewsNeverAffectEachOther()

wholeMealAndFoodReviewsNeverAffectEachOther 시나리오의 결과와 예외를 검증한다.

본문에서 호출하는 주요 처리: service.register, ownId, assertEquals, fixture.storedAverage, service.getPage(1, "[비공개 테스트 값]").getSummary, service.getPage, before.getReviewCount, fixture.service.register 등. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.

- 입력: 없음
- 반환: 없음
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_DailyReviewOracleIT.html#org_zerock_service_DailyReviewOracleIT_wholeMealAndFoodReviewsNeverAffectEachOther__)

## org.zerock.service.DailyReviewOracleIT.ownershipOldDatesAndTodayFilteringAreEnforced()

ownershipOldDatesAndTodayFilteringAreEnforced 시나리오의 결과와 예외를 검증한다.

본문에서 호출하는 주요 처리: service.register, ownId, fixture.login, expect, service.modify, service.remove, MenuReviewOracleIT.jdbc.update, assertFalse 등. JdbcTemplate을 통해 SQL을 직접 실행한다. MyBatis Mapper를 거치지 않는다. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.

- 입력: 없음
- 반환: 없음
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_DailyReviewOracleIT.html#org_zerock_service_DailyReviewOracleIT_ownershipOldDatesAndTodayFilteringAreEnforced__)

## org.zerock.service.DailyReviewOracleIT.databaseConstraintsStopBypassedDuplicateInvalidScoreAndTime()

databaseConstraintsStopBypassedDuplicateInvalidScoreAndTime 시나리오의 결과와 예외를 검증한다.

본문에서 호출하는 주요 처리: service.register, ownId, expect, Arrays.asList, MenuReviewOracleIT.jdbc.update, fail, assertNotNull, mapper.read. JdbcTemplate을 통해 SQL을 직접 실행한다. MyBatis Mapper를 거치지 않는다. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.

- 입력: 없음
- 반환: 없음
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_DailyReviewOracleIT.html#org_zerock_service_DailyReviewOracleIT_databaseConstraintsStopBypassedDuplicateInvalidScoreAndTime__)

## org.zerock.service.DailyReviewOracleIT.unicodeContentAndThousandCharactersRoundTrip()

unicodeContentAndThousandCharactersRoundTrip 시나리오의 결과와 예외를 검증한다.

본문에서 호출하는 주요 처리: String.join, Collections.nCopies, service.register, ownId, assertEquals, mapper.read(id).getReviewText, mapper.read, service.modify 등. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.

- 입력: 없음
- 반환: 없음
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_DailyReviewOracleIT.html#org_zerock_service_DailyReviewOracleIT_unicodeContentAndThousandCharactersRoundTrip__)

## org.zerock.service.DailyReviewOracleIT.midnightGuardRejectsStaleServerDateAtInsert()

midnightGuardRejectsStaleServerDateAtInsert 시나리오의 결과와 예외를 검증한다.

본문에서 호출하는 주요 처리: stale.setUserid, stale.setStarScore, stale.setReviewText, stale.setServeDate, mapper.today().getTime, mapper.today, assertEquals, mapper.insert 등. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.

- 입력: 없음
- 반환: 없음
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_DailyReviewOracleIT.html#org_zerock_service_DailyReviewOracleIT_midnightGuardRejectsStaleServerDateAtInsert__)

## org.zerock.service.DailyReviewOracleIT.transactionRollbackDoesNotLeaveReview()

transactionRollbackDoesNotLeaveReview 시나리오의 결과와 예외를 검증한다.

본문에서 호출하는 주요 처리: transaction.execute, service.register, status.setRollbackOnly, assertNull, service.getPage(1, "[비공개 테스트 값]").getOwnReview, service.getPage. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.

- 입력: 없음
- 반환: 없음
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_DailyReviewOracleIT.html#org_zerock_service_DailyReviewOracleIT_transactionRollbackDoesNotLeaveReview__)

## org.zerock.service.DailyReviewOracleIT.pagingReturnsTenNewestAndOwnReviewOnLaterPages()

pagingReturnsTenNewestAndOwnReviewOnLaterPages 시나리오의 결과와 예외를 검증한다.

본문에서 호출하는 주요 처리: service.register, ownId, UUID.randomUUID().toString().replace("[비공개 테스트 값]", "[비공개 테스트 값]").substring, UUID.randomUUID().toString().replace, UUID.randomUUID().toString, UUID.randomUUID, extraUsers.add, MenuReviewOracleIT.jdbc.update 등. JdbcTemplate을 통해 SQL을 직접 실행한다. MyBatis Mapper를 거치지 않는다. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.

- 입력: 없음
- 반환: 없음
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_DailyReviewOracleIT.html#org_zerock_service_DailyReviewOracleIT_pagingReturnsTenNewestAndOwnReviewOnLaterPages__)

## org.zerock.service.DailyReviewOracleIT.simultaneousRegistrationsHaveOneWinner()

simultaneousRegistrationsHaveOneWinner 시나리오의 결과와 예외를 검증한다.

본문에서 호출하는 주요 처리: Executors.newFixedThreadPool, results.add, pool.submit, fixture.login, ready.countDown, go.await, service.register, e.getStatus().value 등. 현재 스레드의 Spring Security 인증 컨텍스트를 사용한다. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.

- 입력: 없음
- 반환: 없음
- 명시 예외: Exception
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_DailyReviewOracleIT.html#org_zerock_service_DailyReviewOracleIT_simultaneousRegistrationsHaveOneWinner__)

## org.zerock.service.DailyReviewServiceTest.setup()

DailyReviewServiceTest: setup에서 테스트 실행에 필요한 상태와 의존 객체를 준비한다.

본문에서 호출하는 주요 처리: login, existing.setDailyReviewId, existing.setUserid, existing.setServeDate, existing.setEditable, Proxy.newProxyInstance, getClass().getClassLoader, getClass 등. 조건 분기 1개가 있으며 분기별 반환식과 예외는 메서드 상세 및 구현 소스를 참조한다. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.

- 입력: 없음
- 반환: 없음
- 명시 예외: DuplicateKeyException, AssertionError
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_DailyReviewServiceTest.html#org_zerock_service_DailyReviewServiceTest_setup__)

## org.zerock.service.DailyReviewServiceTest.administratorCanRemoveAnotherUsersReviewButCannotEditIt()

administratorCanRemoveAnotherUsersReviewButCannotEditIt 시나리오의 결과와 예외를 검증한다.

본문에서 호출하는 주요 처리: SecurityContextHolder.getContext().setAuthentication, SecurityContextHolder.getContext, org.springframework.security.core.authority.AuthorityUtils.createAuthorityList, expect, service.modify, existing.setEditable, service.remove, assertTrue 등. 현재 스레드의 Spring Security 인증 컨텍스트를 사용한다. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.

- 입력: 없음
- 반환: 없음
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_DailyReviewServiceTest.html#org_zerock_service_DailyReviewServiceTest_administratorCanRemoveAnotherUsersReviewButCannotEditIt__)

## org.zerock.service.DailyReviewServiceTest.clear()

DailyReviewServiceTest: clear에서 테스트 실행 후 상태 또는 자원을 정리한다.

본문에서 호출하는 주요 처리: SecurityContextHolder.clearContext. 현재 스레드의 Spring Security 인증 컨텍스트를 사용한다. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.

- 입력: 없음
- 반환: 없음
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_DailyReviewServiceTest.html#org_zerock_service_DailyReviewServiceTest_clear__)

## org.zerock.service.DailyReviewServiceTest.login(String)

DailyReviewServiceTest: login에서 선언된 입력에 대한 처리 절차를 수행한다.

본문에서 호출하는 주요 처리: SecurityContextHolder.getContext().setAuthentication, SecurityContextHolder.getContext, Collections.emptyList. 현재 스레드의 Spring Security 인증 컨텍스트를 사용한다. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.

- 입력: user (String): user 테스트 상태 또는 검증 입력(String)
- 반환: 없음
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_DailyReviewServiceTest.html#org_zerock_service_DailyReviewServiceTest_login_String_)

## org.zerock.service.DailyReviewServiceTest.expect(HttpStatus,Runnable)

DailyReviewServiceTest: expect에서 선언된 입력에 대한 처리 절차를 수행한다.

본문에서 호출하는 주요 처리: action.run, fail, assertEquals, e.getStatus. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.

- 입력: status (HttpStatus): 응답 HTTP 상태; action (Runnable): action 테스트 상태 또는 검증 입력(Runnable)
- 반환: 없음
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_DailyReviewServiceTest.html#org_zerock_service_DailyReviewServiceTest_expect_HttpStatus_Runnable_)

## org.zerock.service.DailyReviewServiceTest.recordsSelectedMealAndRejectsUnknownMeal()

recordsSelectedMealAndRejectsUnknownMeal 시나리오의 결과와 예외를 검증한다.

본문에서 호출하는 주요 처리: service.register, assertEquals, inserted.getMealTime, expect. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.

- 입력: 없음
- 반환: 없음
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_DailyReviewServiceTest.html#org_zerock_service_DailyReviewServiceTest_recordsSelectedMealAndRejectsUnknownMeal__)

## org.zerock.service.DailyReviewServiceTest.anonymousCanReadButCannotWrite()

anonymousCanReadButCannotWrite 시나리오의 결과와 예외를 검증한다.

본문에서 호출하는 주요 처리: SecurityContextHolder.clearContext, expect, service.register, service.modify, service.remove, assertTrue, calls.isEmpty, service.getPage 등. 현재 스레드의 Spring Security 인증 컨텍스트를 사용한다. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.

- 입력: 없음
- 반환: 없음
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_DailyReviewServiceTest.html#org_zerock_service_DailyReviewServiceTest_anonymousCanReadButCannotWrite__)

## org.zerock.service.DailyReviewServiceTest.validatesScoreAndUnicodeTextBeforeDatabaseAccess()

validatesScoreAndUnicodeTextBeforeDatabaseAccess 시나리오의 결과와 예외를 검증한다.

본문에서 호출하는 주요 처리: expect, service.register, String.join, Collections.nCopies, assertTrue, calls.isEmpty. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.

- 입력: 없음
- 반환: 없음
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_DailyReviewServiceTest.html#org_zerock_service_DailyReviewServiceTest_validatesScoreAndUnicodeTextBeforeDatabaseAccess__)

## org.zerock.service.DailyReviewServiceTest.identityAndDateComeFromServerAndThousandKoreanCharactersAreAllowed()

identityAndDateComeFromServerAndThousandKoreanCharactersAreAllowed 시나리오의 결과와 예외를 검증한다.

본문에서 호출하는 주요 처리: String.join, Collections.nCopies, service.register, assertEquals, inserted.getUserid, inserted.getServeDate, inserted.getReviewText, Arrays.asList. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.

- 입력: 없음
- 반환: 없음
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_DailyReviewServiceTest.html#org_zerock_service_DailyReviewServiceTest_identityAndDateComeFromServerAndThousandKoreanCharactersAreAllowed__)

## org.zerock.service.DailyReviewServiceTest.serviceAndDatabaseBothRejectDuplicate()

serviceAndDatabaseBothRejectDuplicate 시나리오의 결과와 예외를 검증한다.

본문에서 호출하는 주요 처리: expect, service.register, assertFalse, calls.contains. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.

- 입력: 없음
- 반환: 없음
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_DailyReviewServiceTest.html#org_zerock_service_DailyReviewServiceTest_serviceAndDatabaseBothRejectDuplicate__)

## org.zerock.service.DailyReviewServiceTest.foreignAndMissingReviewsAreProtected()

foreignAndMissingReviewsAreProtected 시나리오의 결과와 예외를 검증한다.

본문에서 호출하는 주요 처리: login, expect, service.modify, service.remove, assertFalse, calls.contains. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.

- 입력: 없음
- 반환: 없음
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_DailyReviewServiceTest.html#org_zerock_service_DailyReviewServiceTest_foreignAndMissingReviewsAreProtected__)

## org.zerock.service.DailyReviewServiceTest.oldReviewCanOnlyBeDeletedAndDayIsRecheckedDuringWrite()

oldReviewCanOnlyBeDeletedAndDayIsRecheckedDuringWrite 시나리오의 결과와 예외를 검증한다.

본문에서 호출하는 주요 처리: existing.setEditable, expect, service.modify, service.remove, assertTrue, calls.contains, service.register. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.

- 입력: 없음
- 반환: 없음
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_DailyReviewServiceTest.html#org_zerock_service_DailyReviewServiceTest_oldReviewCanOnlyBeDeletedAndDayIsRecheckedDuringWrite__)

## org.zerock.service.DailyReviewServiceTest.pagingUsesOneCapturedDayAndOwnReviewIsFetchedOnEveryPage()

pagingUsesOneCapturedDayAndOwnReviewIsFetchedOnEveryPage 시나리오의 결과와 예외를 검증한다.

본문에서 호출하는 주요 처리: service.getPage, assertEquals, page.getPage, assertSame, page.getOwnReview, Collections.frequency, assertTrue, service.getPage(-1, "[비공개 테스트 값]").getPage. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.

- 입력: 없음
- 반환: 없음
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_DailyReviewServiceTest.html#org_zerock_service_DailyReviewServiceTest_pagingUsesOneCapturedDayAndOwnReviewIsFetchedOnEveryPage__)

## org.zerock.service.MenuReviewHttpIT.connect()

MenuReviewHttpIT: connect에서 테스트 실행에 필요한 상태와 의존 객체를 준비한다.

본문에서 호출하는 주요 처리: Assume.assumeTrue, Boolean.getBoolean, MenuReviewOracleIT.connect. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.

- 입력: 없음
- 반환: 없음
- 명시 예외: Exception
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_MenuReviewHttpIT.html#org_zerock_service_MenuReviewHttpIT_connect__)

## org.zerock.service.MenuReviewHttpIT.setup()

MenuReviewHttpIT: setup에서 테스트 실행에 필요한 상태와 의존 객체를 준비한다.

본문에서 호출하는 주요 처리: fixture.fixture, UUID.randomUUID().toString, UUID.randomUUID, Arrays.asList, MenuReviewOracleIT.jdbc.update. JdbcTemplate을 통해 SQL을 직접 실행한다. MyBatis Mapper를 거치지 않는다. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.

- 입력: 없음
- 반환: 없음
- 명시 예외: Exception
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_MenuReviewHttpIT.html#org_zerock_service_MenuReviewHttpIT_setup__)

## org.zerock.service.MenuReviewHttpIT.cleanup()

MenuReviewHttpIT: cleanup에서 테스트 실행 후 상태 또는 자원을 정리한다.

본문에서 호출하는 주요 처리: Arrays.asList, client.post, params, token, client.get, fixture.cleanup. 조건 분기 2개가 있으며 분기별 반환식과 예외는 메서드 상세 및 구현 소스를 참조한다. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.

- 입력: 없음
- 반환: 없음
- 명시 예외: Exception
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_MenuReviewHttpIT.html#org_zerock_service_MenuReviewHttpIT_cleanup__)

## org.zerock.service.MenuReviewHttpIT.login(Client,String)

MenuReviewHttpIT: login에서 선언된 입력에 대한 처리 절차를 수행한다.

본문에서 호출하는 주요 처리: token, client.get, client.post, params, assertEquals, assertFalse, response.location.contains, assertTrue 등. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.

- 입력: client (Client): client 테스트 상태 또는 검증 입력(Client); user (String): user 테스트 상태 또는 검증 입력(String)
- 반환: 없음
- 명시 예외: Exception
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_MenuReviewHttpIT.html#org_zerock_service_MenuReviewHttpIT_login_Client_String_)

## org.zerock.service.MenuReviewHttpIT.params(String...)

MenuReviewHttpIT: params에서 선언된 입력에 대한 처리 절차를 수행한다.

본문에서 호출하는 주요 처리: result.put. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.

- 입력: pairs (String...): pairs 테스트 상태 또는 검증 입력(String...)
- 반환: Map<String,String> 형태의 테스트 보조 결과. 분기별 반환식은 구현 소스를 참조한다.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_MenuReviewHttpIT.html#org_zerock_service_MenuReviewHttpIT_params_String____)

## org.zerock.service.MenuReviewHttpIT.token(String)

MenuReviewHttpIT: token에서 선언된 입력에 대한 처리 절차를 수행한다.

본문에서 호출하는 주요 처리: Pattern.compile("[비공개 테스트 값]").matcher, Pattern.compile, assertTrue, m.find, m.group. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.

- 입력: html (String): html 테스트 상태 또는 검증 입력(String)
- 반환: String 형태의 테스트 보조 결과. 분기별 반환식은 구현 소스를 참조한다.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_MenuReviewHttpIT.html#org_zerock_service_MenuReviewHttpIT_token_String_)

## org.zerock.service.MenuReviewHttpIT.post(Client,String,String...)

MenuReviewHttpIT: post에서 선언된 입력에 대한 처리 절차를 수행한다.

본문에서 호출하는 주요 처리: params, form.put, token, client.get, client.post. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.

- 입력: client (Client): client 테스트 상태 또는 검증 입력(Client); url (String): url 테스트 상태 또는 검증 입력(String); fields (String...): fields 테스트 상태 또는 검증 입력(String...)
- 반환: Response 형태의 테스트 보조 결과. 분기별 반환식은 구현 소스를 참조한다.
- 명시 예외: Exception
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_MenuReviewHttpIT.html#org_zerock_service_MenuReviewHttpIT_post_Client_String_String____)

## org.zerock.service.MenuReviewHttpIT.redirected(Response)

MenuReviewHttpIT: redirected에서 선언된 입력에 대한 처리 절차를 수행한다.

본문에서 호출하는 주요 처리: assertEquals, assertTrue, result.location.endsWith. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.

- 입력: result (Response): result 테스트 상태 또는 검증 입력(Response)
- 반환: 없음
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_MenuReviewHttpIT.html#org_zerock_service_MenuReviewHttpIT_redirected_Response_)

## org.zerock.service.MenuReviewHttpIT.anonymousReadAndSecurityFiltersPreserveExistingPages()

anonymousReadAndSecurityFiltersPreserveExistingPages 시나리오의 결과와 예외를 검증한다.

본문에서 호출하는 주요 처리: alice.get, assertEquals, assertTrue, popup.body.contains, assertFalse, alice.post, params, missingCsrf.location.endsWith 등. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.

- 입력: 없음
- 반환: 없음
- 명시 예외: Exception
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_MenuReviewHttpIT.html#org_zerock_service_MenuReviewHttpIT_anonymousReadAndSecurityFiltersPreserveExistingPages__)

## org.zerock.service.MenuReviewHttpIT.loginCrudPrgXssAndParentSummaryUseCommittedValues()

loginCrudPrgXssAndParentSummaryUseCommittedValues 시나리오의 결과와 예외를 검증한다.

본문에서 호출하는 주요 처리: alice.get, assertEquals, assertTrue, loginPrompt.location.endsWith, login, redirected, post, MenuReviewOracleIT.mapper.read(fixture.reviewId()).getUserid 등. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.

- 입력: 없음
- 반환: 없음
- 명시 예외: Exception
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_MenuReviewHttpIT.html#org_zerock_service_MenuReviewHttpIT_loginCrudPrgXssAndParentSummaryUseCommittedValues__)

## org.zerock.service.MenuReviewHttpIT.authenticatedTamperingDuplicatesAndPastDateAreBlocked()

authenticatedTamperingDuplicatesAndPastDateAreBlocked 시나리오의 결과와 예외를 검증한다.

본문에서 호출하는 주요 처리: login, redirected, post, fixture.reviewId, alice.get, assertTrue, duplicate.body.contains, assertFalse 등. JdbcTemplate을 통해 SQL을 직접 실행한다. MyBatis Mapper를 거치지 않는다. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.

- 입력: 없음
- 반환: 없음
- 명시 예외: Exception
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_MenuReviewHttpIT.html#org_zerock_service_MenuReviewHttpIT_authenticatedTamperingDuplicatesAndPastDateAreBlocked__)

## org.zerock.service.MenuReviewHttpIT.Client.get(String)

Client: 단건 정보를 조회한다.

본문에서 호출하는 주요 처리: request. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.

- 입력: path (String): path 테스트 상태 또는 검증 입력(String)
- 반환: Response 형태의 테스트 보조 결과. 분기별 반환식은 구현 소스를 참조한다.
- 명시 예외: Exception
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_MenuReviewHttpIT_Client.html#org_zerock_service_MenuReviewHttpIT_Client_get_String_)

## org.zerock.service.MenuReviewHttpIT.Client.post(String,Map<String,String>)

Client: post에서 선언된 입력에 대한 처리 절차를 수행한다.

본문에서 호출하는 주요 처리: request. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.

- 입력: path (String): path 테스트 상태 또는 검증 입력(String); values (Map<String,String>): values 테스트 상태 또는 검증 입력(Map<String,String>)
- 반환: Response 형태의 테스트 보조 결과. 분기별 반환식은 구현 소스를 참조한다.
- 명시 예외: Exception
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_MenuReviewHttpIT_Client.html#org_zerock_service_MenuReviewHttpIT_Client_post_String_Map_String_String__)

## org.zerock.service.MenuReviewHttpIT.Client.request(String,Map<String,String>)

Client: request에서 선언된 입력에 대한 처리 절차를 수행한다.

본문에서 호출하는 주요 처리: URI.create, uri.toURL().openConnection, uri.toURL, conn.setInstanceFollowRedirects, conn.setConnectTimeout, conn.setReadTimeout, cookies.get(uri, Collections.emptyMap()).entrySet, cookies.get 등. 조건 분기 3개가 있으며 분기별 반환식과 예외는 메서드 상세 및 구현 소스를 참조한다. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.

- 입력: path (String): path 테스트 상태 또는 검증 입력(String); values (Map<String,String>): values 테스트 상태 또는 검증 입력(Map<String,String>)
- 반환: Response 형태의 테스트 보조 결과. 분기별 반환식은 구현 소스를 참조한다.
- 명시 예외: Exception
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_MenuReviewHttpIT_Client.html#org_zerock_service_MenuReviewHttpIT_Client_request_String_Map_String_String__)

## org.zerock.service.MenuReviewOracleIT.connect()

MenuReviewOracleIT: connect에서 테스트 실행에 필요한 상태와 의존 객체를 준비한다.

본문에서 호출하는 주요 처리: Assume.assumeTrue, Boolean.getBoolean, DocumentBuilderFactory.newInstance, f.setFeature, f.newDocumentBuilder().parse, f.newDocumentBuilder, doc.getElementsByTagName, beans.getLength 등. 조건 분기 1개가 있으며 분기별 반환식과 예외는 메서드 상세 및 구현 소스를 참조한다. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.

- 입력: 없음
- 반환: 없음
- 명시 예외: Exception
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_MenuReviewOracleIT.html#org_zerock_service_MenuReviewOracleIT_connect__)

## org.zerock.service.MenuReviewOracleIT.transactional(MenuReviewMapper)

MenuReviewOracleIT: transactional에서 선언된 입력에 대한 처리 절차를 수행한다.

본문에서 호출하는 주요 처리: proxy.addAdvice, proxy.getProxy. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.

- 입력: reviewMapper (MenuReviewMapper): MenuReviewMapper 처리 의존 객체
- 반환: MenuReviewService 형태의 테스트 보조 결과. 분기별 반환식은 구현 소스를 참조한다.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_MenuReviewOracleIT.html#org_zerock_service_MenuReviewOracleIT_transactional_MenuReviewMapper_)

## org.zerock.service.MenuReviewOracleIT.fixture()

MenuReviewOracleIT: fixture에서 테스트 실행에 필요한 상태와 의존 객체를 준비한다.

본문에서 호출하는 주요 처리: UUID.randomUUID().toString().replace("[비공개 테스트 값]", "[비공개 테스트 값]").substring, UUID.randomUUID().toString().replace, UUID.randomUUID().toString, UUID.randomUUID, Arrays.asList, jdbc.update, newMenu, transactional 등. JdbcTemplate을 통해 SQL을 직접 실행한다. MyBatis Mapper를 거치지 않는다. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.

- 입력: 없음
- 반환: 없음
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_MenuReviewOracleIT.html#org_zerock_service_MenuReviewOracleIT_fixture__)

## org.zerock.service.MenuReviewOracleIT.newMenu()

MenuReviewOracleIT: newMenu에서 선언된 입력에 대한 처리 절차를 수행한다.

본문에서 호출하는 주요 처리: jdbc.queryForObject, jdbc.update. JdbcTemplate을 통해 SQL을 직접 실행한다. MyBatis Mapper를 거치지 않는다. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.

- 입력: 없음
- 반환: Long 형태의 테스트 보조 결과. 분기별 반환식은 구현 소스를 참조한다.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_MenuReviewOracleIT.html#org_zerock_service_MenuReviewOracleIT_newMenu__)

## org.zerock.service.MenuReviewOracleIT.login(String)

MenuReviewOracleIT: login에서 선언된 입력에 대한 처리 절차를 수행한다.

본문에서 호출하는 주요 처리: SecurityContextHolder.getContext().setAuthentication, SecurityContextHolder.getContext, Collections.emptyList. 현재 스레드의 Spring Security 인증 컨텍스트를 사용한다. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.

- 입력: user (String): user 테스트 상태 또는 검증 입력(String)
- 반환: 없음
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_MenuReviewOracleIT.html#org_zerock_service_MenuReviewOracleIT_login_String_)

## org.zerock.service.MenuReviewOracleIT.expect(HttpStatus,Runnable)

MenuReviewOracleIT: expect에서 선언된 입력에 대한 처리 절차를 수행한다.

본문에서 호출하는 주요 처리: action.run, fail, assertEquals, e.getStatus. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.

- 입력: status (HttpStatus): 응답 HTTP 상태; action (Runnable): action 테스트 상태 또는 검증 입력(Runnable)
- 반환: 없음
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_MenuReviewOracleIT.html#org_zerock_service_MenuReviewOracleIT_expect_HttpStatus_Runnable_)

## org.zerock.service.MenuReviewOracleIT.reviewId()

MenuReviewOracleIT: reviewId에서 선언된 입력에 대한 처리 절차를 수행한다.

본문에서 호출하는 주요 처리: jdbc.queryForObject. JdbcTemplate을 통해 SQL을 직접 실행한다. MyBatis Mapper를 거치지 않는다. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.

- 입력: 없음
- 반환: Long 형태의 테스트 보조 결과. 분기별 반환식은 구현 소스를 참조한다.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_MenuReviewOracleIT.html#org_zerock_service_MenuReviewOracleIT_reviewId__)

## org.zerock.service.MenuReviewOracleIT.storedAverage()

MenuReviewOracleIT: storedAverage에서 선언된 입력에 대한 처리 절차를 수행한다.

본문에서 호출하는 주요 처리: jdbc.queryForObject. JdbcTemplate을 통해 SQL을 직접 실행한다. MyBatis Mapper를 거치지 않는다. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.

- 입력: 없음
- 반환: double 형태의 테스트 보조 결과. 분기별 반환식은 구현 소스를 참조한다.
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_MenuReviewOracleIT.html#org_zerock_service_MenuReviewOracleIT_storedAverage__)

## org.zerock.service.MenuReviewOracleIT.cleanup()

MenuReviewOracleIT: cleanup에서 테스트 실행 후 상태 또는 자원을 정리한다.

본문에서 호출하는 주요 처리: SecurityContextHolder.clearContext, Arrays.asList, jdbc.update. 조건 분기 2개가 있으며 분기별 반환식과 예외는 메서드 상세 및 구현 소스를 참조한다. 현재 스레드의 Spring Security 인증 컨텍스트를 사용한다. JdbcTemplate을 통해 SQL을 직접 실행한다. MyBatis Mapper를 거치지 않는다. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.

- 입력: 없음
- 반환: 없음
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_MenuReviewOracleIT.html#org_zerock_service_MenuReviewOracleIT_cleanup__)

## org.zerock.service.MenuReviewOracleIT.persistsCrudAndAverageWithRealMapper()

persistsCrudAndAverageWithRealMapper 시나리오의 결과와 예외를 검증한다.

본문에서 호출하는 주요 처리: service.register, reviewId, assertEquals, storedAverage, service.getSummary(menuId).getStar5, service.getSummary, service.getPage(menuId, 1).getReviews().get, service.getPage(menuId, 1).getReviews 등. JdbcTemplate을 통해 SQL을 직접 실행한다. MyBatis Mapper를 거치지 않는다. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.

- 입력: 없음
- 반환: 없음
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_MenuReviewOracleIT.html#org_zerock_service_MenuReviewOracleIT_persistsCrudAndAverageWithRealMapper__)

## org.zerock.service.MenuReviewOracleIT.enforcesDayAndOwnershipInDatabaseBackedService()

enforcesDayAndOwnershipInDatabaseBackedService 시나리오의 결과와 예외를 검증한다.

본문에서 호출하는 주요 처리: service.register, reviewId, login, expect, service.modify, service.remove, jdbc.update, assertFalse 등. JdbcTemplate을 통해 SQL을 직접 실행한다. MyBatis Mapper를 거치지 않는다. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.

- 입력: 없음
- 반환: 없음
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_MenuReviewOracleIT.html#org_zerock_service_MenuReviewOracleIT_enforcesDayAndOwnershipInDatabaseBackedService__)

## org.zerock.service.MenuReviewOracleIT.databaseUniqueIndexRejectsBypassedDuplicateInsert()

databaseUniqueIndexRejectsBypassedDuplicateInsert 시나리오의 결과와 예외를 검증한다.

본문에서 호출하는 주요 처리: service.register, expect, jdbc.update, fail, assertEquals, service.getSummary(menuId).getReviewCount, service.getSummary. JdbcTemplate을 통해 SQL을 직접 실행한다. MyBatis Mapper를 거치지 않는다. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.

- 입력: 없음
- 반환: 없음
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_MenuReviewOracleIT.html#org_zerock_service_MenuReviewOracleIT_databaseUniqueIndexRejectsBypassedDuplicateInsert__)

## org.zerock.service.MenuReviewOracleIT.storesThousandKoreanCharactersAndEscapableTextUnmodified()

storesThousandKoreanCharactersAndEscapableTextUnmodified 시나리오의 결과와 예외를 검증한다.

본문에서 호출하는 주요 처리: String.join, Collections.nCopies, service.register, assertEquals, mapper.read(reviewId()).getReviewText, mapper.read, reviewId, service.modify. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.

- 입력: 없음
- 반환: 없음
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_MenuReviewOracleIT.html#org_zerock_service_MenuReviewOracleIT_storesThousandKoreanCharactersAndEscapableTextUnmodified__)

## org.zerock.service.MenuReviewOracleIT.paginationIsStableAndMenuScoped()

paginationIsStableAndMenuScoped 시나리오의 결과와 예외를 검증한다.

본문에서 호출하는 주요 처리: jdbc.update, service.register, service.getPage, assertEquals, first.getReviews().size, first.getReviews, second.getReviews().size, second.getReviews 등. JdbcTemplate을 통해 SQL을 직접 실행한다. MyBatis Mapper를 거치지 않는다. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.

- 입력: 없음
- 반환: 없음
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_MenuReviewOracleIT.html#org_zerock_service_MenuReviewOracleIT_paginationIsStableAndMenuScoped__)

## org.zerock.service.MenuReviewOracleIT.averageFailureRollsBackReviewInsertion()

averageFailureRollsBackReviewInsertion 시나리오의 결과와 예외를 검증한다.

본문에서 호출하는 주요 처리: Proxy.newProxyInstance, MenuReviewMapper.class.getClassLoader, m.getName().equals, m.getName, m.invoke, e.getCause, transactional(failing).register, transactional 등. 조건 분기 1개가 있으며 분기별 반환식과 예외는 메서드 상세 및 구현 소스를 참조한다. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.

- 입력: 없음
- 반환: 없음
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_MenuReviewOracleIT.html#org_zerock_service_MenuReviewOracleIT_averageFailureRollsBackReviewInsertion__)

## org.zerock.service.MenuReviewOracleIT.concurrent(String,String)

MenuReviewOracleIT: concurrent에서 선언된 입력에 대한 처리 절차를 수행한다.

본문에서 호출하는 주요 처리: Executors.newFixedThreadPool, Arrays.asList, futures.add, executor.submit, login, ready.countDown, go.await, service.register 등. 현재 스레드의 Spring Security 인증 컨텍스트를 사용한다. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.

- 입력: first (String): first 테스트 상태 또는 검증 입력(String); second (String): second 테스트 상태 또는 검증 입력(String)
- 반환: List<Integer> 형태의 테스트 보조 결과. 분기별 반환식은 구현 소스를 참조한다.
- 명시 예외: Exception
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_MenuReviewOracleIT.html#org_zerock_service_MenuReviewOracleIT_concurrent_String_String_)

## org.zerock.service.MenuReviewOracleIT.concurrentSameUserHasExactlyOneSuccess()

concurrentSameUserHasExactlyOneSuccess 시나리오의 결과와 예외를 검증한다.

본문에서 호출하는 주요 처리: concurrent, Collections.sort, assertEquals, Arrays.asList, service.getSummary(menuId).getReviewCount, service.getSummary, service.getSummary(menuId).getAvgRating, storedAverage. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.

- 입력: 없음
- 반환: 없음
- 명시 예외: Exception
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_MenuReviewOracleIT.html#org_zerock_service_MenuReviewOracleIT_concurrentSameUserHasExactlyOneSuccess__)

## org.zerock.service.MenuReviewOracleIT.concurrentDifferentUsersKeepAverageConsistent()

concurrentDifferentUsersKeepAverageConsistent 시나리오의 결과와 예외를 검증한다.

본문에서 호출하는 주요 처리: assertEquals, Arrays.asList, concurrent, service.getSummary(menuId).getReviewCount, service.getSummary, storedAverage. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.

- 입력: 없음
- 반환: 없음
- 명시 예외: Exception
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_MenuReviewOracleIT.html#org_zerock_service_MenuReviewOracleIT_concurrentDifferentUsersKeepAverageConsistent__)

## org.zerock.service.MenuReviewServiceTest.setUp()

MenuReviewServiceTest: setUp에서 테스트 실행에 필요한 상태와 의존 객체를 준비한다.

본문에서 호출하는 주요 처리: existing.setMenuId, existing.setReviewId, existing.setUserid, existing.setEditable, login, Proxy.newProxyInstance, MenuMapper.class.getClassLoader, m.getName().equals 등. 조건 분기 2개가 있으며 분기별 반환식과 예외는 메서드 상세 및 구현 소스를 참조한다. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.

- 입력: 없음
- 반환: 없음
- 명시 예외: UnsupportedOperationException
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_MenuReviewServiceTest.html#org_zerock_service_MenuReviewServiceTest_setUp__)

## org.zerock.service.MenuReviewServiceTest.administratorCanRemoveAnotherUsersReviewButCannotEditIt()

administratorCanRemoveAnotherUsersReviewButCannotEditIt 시나리오의 결과와 예외를 검증한다.

본문에서 호출하는 주요 처리: SecurityContextHolder.getContext().setAuthentication, SecurityContextHolder.getContext, org.springframework.security.core.authority.AuthorityUtils.createAuthorityList, expect, service.modify, existing.setEditable, service.remove, assertTrue 등. 현재 스레드의 Spring Security 인증 컨텍스트를 사용한다. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.

- 입력: 없음
- 반환: 없음
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_MenuReviewServiceTest.html#org_zerock_service_MenuReviewServiceTest_administratorCanRemoveAnotherUsersReviewButCannotEditIt__)

## org.zerock.service.MenuReviewServiceTest.clearSecurity()

MenuReviewServiceTest: clearSecurity에서 테스트 실행 후 상태 또는 자원을 정리한다.

본문에서 호출하는 주요 처리: SecurityContextHolder.clearContext. 현재 스레드의 Spring Security 인증 컨텍스트를 사용한다. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.

- 입력: 없음
- 반환: 없음
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_MenuReviewServiceTest.html#org_zerock_service_MenuReviewServiceTest_clearSecurity__)

## org.zerock.service.MenuReviewServiceTest.login(String)

MenuReviewServiceTest: login에서 선언된 입력에 대한 처리 절차를 수행한다.

본문에서 호출하는 주요 처리: SecurityContextHolder.getContext().setAuthentication, SecurityContextHolder.getContext, Collections.emptyList. 현재 스레드의 Spring Security 인증 컨텍스트를 사용한다. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.

- 입력: id (String): 대상 식별번호
- 반환: 없음
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_MenuReviewServiceTest.html#org_zerock_service_MenuReviewServiceTest_login_String_)

## org.zerock.service.MenuReviewServiceTest.expect(HttpStatus,Runnable)

MenuReviewServiceTest: expect에서 선언된 입력에 대한 처리 절차를 수행한다.

본문에서 호출하는 주요 처리: action.run, fail, assertEquals, e.getStatus. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.

- 입력: status (HttpStatus): 응답 HTTP 상태; action (Runnable): action 테스트 상태 또는 검증 입력(Runnable)
- 반환: 없음
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_MenuReviewServiceTest.html#org_zerock_service_MenuReviewServiceTest_expect_HttpStatus_Runnable_)

## org.zerock.service.MenuReviewServiceTest.unauthenticatedMutationIsRejected()

unauthenticatedMutationIsRejected 시나리오의 결과와 예외를 검증한다.

본문에서 호출하는 주요 처리: SecurityContextHolder.clearContext, expect, service.register, service.modify, service.remove, assertTrue, calls.isEmpty. 현재 스레드의 Spring Security 인증 컨텍스트를 사용한다. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.

- 입력: 없음
- 반환: 없음
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_MenuReviewServiceTest.html#org_zerock_service_MenuReviewServiceTest_unauthenticatedMutationIsRejected__)

## org.zerock.service.MenuReviewServiceTest.validatesStarsAndUnicodeWhitespaceBeforeWriting()

validatesStarsAndUnicodeWhitespaceBeforeWriting 시나리오의 결과와 예외를 검증한다.

본문에서 호출하는 주요 처리: expect, service.register, String.join, Collections.nCopies, assertTrue, calls.isEmpty. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.

- 입력: 없음
- 반환: 없음
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_MenuReviewServiceTest.html#org_zerock_service_MenuReviewServiceTest_validatesStarsAndUnicodeWhitespaceBeforeWriting__)

## org.zerock.service.MenuReviewServiceTest.acceptsThousandKoreanCharactersAndUsesAuthenticatedIdentity()

acceptsThousandKoreanCharactersAndUsesAuthenticatedIdentity 시나리오의 결과와 예외를 검증한다.

본문에서 호출하는 주요 처리: String.join, Collections.nCopies, service.register, assertEquals, inserted.getUserid, inserted.getReviewText, Arrays.asList. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.

- 입력: 없음
- 반환: 없음
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_MenuReviewServiceTest.html#org_zerock_service_MenuReviewServiceTest_acceptsThousandKoreanCharactersAndUsesAuthenticatedIdentity__)

## org.zerock.service.MenuReviewServiceTest.duplicatesDoNotWriteOrRefresh()

duplicatesDoNotWriteOrRefresh 시나리오의 결과와 예외를 검증한다.

본문에서 호출하는 주요 처리: expect, service.register, assertEquals, Arrays.asList. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.

- 입력: 없음
- 반환: 없음
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_MenuReviewServiceTest.html#org_zerock_service_MenuReviewServiceTest_duplicatesDoNotWriteOrRefresh__)

## org.zerock.service.MenuReviewServiceTest.missingMenuAndInvalidIdAreNotFound()

missingMenuAndInvalidIdAreNotFound 시나리오의 결과와 예외를 검증한다.

본문에서 호출하는 주요 처리: expect, service.register, service.getPage, service.getSummary. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.

- 입력: 없음
- 반환: 없음
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_MenuReviewServiceTest.html#org_zerock_service_MenuReviewServiceTest_missingMenuAndInvalidIdAreNotFound__)

## org.zerock.service.MenuReviewServiceTest.otherUsersCannotModifyOrDelete()

otherUsersCannotModifyOrDelete 시나리오의 결과와 예외를 검증한다.

본문에서 호출하는 주요 처리: login, expect, service.modify, service.remove, assertFalse, calls.contains. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.

- 입력: 없음
- 반환: 없음
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_MenuReviewServiceTest.html#org_zerock_service_MenuReviewServiceTest_otherUsersCannotModifyOrDelete__)

## org.zerock.service.MenuReviewServiceTest.reviewMustBelongToRequestedMenu()

reviewMustBelongToRequestedMenu 시나리오의 결과와 예외를 검증한다.

본문에서 호출하는 주요 처리: expect, service.modify, service.remove. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.

- 입력: 없음
- 반환: 없음
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_MenuReviewServiceTest.html#org_zerock_service_MenuReviewServiceTest_reviewMustBelongToRequestedMenu__)

## org.zerock.service.MenuReviewServiceTest.oldReviewCannotBeModifiedButCanBeDeleted()

oldReviewCannotBeModifiedButCanBeDeleted 시나리오의 결과와 예외를 검증한다.

본문에서 호출하는 주요 처리: existing.setEditable, expect, service.modify, service.remove, assertTrue, calls.contains, assertFalse. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.

- 입력: 없음
- 반환: 없음
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_MenuReviewServiceTest.html#org_zerock_service_MenuReviewServiceTest_oldReviewCannotBeModifiedButCanBeDeleted__)

## org.zerock.service.MenuReviewServiceTest.midnightBoundaryBlocksUpdateAndAverageRefresh()

midnightBoundaryBlocksUpdateAndAverageRefresh 시나리오의 결과와 예외를 검증한다.

본문에서 호출하는 주요 처리: expect, service.modify, assertFalse, calls.contains. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.

- 입력: 없음
- 반환: 없음
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_MenuReviewServiceTest.html#org_zerock_service_MenuReviewServiceTest_midnightBoundaryBlocksUpdateAndAverageRefresh__)

## org.zerock.service.MenuReviewServiceTest.modificationsLockBeforeReadingAndRefreshAfterWriting()

modificationsLockBeforeReadingAndRefreshAfterWriting 시나리오의 결과와 예외를 검증한다.

본문에서 호출하는 주요 처리: service.modify, assertEquals, Arrays.asList. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.

- 입력: 없음
- 반환: 없음
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_MenuReviewServiceTest.html#org_zerock_service_MenuReviewServiceTest_modificationsLockBeforeReadingAndRefreshAfterWriting__)

## org.zerock.service.MenuReviewServiceTest.pagingClampsBoundsWithoutIntegerOverflow()

pagingClampsBoundsWithoutIntegerOverflow 시나리오의 결과와 예외를 검증한다.

본문에서 호출하는 주요 처리: assertEquals, service.getPage(1L, Integer.MAX_VALUE).getPage, service.getPage, service.getPage(1L, -10).getPage, assertTrue. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.

- 입력: 없음
- 반환: 없음
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_MenuReviewServiceTest.html#org_zerock_service_MenuReviewServiceTest_pagingClampsBoundsWithoutIntegerOverflow__)

## org.zerock.service.MenuServiceTest.clearSecurity()

MenuServiceTest: clearSecurity에서 테스트 실행 후 상태 또는 자원을 정리한다.

본문에서 호출하는 주요 처리: SecurityContextHolder.clearContext. 현재 스레드의 Spring Security 인증 컨텍스트를 사용한다. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.

- 입력: 없음
- 반환: 없음
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_MenuServiceTest.html#org_zerock_service_MenuServiceTest_clearSecurity__)

## org.zerock.service.MenuServiceTest.setUp()

MenuServiceTest: setUp에서 테스트 실행에 필요한 상태와 의존 객체를 준비한다.

본문에서 호출하는 주요 처리: service.setMapper. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.

- 입력: 없음
- 반환: 없음
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_MenuServiceTest.html#org_zerock_service_MenuServiceTest_setUp__)

## org.zerock.service.MenuServiceTest.rejectsInvalidCodesBeforeBothQueries()

rejectsInvalidCodesBeforeBothQueries 시나리오의 결과와 예외를 검증한다.

본문에서 호출하는 주요 처리: assertThrows, service.getListByCategory, service.getCountByCategory, assertEquals. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.

- 입력: 없음
- 반환: 없음
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_MenuServiceTest.html#org_zerock_service_MenuServiceTest_rejectsInvalidCodesBeforeBothQueries__)

## org.zerock.service.MenuServiceTest.listDetailAndCountUseSameMenuIdentifier()

listDetailAndCountUseSameMenuIdentifier 시나리오의 결과와 예외를 검증한다.

본문에서 호출하는 주요 처리: row.setMenuId, row.setCategory, mapper.rows.add, assertEquals, service.getList().size, service.getList, assertSame, service.get 등. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.

- 입력: 없음
- 반환: 없음
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_MenuServiceTest.html#org_zerock_service_MenuServiceTest_listDetailAndCountUseSameMenuIdentifier__)

## org.zerock.service.MenuServiceTest.rejectsInvalidMenuIdsWithoutQuery()

rejectsInvalidMenuIdsWithoutQuery 시나리오의 결과와 예외를 검증한다.

본문에서 호출하는 주요 처리: assertThrows, service.get, assertEquals. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.

- 입력: 없음
- 반환: 없음
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_MenuServiceTest.html#org_zerock_service_MenuServiceTest_rejectsInvalidMenuIdsWithoutQuery__)

## org.zerock.service.MenuServiceTest.categoryReadsAuthenticatedBookmarkStateInOneQuery()

categoryReadsAuthenticatedBookmarkStateInOneQuery 시나리오의 결과와 예외를 검증한다.

본문에서 호출하는 주요 처리: SecurityContextHolder.clearContext, service.getListByCategory, assertNull, assertEquals, SecurityContextHolder.getContext().setAuthentication, SecurityContextHolder.getContext, java.util.Collections.emptyList. 현재 스레드의 Spring Security 인증 컨텍스트를 사용한다. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.

- 입력: 없음
- 반환: 없음
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_MenuServiceTest.html#org_zerock_service_MenuServiceTest_categoryReadsAuthenticatedBookmarkStateInOneQuery__)

## org.zerock.service.MenuServiceTest.bookmarkedListReturnsEmptyForBlankUseridAndQueriesTrimmedUserid()

bookmarkedListReturnsEmptyForBlankUseridAndQueriesTrimmedUserid 시나리오의 결과와 예외를 검증한다.

본문에서 호출하는 주요 처리: assertTrue, service.getBookmarkedListByUserid(null).isEmpty, service.getBookmarkedListByUserid, service.getBookmarkedListByUserid("[비공개 테스트 값]").isEmpty, assertEquals, bookmarked.setMenuId, bookmarked.setMenuName, bookmarked.setBookmarked 등. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.

- 입력: 없음
- 반환: 없음
- 명시 예외: 없음
- [상세 및 구현](doxygen/html/analysis/class-org_zerock_service_MenuServiceTest.html#org_zerock_service_MenuServiceTest_bookmarkedListReturnsEmptyForBlankUseridAndQueriesTrimmedUserid__)

## JavaScript/JSP 명명 함수

- src/main/webapp/WEB-INF/views/board/get.jsp:352 function showList(page) — showList의 화면 또는 테스트 보조 처리를 수행한다
- src/main/webapp/WEB-INF/views/board/get.jsp:416 function showReplyPage(replyCnt) — showReplyPage의 화면 또는 테스트 보조 처리를 수행한다
- src/main/webapp/WEB-INF/views/board/get.jsp:559 function openReplyModal(rno) — openReplyModal의 화면 또는 테스트 보조 처리를 수행한다
- src/main/webapp/WEB-INF/views/board/get.jsp:867 function showImage(fileCallPath) — showImage의 화면 또는 테스트 보조 처리를 수행한다
- src/main/webapp/WEB-INF/views/board/list.jsp:210 function checkModal(result) — checkModal의 화면 또는 테스트 보조 처리를 수행한다
- src/main/webapp/WEB-INF/views/board/modify.jsp:316 function checkExtension(fileName, fileSize) — checkExtension의 화면 또는 테스트 보조 처리를 수행한다
- src/main/webapp/WEB-INF/views/board/modify.jsp:369 function showUploadResult(uploadResultArr) — showUploadResult의 화면 또는 테스트 보조 처리를 수행한다
- src/main/webapp/WEB-INF/views/board/register.jsp:194 function checkExtension(fileName, fileSize) — checkExtension의 화면 또는 테스트 보조 처리를 수행한다
- src/main/webapp/WEB-INF/views/board/register.jsp:239 function showUploadResult(uploadResultArr) — showUploadResult의 화면 또는 테스트 보조 처리를 수행한다
- src/main/webapp/WEB-INF/views/mypage.jsp:375 function showFeedback(message, isError) — showFeedback의 화면 또는 테스트 보조 처리를 수행한다
- src/main/webapp/WEB-INF/views/mypage.jsp:381 function applyCategoryFilter() — applyCategoryFilter의 화면 또는 테스트 보조 처리를 수행한다
- src/main/webapp/WEB-INF/views/report-form.jsp:25 function updateDetail() — updateDetail의 화면 또는 테스트 보조 처리를 수행한다
- src/main/webapp/resources/js/actual-menu.js:11 function clearList() — 메뉴 검색 후보 목록과 선택 상태를 비운다
- src/main/webapp/resources/js/actual-menu.js:80 async function save(row) — 선택 메뉴 또는 입력 이름을 서버에 저장하고 화면을 갱신한다
- src/main/webapp/resources/js/admin-status.js:10 function drawChart(name, key, maximum, now) — 최근 수집값의 경로와 축을 계산하여 그래프를 그린다
- src/main/webapp/resources/js/admin-status.js:17 function closeSegment() — 통신 오류로 끊어진 그래프 구간의 경로를 마감한다
- src/main/webapp/resources/js/admin-status.js:38 function record(memoryUsage, activeUserCnt) — 최신 상태를 기록하고 시간 범위 밖 표본을 제거한다
- src/main/webapp/resources/js/admin-status.js:51 function unavailable() — 연결 오류 상태를 표시하고 그래프에 빈 구간을 반영한다
- src/main/webapp/resources/js/admin-status.js:59 function refresh() — 상태 요청의 중복 실행을 막고 응답/실패 후 다음 요청을 예약한다
- src/main/webapp/resources/js/menu-category.js:67 function message(text, login) — 북마크 결과 또는 로그인 안내 메시지를 표시한다
- src/main/webapp/resources/js/menu-category.js:90 function finish() — 북마크 요청 중 상태를 해제한다
- src/main/webapp/resources/js/menu-category.js:91 function failed() — 북마크 실패 안내를 표시하고 버튼 상태를 복원한다
- src/main/webapp/resources/js/reply.js:5 function add(reply, callback, error) — 댓글 데이터를 등록하고 성공/실패 콜백을 호출한다
- src/main/webapp/resources/js/reply.js:45 function getList(param, callback, error) — 게시글과 페이지로 댓글 개수·목록을 조회한다
- src/main/webapp/resources/js/reply.js:82 function remove(rno, replyer, callback, error) — 댓글 삭제 요청과 작성자 데이터를 보낸다
- src/main/webapp/resources/js/reply.js:110 function update(reply, callback, error) — 댓글 수정 JSON을 전송한다
- src/main/webapp/resources/js/reply.js:132 function get(rno, callback, error) — 댓글 식별번호로 단건 데이터를 조회한다
- src/main/webapp/resources/js/reply.js:147 function displayTime(timeValue) — 같은 날의 시각 또는 날짜 표시 문자열을 만든다
- src/main/webapp/resources/js/star-rating.js:8 function readSelection() — 선택한 별점 라디오 값을 읽는다
- src/main/webapp/resources/js/star-rating.js:12 function paint() — 선택/호버 별점에 맞춰 별 모양을 갱신한다
- src/main/webapp/resources/js/star-rating.js:28 function restore() — 호버 점수를 지우고 선택된 별점을 표시한다
- src/test/browser/daily-review.browser.js:5 async function login(page, user) — login의 화면 또는 테스트 보조 처리를 수행한다
- src/test/browser/daily-review.browser.js:12 async function stars(picker) — stars의 화면 또는 테스트 보조 처리를 수행한다
- src/test/browser/daily-review.browser.js:13 async function rating(page, picker, initial) — rating의 화면 또는 테스트 보조 처리를 수행한다
- src/test/browser/daily-review.browser.js:26 async function submit(page, form) — submit의 화면 또는 테스트 보조 처리를 수행한다
- src/test/browser/menu-bookmark.browser.js:6 async function login(page,user) — login의 화면 또는 테스트 보조 처리를 수행한다
- src/test/browser/menu-bookmark.browser.js:10 async function category(page) — category의 화면 또는 테스트 보조 처리를 수행한다
- src/test/browser/menu-bookmark.browser.js:11 async function state(page,bookmarked,count) — state의 화면 또는 테스트 보조 처리를 수행한다
- src/test/browser/menu-bookmark.browser.js:16 async function csrf(page) — csrf의 화면 또는 테스트 보조 처리를 수행한다
- src/test/browser/menu-bookmark.browser.js:17 async function post(context,path,token,extra={}) — post의 화면 또는 테스트 보조 처리를 수행한다
- src/test/js/admin-status.test.js:6 function $(id) — $의 화면 또는 테스트 보조 처리를 수행한다
- src/test/js/admin-status.test.js:70 function sample(count, elapsed) — sample의 화면 또는 테스트 보조 처리를 수행한다
- src/test/js/home-menu.test.js:7 function card() — card의 화면 또는 테스트 보조 처리를 수행한다
- src/test/js/home-menu.test.js:24 function click(c) — click의 화면 또는 테스트 보조 처리를 수행한다
- src/test/js/menu-bookmark.test.js:5 function setup(authenticated) — setup의 화면 또는 테스트 보조 처리를 수행한다
- src/test/js/menu-bookmark.test.js:17 function Xhr() — Xhr의 화면 또는 테스트 보조 처리를 수행한다
- src/test/js/menu-bookmark.test.js:19 function click(i=0) — click의 화면 또는 테스트 보조 처리를 수행한다
- src/test/js/menu-bookmark.test.js:20 function respond(index,status,data,url) — respond의 화면 또는 테스트 보조 처리를 수행한다
- src/test/js/menu-popup.test.js:7 function category(blocked) — category의 화면 또는 테스트 보조 처리를 수행한다
- src/test/js/menu-popup.test.js:40 function Xhr() — Xhr의 화면 또는 테스트 보조 처리를 수행한다
- src/test/js/menu-popup.test.js:111 function popup(saved, hasParent) — popup의 화면 또는 테스트 보조 처리를 수행한다
- src/test/js/star-rating.test.js:5 function target() — target의 화면 또는 테스트 보조 처리를 수행한다
- src/test/js/star-rating.test.js:8 function picker(selected) — picker의 화면 또는 테스트 보조 처리를 수행한다

익명 콜백·화살표 함수는 메서드 집계에 포함하지 않으며 소스·이벤트 연결 문서에서 분석한다.
