package org.zerock.controller;

import java.security.Principal;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import javax.sql.DataSource;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

/**
 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
 * @brief 콘텐츠 신고와 원문 조회 요청을 처리하는 컨트롤러
 * @details 패키지 org.zerock.controller. 운영 소스에 선언되어 있다.
 */
@Controller
public class ContentReportController {
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief 신고 대상별 SQL 조회 범위 값을 정의하는 열거형
     * @details 패키지 org.zerock.controller. 운영 소스에 선언되어 있다.
     * @see org.zerock.controller.ContentReportController.Target
     */
    public enum Target {
        /**
         * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
         * @brief REPLY: REPLY 처리 데이터(Target).
         * @details 초기화 후 참조를 다시 대입하지 않는 멤버이다.
         */
        REPLY("자유게시판 댓글", " FROM tbl_reply WHERE rno = ?", "replyer"),
        /**
         * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
         * @brief BOARD: BOARD 처리 데이터(Target).
         * @details 초기화 후 참조를 다시 대입하지 않는 멤버이다.
         */
        BOARD("자유게시판 글", " FROM tbl_board WHERE bno = ?", "writer"),
        /**
         * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
         * @brief MENU: MENU 처리 데이터(Target).
         * @details 초기화 후 참조를 다시 대입하지 않는 멤버이다.
         */
        MENU("메뉴별 리뷰", " FROM tbl_menu_review WHERE review_id = ? AND is_deleted = 0", "userid"),
        /**
         * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
         * @brief DAILY: DAILY 처리 데이터(Target).
         * @details 초기화 후 참조를 다시 대입하지 않는 멤버이다.
         */
        DAILY("오늘의 학식 리뷰", " FROM tbl_daily_review WHERE daily_review_id = ?", "userid");

        /**
         * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
         * @brief label: 사용자에게 표시할 이름.
         * @details 초기화 후 참조를 다시 대입하지 않는 멤버이다.
         */
        private final String label;
        /**
         * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
         * @brief source: 주입받는 데이터 소스 또는 조회 SQL 조각.
         * @details 초기화 후 참조를 다시 대입하지 않는 멤버이다.
         */
        private final String source;

        /**
         * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
         * @brief reportableSource: 본인 작성물을 제외하는 신고 대상 SQL 조건.
         * @details 초기화 후 참조를 다시 대입하지 않는 멤버이다.
         */
        private final String reportableSource;

        /**
         * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
         * @brief 신고 대상별 SQL 조회 범위 객체의 초기 상태와 의존 객체를 설정한다.
         * @details 선언된 값을 사용하며 구현 소스의 반환·대입 절차를 따른다.
         * @param label 사용자에게 표시할 이름.
         * @param source 주입받는 데이터 소스 또는 조회 SQL 조각.
         * @param ownerColumn 신고 대상 작성자 컬럼.
         */
        Target(String label, String source, String ownerColumn) {
            this.label = label;
            this.source = source;
            this.reportableSource = source + " AND " + ownerColumn + " <> ?";
        }
        /**
         * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
         * @brief 신고 대상별 SQL 조회 범위: 표시 이름을 반환한다.
         * @details 선언된 값을 사용하며 구현 소스의 반환·대입 절차를 따른다.
         * @return 열거값 생성 시 저장한 한국어 표시 이름.
         */
        public String getLabel() { return label; }
    }

    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief REASONS: 허용하는 신고 사유 목록.
     * @details 초기화 후 참조를 다시 대입하지 않는 멤버이다.
     */
    private static final List<String> REASONS = Arrays.asList("욕설·비방", "광고·도배", "개인정보 노출", "기타");
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief db: SQL을 실행하는 JDBC 도우미.
     * @details 초기화 후 참조를 다시 대입하지 않는 멤버이다.
     */
    private final JdbcTemplate db;

    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief 콘텐츠 신고와 원문 조회 객체의 초기 상태와 의존 객체를 설정한다.
     * @details 선언된 값을 사용하며 구현 소스의 반환·대입 절차를 따른다.
     * @param dataSource DB 연결을 제공하는 데이터 소스.
     */
    public ContentReportController(DataSource dataSource) {
        db = new JdbcTemplate(dataSource);
    }

    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief 콘텐츠 신고와 원문 조회: 신고할 대상과 신고 사유를 화면에 전달한다.
     * @details Spring 요청 매핑: \@GetMapping("/reports/{target}/{id}") . 본문에서 호출하는 주요 처리: model.containsAttribute, db.queryForObject, principal.getName, model.addAttribute. 조건 분기 1개가 있으며 분기별 반환식과 예외는 메서드 상세 및 구현 소스를 참조한다. JdbcTemplate을 통해 SQL을 직접 실행한다. MyBatis Mapper를 거치지 않는다.
     * @param target 신고 대상 종류.
     * @param id 대상 식별번호.
     * @param principal 현재 인증 주체.
     * @param model JSP 렌더링에 전달할 모델.
     * @return 처리 결과의 JSP 뷰 이름 또는 redirect:로 시작하는 리다이렉트 경로. 조건별 경로는 아래 반환식을 참조한다.
     */
    @GetMapping("/reports/{target}/{id}")
    public String form(@PathVariable("target") Target target, @PathVariable("id") long id, Principal principal, Model model) {
        if (!model.containsAttribute("finished") && db.queryForObject("SELECT COUNT(*)" + target.reportableSource,
                Integer.class, id, principal.getName()) == 0) {
            model.addAttribute("notice", "본인이 작성했거나 존재하지 않는 글은 신고할 수 없습니다.");
            model.addAttribute("finished", true);
        }
        model.addAttribute("target", target);
        model.addAttribute("id", id);
        model.addAttribute("reasons", REASONS);
        return "report-form";
    }

    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief 콘텐츠 신고와 원문 조회: 신고 입력을 검증하고 중복을 처리하여 저장한다.
     * @details Spring 요청 매핑: \@PostMapping("/reports/{target}/{id}") . 본문에서 호출하는 주요 처리: detail.trim, REASONS.contains, "\uae30\ud0c0".equals, detail.isEmpty, detail.length, db.update, target.name, principal.getName 등. 조건 분기 1개가 있으며 분기별 반환식과 예외는 메서드 상세 및 구현 소스를 참조한다. JdbcTemplate을 통해 SQL을 직접 실행한다. MyBatis Mapper를 거치지 않는다.
     * @param target 신고 대상 종류.
     * @param id 대상 식별번호.
     * @param reason 선택한 신고 사유.
     * @param detail 기타 신고 사유 상세 입력.
     * @param principal 현재 인증 주체.
     * @param flash 리다이렉트 일회성 메시지 전달 객체.
     * @return 처리 결과의 JSP 뷰 이름 또는 redirect:로 시작하는 리다이렉트 경로. 조건별 경로는 아래 반환식을 참조한다.
     */
    @PostMapping("/reports/{target}/{id}")
    public String submit(@PathVariable("target") Target target, @PathVariable("id") long id,
            @RequestParam("reason") String reason, @RequestParam(value="detail", defaultValue="") String detail,
            Principal principal, RedirectAttributes flash) {
        detail = detail.trim();
        String message;
        if (!REASONS.contains(reason) || ("기타".equals(reason) && (detail.isEmpty() || detail.length() > 500))) {
            message = "신고 사유를 선택하고 기타 내용은 1~500자로 입력해 주세요.";
        } else {
            try {
                int count = db.update("INSERT INTO tbl_content_report (report_id,target_type,target_id,reporter,reason,detail)"
                        + " SELECT seq_content_report.NEXTVAL,?,?,?,?,? FROM dual WHERE EXISTS (SELECT 1"
                        + target.reportableSource + ")", target.name(), id, principal.getName(), reason,
                        "기타".equals(reason) ? detail : "", id, principal.getName());
                message = count == 1 ? "신고가 접수되었습니다." : "본인이 작성했거나 존재하지 않는 글은 신고할 수 없습니다.";
            } catch (DuplicateKeyException e) {
                message = "이미 신고한 글입니다.";
            }
            flash.addFlashAttribute("finished", true);
        }
        flash.addFlashAttribute("notice", message);
        return "redirect:/reports/" + target.name() + "/" + id;
    }

    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief 콘텐츠 신고와 원문 조회: 조건에 맞는 목록을 조회한다.
     * @details Spring 요청 매핑: \@GetMapping("/admin/reports") . 본문에서 호출하는 주요 처리: model.addAttribute, db.queryForList, Target.values, t.name. JdbcTemplate을 통해 SQL을 직접 실행한다. MyBatis Mapper를 거치지 않는다.
     * @param model JSP 렌더링에 전달할 모델.
     * @return 처리 결과의 JSP 뷰 이름 또는 redirect:로 시작하는 리다이렉트 경로. 조건별 경로는 아래 반환식을 참조한다.
     */
    @GetMapping("/admin/reports")
    public String list(Model model) {
        model.addAttribute("reports", db.queryForList("SELECT report_id,target_type,target_id,reporter,reason,detail, TO_CHAR(regdate, 'YYYY-MM-DD HH24:MI:SS') regdate"
                + " FROM tbl_content_report ORDER BY report_id DESC"));
        for (Target t : Target.values()) model.addAttribute(t.name(), t.label);
        return "admin-reports";
    }

    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief 콘텐츠 신고와 원문 조회: 신고 원문 위치를 계산하거나 원문 화면을 구성한다.
     * @details Spring 요청 매핑: \@GetMapping("/admin/reports/{target}/{id}") . 본문에서 호출하는 주요 처리: db.queryForObject, db.queryForList, rows.isEmpty, rows.get, row.get, model.addAttribute. 조건 분기 5개가 있으며 분기별 반환식과 예외는 메서드 상세 및 구현 소스를 참조한다. JdbcTemplate을 통해 SQL을 직접 실행한다. MyBatis Mapper를 거치지 않는다.
     * @param target 신고 대상 종류.
     * @param id 대상 식별번호.
     * @param model JSP 렌더링에 전달할 모델.
     * @return 처리 결과의 JSP 뷰 이름 또는 redirect:로 시작하는 리다이렉트 경로. 조건별 경로는 아래 반환식을 참조한다.
     */
    @GetMapping("/admin/reports/{target}/{id}")
    public String original(@PathVariable("target") Target target, @PathVariable("id") long id, Model model) {
        if (target == Target.BOARD && db.queryForObject("SELECT COUNT(*)" + target.source, Integer.class, id) > 0)
            return "redirect:/board/get?bno=" + id;
        if (target == Target.REPLY || target == Target.MENU) {
            boolean reply = target == Target.REPLY;
            String positions = reply
                    ? "SELECT rno id, bno parent_id, ROW_NUMBER() OVER (ORDER BY rno) rn FROM tbl_reply"
                      + " WHERE bno = (SELECT bno FROM tbl_reply WHERE rno = ?) AND rno > 0"
                    : "SELECT r.review_id id, r.menu_id parent_id, ROW_NUMBER() OVER (ORDER BY r.regdate DESC, r.review_id DESC) rn"
                      + " FROM tbl_menu_review r JOIN tbl_member m ON m.userid = r.userid WHERE r.is_deleted = 0"
                      + " AND r.menu_id = (SELECT menu_id FROM tbl_menu_review WHERE review_id = ?)";
            List<Map<String,Object>> rows = db.queryForList("SELECT parent_id, CEIL(rn / 10) page_no FROM ("
                    + positions + ") WHERE id = ?", id, id);
            if (!rows.isEmpty()) {
                Map<String,Object> row = rows.get(0);
                return reply ? "redirect:/board/get?bno=" + row.get("PARENT_ID") + "&replyPage=" + row.get("PAGE_NO") + "#reply-" + id
                        : "redirect:/menu/" + row.get("PARENT_ID") + "?page=" + row.get("PAGE_NO") + "#review-" + id;
            }
        } else if (target == Target.DAILY) {
            String title = "TO_CHAR(serve_date,'YYYY-MM-DD') || CASE meal_time WHEN 'BREAKFAST' THEN ' 조식' ELSE ' 중식' END";
            List<Map<String,Object>> rows = db.queryForList("SELECT " + title
                    + " title, userid, star_score, review_text" + target.source, id);
            if (!rows.isEmpty()) model.addAttribute("original", rows.get(0));
        }
        model.addAttribute("target", target);
        return "admin-report-original";
    }
}
