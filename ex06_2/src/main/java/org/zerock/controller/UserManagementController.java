package org.zerock.controller;

import java.security.Principal;
import java.util.List;
import java.util.Map;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import org.zerock.service.UserManagementService;

/**
 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
 * @brief 회원 권한과 작성 제한 요청을 처리하는 컨트롤러
 * @details 패키지 org.zerock.controller. 운영 소스에 선언되어 있다.
 * @see org.zerock.service.UserManagementService
 */
@Controller
@RequestMapping("/admin/users")
@PreAuthorize("hasRole('ROLE_ADMIN')")
public class UserManagementController {
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief users: 회원 권한 조회·변경 서비스.
     * @details 초기화 후 참조를 다시 대입하지 않는 멤버이다.
     */
    private final UserManagementService users;
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief 회원 권한과 작성 제한 객체의 초기 상태와 의존 객체를 설정한다.
     * @details 선언된 값을 사용하며 구현 소스의 반환·대입 절차를 따른다.
     * @param users 회원 권한 조회·변경 서비스.
     */
    public UserManagementController(UserManagementService users) { this.users = users; }

    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief 회원 권한과 작성 제한: 조건에 맞는 목록을 조회한다.
     * @details Spring 요청 매핑: \@GetMapping . 본문에서 호출하는 주요 처리: Math.max, users.list, q.trim, model.addAttribute, rows.subList, Math.min, rows.size, principal.getName.
     * @param q 회원 검색어.
     * @param page 요청 또는 응답 페이지 번호.
     * @param model JSP 렌더링에 전달할 모델.
     * @param principal 현재 인증 주체.
     * @return 처리 결과의 JSP 뷰 이름 또는 redirect:로 시작하는 리다이렉트 경로. 조건별 경로는 아래 반환식을 참조한다.
     */
    @GetMapping
    public String list(@RequestParam(value="q", defaultValue="") String q,
            @RequestParam(value="page", defaultValue="1") int page, Model model, Principal principal) {
        page = Math.max(1, page);
        List<Map<String,Object>> rows = users.list(q.trim(), page);
        model.addAttribute("users", rows.subList(0, Math.min(rows.size(), 20)));
        model.addAttribute("more", rows.size() > 20);
        model.addAttribute("page", page);
        model.addAttribute("q", q);
        model.addAttribute("actor", principal.getName());
        return "admin-users";
    }

    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief 회원 권한과 작성 제한: 데이터를 갱신한다.
     * @details Spring 요청 매핑: \@PostMapping . 본문에서 호출하는 주요 처리: "admin".equals, "user".equals, users.update, principal.getName, flash.addAttribute, flash.addFlashAttribute. 조건 분기 1개가 있으며 분기별 반환식과 예외는 메서드 상세 및 구현 소스를 참조한다.
     * @param userid 회원 식별 아이디.
     * @param role 요청한 회원 권한.
     * @param board 게시글 작성 제한 요청값.
     * @param reply 댓글 작성 제한 요청값.
     * @param review 리뷰 작성 제한 요청값.
     * @param q 회원 검색어.
     * @param page 요청 또는 응답 페이지 번호.
     * @param principal 현재 인증 주체.
     * @param flash 리다이렉트 일회성 메시지 전달 객체.
     * @return 처리 결과의 JSP 뷰 이름 또는 redirect:로 시작하는 리다이렉트 경로. 조건별 경로는 아래 반환식을 참조한다.
     * @throws org.springframework.web.server.ResponseStatusException 본문의 해당 예외 발생 조건 또는 호출한 처리에서 이 예외가 전파될 때.
     */
    @PostMapping
    public String update(@RequestParam("userid") String userid, @RequestParam("role") String role,
            @RequestParam(value="board", defaultValue="false") boolean board,
            @RequestParam(value="reply", defaultValue="false") boolean reply,
            @RequestParam(value="review", defaultValue="false") boolean review,
            @RequestParam(value="q", defaultValue="") String q, @RequestParam(value="page", defaultValue="1") int page,
            Principal principal, RedirectAttributes flash) {
        if (!"admin".equals(role) && !"user".equals(role))
            throw new org.springframework.web.server.ResponseStatusException(org.springframework.http.HttpStatus.BAD_REQUEST);
        users.update(principal.getName(), userid, "admin".equals(role), board, reply, review);
        flash.addAttribute("q", q);
        flash.addAttribute("page", page);
        flash.addFlashAttribute("notice", userid + " 계정 설정을 저장했습니다.");
        return "redirect:/admin/users";
    }
}
