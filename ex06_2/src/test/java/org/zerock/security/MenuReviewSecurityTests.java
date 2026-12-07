package org.zerock.security;

import static org.junit.Assert.*;
import java.lang.reflect.Proxy;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.servlet.Filter;
import javax.sql.DataSource;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.springframework.beans.factory.xml.XmlBeanDefinitionReader;
import org.springframework.context.annotation.AnnotationConfigUtils;
import org.springframework.mock.web.*;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.AuthorityUtils;
import org.springframework.security.core.context.SecurityContextImpl;
import org.springframework.security.web.context.HttpSessionSecurityContextRepository;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.security.web.csrf.HttpSessionCsrfTokenRepository;
import org.springframework.web.context.support.GenericWebApplicationContext;
import org.zerock.mapper.MemberMapper;

/**
 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
 * @brief MenuReviewSecurity 관련 동작을 검증하는 테스트 또는 테스트 보조 클래스
 * @details 패키지 org.zerock.security. 테스트 소스에 선언되어 있다.
 */
public class MenuReviewSecurityTests {
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief context: 세션 집계값을 보관할 서블릿 컨텍스트.
     */
    private GenericWebApplicationContext context;
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief filter: filter 테스트 상태 또는 검증 입력(Filter).
     */
    private Filter filter;

    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief MenuReviewSecurityTests: setUp에서 테스트 실행에 필요한 상태와 의존 객체를 준비한다.
     * @details 본문에서 호출하는 주요 처리: AnnotationConfigUtils.registerAnnotationConfigProcessors, context.getBeanFactory().registerSingleton, context.getBeanFactory, Proxy.newProxyInstance, DataSource.class.getClassLoader, MemberMapper.class.getClassLoader, context.refresh, context.getBean. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.
     * @throws AssertionError 본문의 해당 예외 발생 조건 또는 호출한 처리에서 이 예외가 전파될 때.
     */
    @Before public void setUp() {
        context = new GenericWebApplicationContext(new MockServletContext());
        AnnotationConfigUtils.registerAnnotationConfigProcessors(context);
        context.getBeanFactory().registerSingleton("dataSource", Proxy.newProxyInstance(
            DataSource.class.getClassLoader(), new Class<?>[]{DataSource.class},
            (proxy, method, args) -> { throw new AssertionError("No database access expected"); }));
        context.getBeanFactory().registerSingleton("memberMapper", Proxy.newProxyInstance(
            MemberMapper.class.getClassLoader(), new Class<?>[]{MemberMapper.class},
            (proxy, method, args) -> { throw new AssertionError("No member query expected"); }));
        new XmlBeanDefinitionReader(context).loadBeanDefinitions("file:src/main/webapp/WEB-INF/spring/security-context.xml");
        context.refresh();
        filter = context.getBean("springSecurityFilterChain", Filter.class);
    }
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief MenuReviewSecurityTests: close에서 테스트 실행 후 상태 또는 자원을 정리한다.
     * @details 본문에서 호출하는 주요 처리: context.close. 조건 분기 1개가 있으며 분기별 반환식과 예외는 메서드 상세 및 구현 소스를 참조한다. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.
     */
    @After public void close() { if (context != null) context.close(); }

    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief MenuReviewSecurityTests: request에서 선언된 입력에 대한 처리 절차를 수행한다.
     * @details 본문에서 호출하는 주요 처리: request.setServletPath, request.setSession, request.getSession().setAttribute, request.getSession, AuthorityUtils.createAuthorityList, repository.generateToken, repository.saveToken, request.setParameter 등. 조건 분기 2개가 있으며 분기별 반환식과 예외는 메서드 상세 및 구현 소스를 참조한다. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.
     * @param path path 테스트 상태 또는 검증 입력(String).
     * @param loggedIn loggedIn 테스트 상태 또는 검증 입력(boolean).
     * @param csrf csrf 테스트 상태 또는 검증 입력(boolean).
     * @return MockHttpServletRequest 형태의 테스트 보조 결과. 분기별 반환식은 구현 소스를 참조한다.
     */
    private MockHttpServletRequest request(String path, boolean loggedIn, boolean csrf) {
        MockHttpServletRequest request = new MockHttpServletRequest("POST", path);
        request.setServletPath(path);
        request.setSession(new MockHttpSession());
        if (loggedIn) request.getSession().setAttribute(HttpSessionSecurityContextRepository.SPRING_SECURITY_CONTEXT_KEY,
            new SecurityContextImpl(new UsernamePasswordAuthenticationToken("alice", "unused", AuthorityUtils.createAuthorityList("ROLE_USER"))));
        if (csrf) {
            HttpSessionCsrfTokenRepository repository = new HttpSessionCsrfTokenRepository();
            CsrfToken token = repository.generateToken(request);
            repository.saveToken(token, request, new MockHttpServletResponse());
            request.setParameter(token.getParameterName(), token.getToken());
        }
        return request;
    }
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief anonymousCannotReachAnyWriteEndpoint 시나리오의 결과와 예외를 검증한다.
     * @details 본문에서 호출하는 주요 처리: filter.doFilter, request, reached.set, assertFalse, reached.get, assertEquals, response.getStatus, assertTrue 등. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.
     * @throws Exception 본문의 해당 예외 발생 조건 또는 호출한 처리에서 이 예외가 전파될 때.
     */
    @Test public void anonymousCannotReachAnyWriteEndpoint() throws Exception {
        for (String path : new String[]{"/menu/1/reviews", "/menu/1/reviews/1/modify", "/menu/1/reviews/1/remove", "/daily-reviews", "/daily-reviews/1/modify", "/daily-reviews/1/remove", "/menu/1/bookmark/add", "/menu/1/bookmark/remove"}) {
            AtomicBoolean reached = new AtomicBoolean(); MockHttpServletResponse response = new MockHttpServletResponse();
            filter.doFilter(request(path, false, true), response, (req, res) -> reached.set(true));
            assertFalse(reached.get()); assertEquals(302, response.getStatus());
            assertTrue(response.getRedirectedUrl().endsWith("/customLogin"));
        }
    }
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief authenticatedWriteRequiresCsrf 시나리오의 결과와 예외를 검증한다.
     * @details 본문에서 호출하는 주요 처리: filter.doFilter, request, reached.set, assertFalse, reached.get, assertEquals, response.getStatus, response.getRedirectedUrl 등. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.
     * @throws Exception 본문의 해당 예외 발생 조건 또는 호출한 처리에서 이 예외가 전파될 때.
     */
    @Test public void authenticatedWriteRequiresCsrf() throws Exception {
        for (String path : new String[]{"/menu/1/reviews", "/menu/1/reviews/1/modify", "/menu/1/reviews/1/remove", "/daily-reviews", "/daily-reviews/1/modify", "/daily-reviews/1/remove", "/menu/1/bookmark/add", "/menu/1/bookmark/remove"}) {
            AtomicBoolean reached = new AtomicBoolean(); MockHttpServletResponse response = new MockHttpServletResponse();
            filter.doFilter(request(path, true, false), response, (req, res) -> reached.set(true));
            assertFalse(reached.get()); assertEquals(302, response.getStatus());
            assertEquals("/accessError", response.getRedirectedUrl());
            filter.doFilter(request(path, true, true), new MockHttpServletResponse(), (req, res) -> reached.set(true));
            assertTrue(reached.get());
        }
    }

    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief adminRoutesRejectAnonymousAndRegularMembers 시나리오의 결과와 예외를 검증한다.
     * @details 본문에서 호출하는 주요 처리: request, request.setMethod, filter.doFilter, reached.set, assertFalse, reached.get, assertEquals, response.getStatus 등. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.
     * @throws Exception 본문의 해당 예외 발생 조건 또는 호출한 처리에서 이 예외가 전파될 때.
     */
    @Test public void adminRoutesRejectAnonymousAndRegularMembers() throws Exception {
        for (String path : new String[]{"/admin", "/admin/", "/admin/status", "/admin/settings"}) {
            for (boolean loggedIn : new boolean[]{false, true}) {
                MockHttpServletRequest request = request(path, loggedIn, false);
                request.setMethod("GET");
                AtomicBoolean reached = new AtomicBoolean();
                MockHttpServletResponse response = new MockHttpServletResponse();
                filter.doFilter(request, response, (req, res) -> reached.set(true));
                assertFalse("Unexpected access: " + path, reached.get());
                assertEquals(302, response.getStatus());
                assertTrue(response.getRedirectedUrl().endsWith(loggedIn ? "/accessError" : "/customLogin"));
            }
        }
    }

    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief anonymousCanReadBothReviewSystems 시나리오의 결과와 예외를 검증한다.
     * @details 본문에서 호출하는 주요 처리: request, request.setMethod, filter.doFilter, reached.set, assertTrue, reached.get. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.
     * @throws Exception 본문의 해당 예외 발생 조건 또는 호출한 처리에서 이 예외가 전파될 때.
     */
    @Test public void anonymousCanReadBothReviewSystems() throws Exception {
        for (String path : new String[]{"/main", "/daily-reviews", "/menu/1", "/menu/1/summary"}) {
            MockHttpServletRequest request = request(path, false, false); request.setMethod("GET");
            AtomicBoolean reached = new AtomicBoolean();
            filter.doFilter(request, new MockHttpServletResponse(), (req,res) -> reached.set(true));
            assertTrue(path, reached.get());
        }
    }

    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief adminRoutesAllowAdminAndStillRequireCsrfForWrites 시나리오의 결과와 예외를 검증한다.
     * @details 본문에서 호출하는 주요 처리: request, request.setMethod, request.getSession().setAttribute, request.getSession, AuthorityUtils.createAuthorityList, filter.doFilter, reached.set, assertEquals 등. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.
     * @throws Exception 본문의 해당 예외 발생 조건 또는 호출한 처리에서 이 예외가 전파될 때.
     */
    @Test public void adminRoutesAllowAdminAndStillRequireCsrfForWrites() throws Exception {
        for (String path : new String[]{"/admin", "/admin/", "/admin/status", "/admin/settings"}) {
            for (String method : new String[]{"GET", "POST"}) {
                for (boolean csrf : new boolean[]{false, true}) {
                    MockHttpServletRequest request = request(path, true, csrf);
                    request.setMethod(method);
                    request.getSession().setAttribute(HttpSessionSecurityContextRepository.SPRING_SECURITY_CONTEXT_KEY,
                        new SecurityContextImpl(new UsernamePasswordAuthenticationToken("admin0", "unused", AuthorityUtils.createAuthorityList("ROLE_ADMIN"))));
                    AtomicBoolean reached = new AtomicBoolean();
                    filter.doFilter(request, new MockHttpServletResponse(), (req, res) -> reached.set(true));
                    assertEquals(method.equals("GET") || csrf, reached.get());
                }
            }
        }
    }
}
