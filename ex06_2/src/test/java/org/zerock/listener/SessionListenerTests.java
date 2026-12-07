package org.zerock.listener;

import static org.junit.Assert.*;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import javax.servlet.ServletContextEvent;
import javax.servlet.http.HttpSessionEvent;
import org.junit.Test;
import org.springframework.mock.web.MockHttpSession;
import org.springframework.mock.web.MockServletContext;

/**
 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
 * @brief SessionListener 관련 동작을 검증하는 테스트 또는 테스트 보조 클래스
 * @details 패키지 org.zerock.listener. 테스트 소스에 선언되어 있다.
 */
public class SessionListenerTests {
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief countsLiveSessionsWithoutCountingIdChangesAsNewVisitors 시나리오의 결과와 예외를 검증한다.
     * @details 본문에서 호출하는 주요 처리: listener.contextInitialized, listener.sessionCreated, session.changeSessionId, assertEquals, SessionListener.getActiveUserCnt, listener.sessionDestroyed. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.
     */
    @Test public void countsLiveSessionsWithoutCountingIdChangesAsNewVisitors() {
        MockServletContext context = new MockServletContext();
        SessionListener listener = new SessionListener();
        listener.contextInitialized(new ServletContextEvent(context));
        MockHttpSession session = new MockHttpSession(context);
        HttpSessionEvent event = new HttpSessionEvent(session);
        listener.sessionCreated(event);
        session.changeSessionId();
        assertEquals(1, SessionListener.getActiveUserCnt(context));
        listener.sessionDestroyed(event);
        assertEquals(0, SessionListener.getActiveUserCnt(context));
        listener.sessionDestroyed(event);
        assertEquals(0, SessionListener.getActiveUserCnt(context));
    }

    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief concurrentSessionsRemainAccurateAndContextsAreIsolated 시나리오의 결과와 예외를 검증한다.
     * @details 본문에서 호출하는 주요 처리: listener.contextInitialized, Executors.newFixedThreadPool, events.add, work.add, pool.submit, listener.sessionCreated, future.get, assertEquals 등. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.
     * @throws Exception 본문의 해당 예외 발생 조건 또는 호출한 처리에서 이 예외가 전파될 때.
     */
    @Test public void concurrentSessionsRemainAccurateAndContextsAreIsolated() throws Exception {
        MockServletContext context = new MockServletContext();
        MockServletContext other = new MockServletContext();
        SessionListener listener = new SessionListener();
        listener.contextInitialized(new ServletContextEvent(context));
        listener.contextInitialized(new ServletContextEvent(other));
        ExecutorService pool = Executors.newFixedThreadPool(4);
        try {
            List<Future<?>> work = new ArrayList<>();
            List<HttpSessionEvent> events = new ArrayList<>();
            for (int i = 0; i < 100; i++) {
                HttpSessionEvent event = new HttpSessionEvent(new MockHttpSession(context));
                events.add(event);
                work.add(pool.submit(() -> listener.sessionCreated(event)));
            }
            for (Future<?> future : work) future.get();
            assertEquals(100, SessionListener.getActiveUserCnt(context));
            assertEquals(0, SessionListener.getActiveUserCnt(other));
            work.clear();
            for (HttpSessionEvent event : events) work.add(pool.submit(() -> listener.sessionDestroyed(event)));
            for (Future<?> future : work) future.get();
            assertEquals(0, SessionListener.getActiveUserCnt(context));
        } finally {
            pool.shutdownNow();
        }
    }
}
