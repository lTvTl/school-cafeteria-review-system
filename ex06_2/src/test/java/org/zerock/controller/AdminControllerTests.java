package org.zerock.controller;

import static org.junit.Assert.*;
import java.util.Map;
import javax.servlet.ServletContextEvent;
import javax.servlet.http.HttpSessionEvent;
import org.junit.Test;
import org.springframework.mock.web.MockHttpServletRequest;
import org.springframework.mock.web.MockHttpServletResponse;
import org.springframework.mock.web.MockHttpSession;
import org.springframework.mock.web.MockServletContext;
import org.springframework.ui.ExtendedModelMap;
import org.zerock.listener.SessionListener;

/**
 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
 * @brief AdminController 관련 동작을 검증하는 테스트 또는 테스트 보조 클래스
 * @details 패키지 org.zerock.controller. 테스트 소스에 선언되어 있다.
 */
public class AdminControllerTests {
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief pageAndStatusUseCurrentSessionCountAndRealMemoryUsage 시나리오의 결과와 예외를 검증한다.
     * @details 본문에서 호출하는 주요 처리: listener.contextInitialized, listener.sessionCreated, request.setSession, assertEquals, controller.admin, model.get, controller.status, response.getHeader 등. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.
     */
    @Test public void pageAndStatusUseCurrentSessionCountAndRealMemoryUsage() {
        MockServletContext context = new MockServletContext();
        SessionListener listener = new SessionListener();
        listener.contextInitialized(new ServletContextEvent(context));
        MockHttpSession session = new MockHttpSession(context);
        listener.sessionCreated(new HttpSessionEvent(session));
        MockHttpServletRequest request = new MockHttpServletRequest(context);
        request.setSession(session);
        MockHttpServletResponse response = new MockHttpServletResponse();
        AdminController controller = new AdminController();
        ExtendedModelMap model = new ExtendedModelMap();
        assertEquals("admin", controller.admin(request, response, model));
        assertEquals(1, model.get("activeUserCnt"));
        Map<String, Object> status = controller.status(request, response);
        assertEquals("no-store", response.getHeader("Cache-Control"));
        assertEquals(1, status.get("activeUserCnt"));
        double usage = (Double) status.get("memoryUsage");
        assertTrue(usage >= 0 && usage <= 100);
        assertEquals(usage >= 90 ? "BUSY" : "NORMAL", status.get("serverStatus"));
        assertEquals(3, status.size());
    }
}
