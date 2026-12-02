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

@Controller
public class ContentReportController {
    public enum Target {
        REPLY("자유게시판 댓글", " FROM tbl_reply WHERE rno = ?", "replyer"),
        BOARD("자유게시판 글", " FROM tbl_board WHERE bno = ?", "writer"),
        MENU("메뉴별 리뷰", " FROM tbl_menu_review WHERE review_id = ? AND is_deleted = 0", "userid"),
        DAILY("오늘의 학식 리뷰", " FROM tbl_daily_review WHERE daily_review_id = ?", "userid");

        private final String label;
        private final String source;

        private final String reportableSource;

        Target(String label, String source, String ownerColumn) {
            this.label = label;
            this.source = source;
            this.reportableSource = source + " AND " + ownerColumn + " <> ?";
        }
        public String getLabel() { return label; }
    }

    private static final List<String> REASONS = Arrays.asList("욕설·비방", "광고·도배", "개인정보 노출", "기타");
    private final JdbcTemplate db;

    public ContentReportController(DataSource dataSource) {
        db = new JdbcTemplate(dataSource);
    }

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

    @GetMapping("/admin/reports")
    public String list(Model model) {
        model.addAttribute("reports", db.queryForList("SELECT report_id,target_type,target_id,reporter,reason,detail, TO_CHAR(regdate, 'YYYY-MM-DD HH24:MI:SS') regdate"
                + " FROM tbl_content_report ORDER BY report_id DESC"));
        for (Target t : Target.values()) model.addAttribute(t.name(), t.label);
        return "admin-reports";
    }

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
