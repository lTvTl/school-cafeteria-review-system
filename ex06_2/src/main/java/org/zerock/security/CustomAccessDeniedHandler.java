package org.zerock.security;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.web.access.AccessDeniedHandler;

import lombok.extern.log4j.Log4j;

/**
 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
 * @brief 인가 실패 리다이렉트 기능을 담당하는 클래스
 * @details 패키지 org.zerock.security. 운영 소스에 선언되어 있다. 구현 인터페이스: AccessDeniedHandler.
 */
@Log4j
public class CustomAccessDeniedHandler implements AccessDeniedHandler {

  /**
   * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
   * @brief 인가 실패 리다이렉트: 접근 거부 요청을 오류 화면으로 이동시킨다.
   * @details 본문에서 호출하는 주요 처리: response.sendRedirect.
   * @param request 현재 HTTP 요청.
   * @param response 현재 HTTP 응답.
   * @param accessException 인가 실패 예외.
   * @throws IOException 본문의 해당 예외 발생 조건 또는 호출한 처리에서 이 예외가 전파될 때.
   * @throws ServletException 본문의 해당 예외 발생 조건 또는 호출한 처리에서 이 예외가 전파될 때.
   */
  @Override
  public void handle(HttpServletRequest request, 
      HttpServletResponse response, AccessDeniedException accessException)
      throws IOException, ServletException {

    log.error("Access Denied Handler");

    log.error("Redirect....");

    response.sendRedirect(request.getContextPath() + "/accessError");

  }

}
