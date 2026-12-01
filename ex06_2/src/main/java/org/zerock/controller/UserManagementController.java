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

@Controller
@RequestMapping("/admin/users")
@PreAuthorize("hasRole('ROLE_ADMIN')")
public class UserManagementController {
    private final UserManagementService users;
    public UserManagementController(UserManagementService users) { this.users = users; }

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
