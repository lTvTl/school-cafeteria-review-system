package org.zerock.security;

import java.io.IOException;
import javax.servlet.*;
import javax.servlet.http.*;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.filter.OncePerRequestFilter;
import org.zerock.service.UserManagementService;

/**
 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
 * @brief 회수된 관리자 권한의 세션 무효화 기능을 담당하는 클래스
 * @details 패키지 org.zerock.security. 운영 소스에 선언되어 있다. 상위 타입 OncePerRequestFilter.
 * @see org.zerock.service.UserManagementService
 */
public class AdminRoleRefreshFilter extends OncePerRequestFilter {
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief users: 회원 권한 조회·변경 서비스.
     * @details 초기화 후 참조를 다시 대입하지 않는 멤버이다.
     */
    private final UserManagementService users;
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief 회수된 관리자 권한의 세션 무효화 객체의 초기 상태와 의존 객체를 설정한다.
     * @details 선언된 값을 사용하며 구현 소스의 반환·대입 절차를 따른다.
     * @param users 회원 권한 조회·변경 서비스.
     */
    public AdminRoleRefreshFilter(UserManagementService users) { this.users = users; }

    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief 회수된 관리자 권한의 세션 무효화: 정적 리소스 요청의 필터 제외 여부를 반환한다.
     * @details 본문에서 호출하는 주요 처리: request.getServletPath().startsWith, request.getServletPath.
     * @param request 현재 HTTP 요청.
     * @return 본문의 비교·검사 조건을 만족하면 true, 만족하지 않으면 false.
     */
    @Override
    protected boolean shouldNotFilter(HttpServletRequest request) {
        return request.getServletPath().startsWith("/resources/");
    }

    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief 회수된 관리자 권한의 세션 무효화: 회수된 관리자 권한을 검사하고 요청을 이어 처리한다.
     * @details 본문에서 호출하는 주요 처리: SecurityContextHolder.getContext().getAuthentication, SecurityContextHolder.getContext, auth.getAuthorities().stream().anyMatch, auth.getAuthorities().stream, auth.getAuthorities, "ROLE_ADMIN".equals, a.getAuthority, users.isAdmin 등. 조건 분기 2개가 있으며 분기별 반환식과 예외는 메서드 상세 및 구현 소스를 참조한다. 현재 스레드의 Spring Security 인증 컨텍스트를 사용한다.
     * @param request 현재 HTTP 요청.
     * @param response 현재 HTTP 응답.
     * @param chain 다음 보안·서블릿 필터 체인.
     * @throws ServletException 본문의 해당 예외 발생 조건 또는 호출한 처리에서 이 예외가 전파될 때.
     * @throws IOException 본문의 해당 예외 발생 조건 또는 호출한 처리에서 이 예외가 전파될 때.
     */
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
