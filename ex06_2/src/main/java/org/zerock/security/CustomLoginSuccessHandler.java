package org.zerock.security;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.security.core.Authentication;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;

import lombok.extern.log4j.Log4j;

/**
 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
 * @brief 인증 성공 후 권한별 이동 기능을 담당하는 클래스
 * @details 패키지 org.zerock.security. 운영 소스에 선언되어 있다. 구현 인터페이스: AuthenticationSuccessHandler.
 */
@Log4j
public class CustomLoginSuccessHandler implements AuthenticationSuccessHandler {

	/**
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @brief 인증 성공 후 권한별 이동: 인증 성공 권한에 따라 리다이렉트한다.
	 * @details 본문에서 호출하는 주요 처리: auth.getAuthorities().forEach, auth.getAuthorities, roleNames.add, authority.getAuthority, roleNames.contains, response.sendRedirect. 조건 분기 2개가 있으며 분기별 반환식과 예외는 메서드 상세 및 구현 소스를 참조한다.
	 * @param request 현재 HTTP 요청.
	 * @param response 현재 HTTP 응답.
	 * @param auth 회원 권한 코드.
	 * @throws IOException 본문의 해당 예외 발생 조건 또는 호출한 처리에서 이 예외가 전파될 때.
	 * @throws ServletException 본문의 해당 예외 발생 조건 또는 호출한 처리에서 이 예외가 전파될 때.
	 */
	@Override
	public void onAuthenticationSuccess(HttpServletRequest request, HttpServletResponse response, Authentication auth)
			throws IOException, ServletException {

		log.warn("Login Success");

		List<String> roleNames = new ArrayList<>();

		auth.getAuthorities().forEach(authority -> {

			roleNames.add(authority.getAuthority());

		});

		log.warn("ROLE NAMES: " + roleNames);

		if (roleNames.contains("ROLE_ADMIN")) {

			response.sendRedirect(request.getContextPath() + "/sample/admin");
			return;
		}

		if (roleNames.contains("ROLE_MEMBER")) {

			response.sendRedirect(request.getContextPath() + "/sample/member");
			return;
		}

		response.sendRedirect(request.getContextPath() + "/");
	}
}


