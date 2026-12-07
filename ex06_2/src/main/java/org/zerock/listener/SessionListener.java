package org.zerock.listener;

import java.util.concurrent.atomic.AtomicInteger;
import javax.servlet.ServletContext;
import javax.servlet.ServletContextEvent;
import javax.servlet.ServletContextListener;
import javax.servlet.http.HttpSessionEvent;
import javax.servlet.http.HttpSessionListener;

/**
 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
 * @brief 애플리케이션별 활성 세션 집계 기능을 담당하는 클래스
 * @details 패키지 org.zerock.listener. 운영 소스에 선언되어 있다. 구현 인터페이스: ServletContextListener, HttpSessionListener.
 */
public class SessionListener implements ServletContextListener, HttpSessionListener {
	/**
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @brief 애플리케이션별 활성 세션 집계: 컨텍스트의 활성 세션 계수를 준비한다.
	 * @details 본문에서 호출하는 주요 처리: event.getServletContext().setAttribute, event.getServletContext.
	 * @param event 서블릿 컨텍스트 또는 세션 수명주기 이벤트.
	 */
	@Override
	public void contextInitialized(ServletContextEvent event) {
		event.getServletContext().setAttribute("activeUserCnt", new AtomicInteger());
	}

	/**
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @brief 애플리케이션별 활성 세션 집계: 새 세션을 활성 세션 집계에 반영한다.
	 * @details 본문에서 호출하는 주요 처리: counter(event.getSession().getServletContext()).incrementAndGet, counter, event.getSession().getServletContext, event.getSession.
	 * @param event 서블릿 컨텍스트 또는 세션 수명주기 이벤트.
	 */
	@Override
	public void sessionCreated(HttpSessionEvent event) {
		counter(event.getSession().getServletContext()).incrementAndGet();
	}

	/**
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @brief 애플리케이션별 활성 세션 집계: 만료된 세션을 활성 세션 집계에서 제외한다.
	 * @details 본문에서 호출하는 주요 처리: counter(event.getSession().getServletContext()).updateAndGet, counter, event.getSession().getServletContext, event.getSession, Math.max.
	 * @param event 서블릿 컨텍스트 또는 세션 수명주기 이벤트.
	 */
	@Override
	public void sessionDestroyed(HttpSessionEvent event) {
		counter(event.getSession().getServletContext()).updateAndGet(count -> Math.max(0, count - 1));
	}

	/**
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @brief 애플리케이션별 활성 세션 집계: 현재 컨텍스트의 활성 세션 개수를 반환한다.
	 * @details 본문에서 호출하는 주요 처리: counter, count.get.
	 * @param context 세션 집계값을 보관할 서블릿 컨텍스트.
	 * @return 해당 서블릿 컨텍스트에 현재 살아 있는 HTTP 세션 수. 실제 사람 수와 동일하지 않다.
	 */
	public static int getActiveUserCnt(ServletContext context) {
		AtomicInteger count = counter(context);
		return count == null ? 0 : count.get();
	}

	/**
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @brief 애플리케이션별 활성 세션 집계: 컨텍스트에 보관된 원자적 세션 계수를 얻는다.
	 * @details 본문에서 호출하는 주요 처리: context.getAttribute.
	 * @param context 세션 집계값을 보관할 서블릿 컨텍스트.
	 * @return counter 처리 데이터(AtomicInteger) 결과. 구체적인 반환식은 메서드 상세에 기록한다.
	 */
	private static AtomicInteger counter(ServletContext context) {
		return (AtomicInteger) context.getAttribute("activeUserCnt");
	}

	/**
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @brief 애플리케이션별 활성 세션 집계: 컨텍스트 종료 콜백을 처리한다.
	 * @details 선언된 값을 사용하며 구현 소스의 반환·대입 절차를 따른다.
	 * @param event 서블릿 컨텍스트 또는 세션 수명주기 이벤트.
	 */
	@Override
	public void contextDestroyed(ServletContextEvent event) {
		// Keep the counter available while the container destroys remaining sessions.
	}
}
