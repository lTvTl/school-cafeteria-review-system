# 데이터베이스 매핑

## MyBatis

- org.zerock.mapper.AdminMenuCategoryMapper.pending → src/main/resources/org/zerock/mapper/AdminMenuCategoryMapper.xml → select → tbl_menu, tbl_daily_diet
- org.zerock.mapper.AdminMenuCategoryMapper.confirm → src/main/resources/org/zerock/mapper/AdminMenuCategoryMapper.xml → update → tbl_menu, tbl_daily_diet
- org.zerock.mapper.BoardAttachMapper.insert → src/main/resources/org/zerock/mapper/BoardAttachMapper.xml → insert → tbl_attach
- org.zerock.mapper.BoardAttachMapper.delete → src/main/resources/org/zerock/mapper/BoardAttachMapper.xml → delete → tbl_attach
- org.zerock.mapper.BoardAttachMapper.findByBno → src/main/resources/org/zerock/mapper/BoardAttachMapper.xml → select → tbl_attach
- org.zerock.mapper.BoardAttachMapper.deleteAll → src/main/resources/org/zerock/mapper/BoardAttachMapper.xml → delete → tbl_attach
- org.zerock.mapper.BoardAttachMapper.getOldFiles → src/main/resources/org/zerock/mapper/BoardAttachMapper.xml → select → tbl_attach
- org.zerock.mapper.BoardMapper.getList → src/main/resources/org/zerock/mapper/BoardMapper.xml → select → tbl_board
- org.zerock.mapper.BoardMapper.insert → src/main/resources/org/zerock/mapper/BoardMapper.xml → insert → tbl_board
- org.zerock.mapper.BoardMapper.insertSelectKey → src/main/resources/org/zerock/mapper/BoardMapper.xml → insert → tbl_board
- org.zerock.mapper.BoardMapper.read → src/main/resources/org/zerock/mapper/BoardMapper.xml → select → tbl_member, tbl_board
- org.zerock.mapper.BoardMapper.delete → src/main/resources/org/zerock/mapper/BoardMapper.xml → delete → tbl_board
- org.zerock.mapper.BoardMapper.update → src/main/resources/org/zerock/mapper/BoardMapper.xml → update → tbl_board
- org.zerock.mapper.BoardMapper.getListWithPaging → src/main/resources/org/zerock/mapper/BoardMapper.xml → select → tbl_board
- org.zerock.mapper.BoardMapper.getListWithPaging → src/main/resources/org/zerock/mapper/BoardMapper.xml → select → tbl_member, tbl_board
- org.zerock.mapper.BoardMapper.getTotalCount → src/main/resources/org/zerock/mapper/BoardMapper.xml → select → tbl_board
- org.zerock.mapper.BoardMapper.updateReplyCnt → src/main/resources/org/zerock/mapper/BoardMapper.xml → update → tbl_board
- org.zerock.mapper.BoardMapper.getListByWriter → src/main/resources/org/zerock/mapper/BoardMapper.xml → select → tbl_board
- org.zerock.mapper.BoardMapper.getDailyReviewListWithPaging → src/main/resources/org/zerock/mapper/BoardMapper.xml → select → tbl_daily_review, tbl_member
- org.zerock.mapper.BoardMapper.getDailyReviewTotalCount → src/main/resources/org/zerock/mapper/BoardMapper.xml → select → tbl_daily_review, tbl_member
- org.zerock.mapper.BoardMapper.getDailyReviewSummary → src/main/resources/org/zerock/mapper/BoardMapper.xml → select → tbl_daily_review, tbl_member
- org.zerock.mapper.BoardMapper.readDailyReview → src/main/resources/org/zerock/mapper/BoardMapper.xml → select → tbl_daily_review, tbl_member
- org.zerock.mapper.BoardMapper.updateDailyReview → src/main/resources/org/zerock/mapper/BoardMapper.xml → update → tbl_daily_review
- org.zerock.mapper.BoardMapper.deleteDailyReview → src/main/resources/org/zerock/mapper/BoardMapper.xml → delete → tbl_daily_review
- org.zerock.mapper.BookmarkMapper.lockMenu → src/main/resources/org/zerock/mapper/BookmarkMapper.xml → select → tbl_menu
- org.zerock.mapper.BookmarkMapper.exists → src/main/resources/org/zerock/mapper/BookmarkMapper.xml → select → tbl_bookmark
- org.zerock.mapper.BookmarkMapper.insert → src/main/resources/org/zerock/mapper/BookmarkMapper.xml → insert → tbl_bookmark
- org.zerock.mapper.BookmarkMapper.delete → src/main/resources/org/zerock/mapper/BookmarkMapper.xml → delete → tbl_bookmark
- org.zerock.mapper.BookmarkMapper.countByMenu → src/main/resources/org/zerock/mapper/BookmarkMapper.xml → select → tbl_bookmark
- org.zerock.mapper.BookmarkMapper.getListByUser → src/main/resources/org/zerock/mapper/BookmarkMapper.xml → select → tbl_bookmark
- org.zerock.mapper.BookmarkMapper.refreshCount → src/main/resources/org/zerock/mapper/BookmarkMapper.xml → update → tbl_menu, tbl_bookmark
- org.zerock.mapper.DailyDietMapper.getDietList → src/main/resources/org/zerock/mapper/DailyDietMapper.xml → select → tbl_bookmark, tbl_daily_diet, tbl_menu
- org.zerock.mapper.DailyReviewMapper.today → src/main/resources/org/zerock/mapper/DailyReviewMapper.xml → select → 테이블 참조 없음
- org.zerock.mapper.DailyReviewMapper.lockUser → src/main/resources/org/zerock/mapper/DailyReviewMapper.xml → select → tbl_member
- org.zerock.mapper.DailyReviewMapper.getSummary → src/main/resources/org/zerock/mapper/DailyReviewMapper.xml → select → tbl_daily_review
- org.zerock.mapper.DailyReviewMapper.getList → src/main/resources/org/zerock/mapper/DailyReviewMapper.xml → select → tbl_daily_review, tbl_member
- org.zerock.mapper.DailyReviewMapper.findOwn → src/main/resources/org/zerock/mapper/DailyReviewMapper.xml → select → tbl_daily_review, tbl_member
- org.zerock.mapper.DailyReviewMapper.read → src/main/resources/org/zerock/mapper/DailyReviewMapper.xml → select → tbl_daily_review, tbl_member
- org.zerock.mapper.DailyReviewMapper.insert → src/main/resources/org/zerock/mapper/DailyReviewMapper.xml → insert → tbl_daily_review, tbl_daily_diet
- org.zerock.mapper.DailyReviewMapper.update → src/main/resources/org/zerock/mapper/DailyReviewMapper.xml → update → tbl_daily_review
- org.zerock.mapper.DailyReviewMapper.delete → src/main/resources/org/zerock/mapper/DailyReviewMapper.xml → delete → tbl_daily_review
- org.zerock.mapper.MemberMapper.read → src/main/resources/org/zerock/mapper/MemberMapper.xml → select → tbl_member, tbl_member_auth
- org.zerock.mapper.MemberMapper.checkId → src/main/resources/org/zerock/mapper/MemberMapper.xml → select → tbl_member
- org.zerock.mapper.MemberMapper.insertMember → src/main/resources/org/zerock/mapper/MemberMapper.xml → insert → tbl_member
- org.zerock.mapper.MemberMapper.insertAuth → src/main/resources/org/zerock/mapper/MemberMapper.xml → insert → tbl_member_auth
- org.zerock.mapper.MemberMapper.updateMember → src/main/resources/org/zerock/mapper/MemberMapper.xml → update → tbl_member
- org.zerock.mapper.MenuMapper.getList → src/main/resources/org/zerock/mapper/MenuMapper.xml → select → tbl_menu
- org.zerock.mapper.MenuMapper.getListByCategory → src/main/resources/org/zerock/mapper/MenuMapper.xml → select → tbl_bookmark, tbl_menu
- org.zerock.mapper.MenuMapper.read → src/main/resources/org/zerock/mapper/MenuMapper.xml → select → tbl_menu
- org.zerock.mapper.MenuMapper.getCountByCategory → src/main/resources/org/zerock/mapper/MenuMapper.xml → select → tbl_menu
- org.zerock.mapper.MenuMapper.getBookmarkedListByUserid → src/main/resources/org/zerock/mapper/MenuMapper.xml → select → tbl_bookmark, tbl_menu
- org.zerock.mapper.MenuReviewMapper.lockMenu → src/main/resources/org/zerock/mapper/MenuReviewMapper.xml → select → tbl_menu
- org.zerock.mapper.MenuReviewMapper.getList → src/main/resources/org/zerock/mapper/MenuReviewMapper.xml → select → tbl_menu_review, tbl_member
- org.zerock.mapper.MenuReviewMapper.getListByUserid → src/main/resources/org/zerock/mapper/MenuReviewMapper.xml → select → tbl_menu_review, tbl_member, tbl_menu
- org.zerock.mapper.MenuReviewMapper.read → src/main/resources/org/zerock/mapper/MenuReviewMapper.xml → select → tbl_menu_review, tbl_member
- org.zerock.mapper.MenuReviewMapper.countToday → src/main/resources/org/zerock/mapper/MenuReviewMapper.xml → select → tbl_menu_review
- org.zerock.mapper.MenuReviewMapper.getSummary → src/main/resources/org/zerock/mapper/MenuReviewMapper.xml → select → tbl_menu_review
- org.zerock.mapper.MenuReviewMapper.insert → src/main/resources/org/zerock/mapper/MenuReviewMapper.xml → insert → tbl_menu_review
- org.zerock.mapper.MenuReviewMapper.update → src/main/resources/org/zerock/mapper/MenuReviewMapper.xml → update → tbl_menu_review
- org.zerock.mapper.MenuReviewMapper.delete → src/main/resources/org/zerock/mapper/MenuReviewMapper.xml → update → tbl_menu_review
- org.zerock.mapper.MenuReviewMapper.refreshAverage → src/main/resources/org/zerock/mapper/MenuReviewMapper.xml → update → tbl_menu, tbl_menu_review
- org.zerock.mapper.PreferredMenuMapper.list → src/main/resources/org/zerock/mapper/PreferredMenuMapper.xml → select → tbl_menu, tbl_menu_review, tbl_bookmark, tbl_daily_diet
- org.zerock.mapper.ReplyMapper.insert → src/main/resources/org/zerock/mapper/ReplyMapper.xml → insert → tbl_reply
- org.zerock.mapper.ReplyMapper.read → src/main/resources/org/zerock/mapper/ReplyMapper.xml → select → tbl_member, tbl_reply
- org.zerock.mapper.ReplyMapper.delete → src/main/resources/org/zerock/mapper/ReplyMapper.xml → delete → tbl_reply
- org.zerock.mapper.ReplyMapper.update → src/main/resources/org/zerock/mapper/ReplyMapper.xml → update → tbl_reply
- org.zerock.mapper.ReplyMapper.getListWithPaging → src/main/resources/org/zerock/mapper/ReplyMapper.xml → select → tbl_reply, tbl_member
- org.zerock.mapper.ReplyMapper.getCountByBno → src/main/resources/org/zerock/mapper/ReplyMapper.xml → select → tbl_reply
- org.zerock.mapper.ReplyMapper.getList → src/main/resources/org/zerock/mapper/ReplyMapper.xml → select → tbl_member, tbl_reply
- org.zerock.mapper.ReplyMapper.deleteAll → src/main/resources/org/zerock/mapper/ReplyMapper.xml → delete → tbl_reply
- org.zerock.mapper.ReplyMapper.updateReplyCnt → src/main/resources/org/zerock/mapper/ReplyMapper.xml → update → tbl_board (Java 선언 없음)
- org.zerock.mapper.ReplyMapper.getListByReplyer → src/main/resources/org/zerock/mapper/ReplyMapper.xml → select → tbl_reply

## 직접 JDBC

- org.zerock.controller.ContentReportController.submit(Target,long,String,String,Principal,RedirectAttributes) → tbl_content_report
- org.zerock.controller.ContentReportController.list(Model) → tbl_content_report
- org.zerock.controller.ContentReportController.original(Target,long,Model) → tbl_reply, tbl_menu_review, tbl_member
- org.zerock.service.ActualMenuService.search(String) → tbl_menu
- org.zerock.service.ActualMenuService.replace(long,long,String,Long) → tbl_daily_diet, tbl_menu
- org.zerock.service.SchoolMenuImport.save(Map<LocalDate, List<DailyDietVO>>) → tbl_daily_diet, tbl_menu
- org.zerock.service.UserManagementService.canWrite(String,String) → tbl_member
- org.zerock.service.UserManagementService.isAdmin(String) → tbl_member_auth
- org.zerock.service.UserManagementService.list(String,int) → tbl_member_auth, tbl_member
- org.zerock.service.UserManagementService.update(String,String,boolean,boolean,boolean,boolean) → tbl_member_auth, tbl_member
- org.zerock.service.MenuReviewOracleIT.fixture() → tbl_member
- org.zerock.service.MenuReviewOracleIT.newMenu() → tbl_menu
- org.zerock.service.MenuReviewOracleIT.reviewId() → tbl_menu_review
- org.zerock.service.MenuReviewOracleIT.storedAverage() → tbl_menu
- org.zerock.service.MenuReviewOracleIT.cleanup() → tbl_menu_review, tbl_menu, tbl_member_auth, tbl_member
- org.zerock.service.MenuReviewOracleIT.persistsCrudAndAverageWithRealMapper() → tbl_menu_review
- org.zerock.service.MenuReviewOracleIT.enforcesDayAndOwnershipInDatabaseBackedService() → tbl_menu_review
- org.zerock.service.MenuReviewOracleIT.databaseUniqueIndexRejectsBypassedDuplicateInsert() → tbl_menu_review
- org.zerock.service.MenuReviewOracleIT.paginationIsStableAndMenuScoped() → tbl_menu_review

## 컬럼 매핑

### org.zerock.domain.BookmarkVO / bookmarkMap

- bookmarkId → bookmark_id
- userid → userid
- menuId → menu_id
- regDate → regdate

### org.zerock.domain.DailyReviewVO / reviewMap

- dailyReviewId → daily_review_id
- mealTime → meal_time
- serveDate → serve_date
- userid → userid
- userName → user_name
- starScore → star_score
- reviewText → review_text
- regDate → regdate
- updateDate → updatedate
- editable → editable

### org.zerock.domain.DailyReviewSummary / summaryMap

- avgRating → avg_rating
- reviewCount → review_count
- star1 → star1
- star2 → star2
- star3 → star3
- star4 → star4
- star5 → star5

### org.zerock.domain.MemberVO / memberMap

- userid → userid
- userid → userid
- userpw → userpw
- userName → username
- regDate → regdate
- updateDate → updatedate

### org.zerock.domain.AuthVO / authMap

- userid → userid
- auth → auth

### org.zerock.domain.MenuVO / menuResultMap

- menuId → menu_id
- menuName → menu_name
- category → category
- avgRating → avg_rating
- bookmarkCnt → bookmark_cnt
- bookmarked → bookmarked
- regDate → regdate

### org.zerock.domain.MenuReviewVO / reviewMap

- reviewId → review_id
- menuId → menu_id
- menuName → menu_name
- dietId → diet_id
- userid → userid
- userName → user_name
- starScore → star_score
- reviewText → review_text
- regDate → regdate
- updateDate → updatedate
- editable → editable

### org.zerock.domain.MenuReviewSummary / summaryMap

- menuId → menu_id
- avgRating → avg_rating
- reviewCount → review_count
- star1 → star1
- star2 → star2
- star3 → star3
- star4 → star4
- star5 → star5

전체 SQL과 바인딩은 [HTML 매핑](doxygen/html/analysis/database.html)에서 확인한다. SQL 설치·시드 파일은 분석만 했으며 실행하지 않았다.
