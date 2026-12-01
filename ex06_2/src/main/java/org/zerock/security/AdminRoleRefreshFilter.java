package org.zerock.security;

import java.io.IOException;
import javax.servlet.*;
import javax.servlet.http.*;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.filter.OncePerRequestFilter;
import org.zerock.service.UserManagementService;

public class AdminRoleRefreshFilter extends OncePerRequestFilter {
    private final UserManagementService users;
    public AdminRoleRefreshFilter(UserManagementService users) { this.users = users; }

    @Override
    protected boolean shouldNotFilter(HttpServletRequest request) {
        return request.getServletPath().startsWith("/resources/");
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain chain)
            throws ServletException, IOException {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth != null && auth.getAuthorities().stream().anyMatch(a -> "ROLE_ADMIN".equals(a.getAuthority()))
                && !users.isAdmin(auth.getName())) {
            SecurityContextHolder.clearContext();
            HttpSession session = request.getSession(false);
            if (session != null) session.invalidate();
            response.sendRedirect(request.getContextPath() + "/customLogin");
            return;
        }
        chain.doFilter(request, response);
    }
}
