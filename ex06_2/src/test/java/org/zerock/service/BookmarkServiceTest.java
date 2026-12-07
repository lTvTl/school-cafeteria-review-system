package org.zerock.service;

import static org.junit.Assert.*;
import java.lang.reflect.Proxy;
import java.util.*;
import org.junit.*;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.server.ResponseStatusException;
import org.zerock.domain.*;
import org.zerock.mapper.BookmarkMapper;
import org.zerock.menu.StubMenuMapper;

/**
 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
 * @brief BookmarkService 관련 동작을 검증하는 테스트 또는 테스트 보조 클래스
 * @details 패키지 org.zerock.service. 테스트 소스에 선언되어 있다.
 * @see org.zerock.service.BookmarkService
 * @see org.zerock.domain.BookmarkVO
 */
public class BookmarkServiceTest {
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief service: BookmarkService 처리 의존 객체.
     */
    private BookmarkService service;
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief calls: calls 테스트 상태 또는 검증 입력(List<String>).
     * @details 초기화 후 참조를 다시 대입하지 않는 멤버이다.
     */
    private final List<String> calls=new ArrayList<>();
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief inserted: inserted 테스트 상태 또는 검증 입력(BookmarkVO).
     */
    private BookmarkVO inserted;
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief count 테스트 상태 또는 검증 입력(int).
     */
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief exists: exists 테스트 상태 또는 검증 입력(int); count: count 테스트 상태 또는 검증 입력(int).
     */
    private int exists, count;
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief missing: missing 테스트 상태 또는 검증 입력(boolean).
     */
    private boolean missing;
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief deletedUser: deletedUser 테스트 상태 또는 검증 입력(String).
     */
    private String deletedUser;
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief BookmarkServiceTest: setup에서 테스트 실행에 필요한 상태와 의존 객체를 준비한다.
     * @details 본문에서 호출하는 주요 처리: SecurityContextHolder.getContext().setAuthentication, SecurityContextHolder.getContext, Collections.emptyList, menu.setMenuId, menus.rows.add, Proxy.newProxyInstance, getClass().getClassLoader, getClass 등. 현재 스레드의 Spring Security 인증 컨텍스트를 사용한다. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.
     * @throws AssertionError 본문의 해당 예외 발생 조건 또는 호출한 처리에서 이 예외가 전파될 때.
     */
    @Before public void setup() {
        SecurityContextHolder.getContext().setAuthentication(new UsernamePasswordAuthenticationToken("alice","unused",Collections.emptyList()));
        StubMenuMapper menus=new StubMenuMapper(); MenuVO menu=new MenuVO();menu.setMenuId(1L);menus.rows.add(menu);
        BookmarkMapper mapper=(BookmarkMapper)Proxy.newProxyInstance(getClass().getClassLoader(),new Class<?>[]{BookmarkMapper.class},(p,m,a)->{
            calls.add(m.getName());
            switch(m.getName()) {
                case "lockMenu": return missing?null:a[0];
                case "exists": return exists;
                case "insert": inserted=(BookmarkVO)a[0];exists=1;count++;return 1;
                case "delete": deletedUser=(String)a[1];int removed=exists;count-=exists;exists=0;return removed;
                case "refreshCount":return 1;
                case "countByMenu":return count;
                case "getListByUser": assertEquals("alice",a[0]);return Collections.emptyList();
                default:throw new AssertionError(m.getName());
            }
        });
        service=new BookmarkServiceImpl(menus,mapper);
    }
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief BookmarkServiceTest: clear에서 테스트 실행 후 상태 또는 자원을 정리한다.
     * @details 본문에서 호출하는 주요 처리: SecurityContextHolder.clearContext. 현재 스레드의 Spring Security 인증 컨텍스트를 사용한다. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.
     */
    @After public void clear(){SecurityContextHolder.clearContext();}
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief BookmarkServiceTest: expect에서 선언된 입력에 대한 처리 절차를 수행한다.
     * @details 본문에서 호출하는 주요 처리: action.run, fail, assertEquals, e.getStatus. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.
     * @param status 응답 HTTP 상태.
     * @param action action 테스트 상태 또는 검증 입력(Runnable).
     */
    private void expect(HttpStatus status,Runnable action){try{action.run();fail("Expected "+status);}catch(ResponseStatusException e){assertEquals(status,e.getStatus());}}
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief writesAndPrivateListRequireAuthentication 시나리오의 결과와 예외를 검증한다.
     * @details 본문에서 호출하는 주요 처리: SecurityContextHolder.clearContext, expect, service.add, service.remove, service.getMyBookmarks, assertTrue, calls.isEmpty, assertFalse 등. 현재 스레드의 Spring Security 인증 컨텍스트를 사용한다. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.
     */
    @Test public void writesAndPrivateListRequireAuthentication() {
        SecurityContextHolder.clearContext();expect(HttpStatus.UNAUTHORIZED,()->service.add(1L));expect(HttpStatus.UNAUTHORIZED,()->service.remove(1L));expect(HttpStatus.UNAUTHORIZED,()->service.getMyBookmarks());assertTrue(calls.isEmpty());
        assertFalse(service.getStatus(1L).isBookmarked());assertFalse(calls.contains("exists"));
    }
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief repeatedAddIsIdempotentAndUsesAuthenticatedUser 시나리오의 결과와 예외를 검증한다.
     * @details 본문에서 호출하는 주요 처리: service.add, assertTrue, first.isBookmarked, assertEquals, first.getBookmarkCnt, inserted.getUserid, Collections.frequency, calls.get 등. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.
     */
    @Test public void repeatedAddIsIdempotentAndUsesAuthenticatedUser() {
        BookmarkStatus first=service.add(1L);assertTrue(first.isBookmarked());assertEquals(1,first.getBookmarkCnt());assertEquals("alice",inserted.getUserid());
        service.add(1L);assertEquals(1,Collections.frequency(calls,"insert"));assertEquals(2,Collections.frequency(calls,"refreshCount"));
        assertEquals("lockMenu",calls.get(0));assertTrue(calls.indexOf("insert")<calls.indexOf("refreshCount"));
    }
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief removalCannotDeleteAnotherUserAndNeverMakesCountNegative 시나리오의 결과와 예외를 검증한다.
     * @details 본문에서 호출하는 주요 처리: service.remove, assertFalse, state.isBookmarked, assertEquals, state.getBookmarkCnt, service.remove(1L).getBookmarkCnt. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.
     */
    @Test public void removalCannotDeleteAnotherUserAndNeverMakesCountNegative() {
        count=2;exists=1;BookmarkStatus state=service.remove(1L);assertFalse(state.isBookmarked());assertEquals(1,state.getBookmarkCnt());assertEquals("alice",deletedUser);
        assertEquals(1,service.remove(1L).getBookmarkCnt());
    }
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief invalidAndMissingMenusReturn404BeforeWriting 시나리오의 결과와 예외를 검증한다.
     * @details 본문에서 호출하는 주요 처리: expect, service.add, assertTrue, calls.isEmpty, service.remove, assertFalse, calls.contains, service.getStatus. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.
     */
    @Test public void invalidAndMissingMenusReturn404BeforeWriting() {
        for(Long id:new Long[]{null,0L,-1L})expect(HttpStatus.NOT_FOUND,()->service.add(id));assertTrue(calls.isEmpty());
        missing=true;expect(HttpStatus.NOT_FOUND,()->service.add(99L));expect(HttpStatus.NOT_FOUND,()->service.remove(99L));assertFalse(calls.contains("insert"));assertFalse(calls.contains("delete"));
        expect(HttpStatus.NOT_FOUND,()->service.getStatus(99L));
    }
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief readsReturnActualCountAndUserList 시나리오의 결과와 예외를 검증한다.
     * @details 본문에서 호출하는 주요 처리: assertEquals, service.getStatus(1L).getBookmarkCnt, service.getStatus, assertTrue, service.getStatus(1L).isBookmarked, service.getMyBookmarks().isEmpty, service.getMyBookmarks. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.
     */
    @Test public void readsReturnActualCountAndUserList(){count=5;exists=1;assertEquals(5,service.getStatus(1L).getBookmarkCnt());assertTrue(service.getStatus(1L).isBookmarked());assertTrue(service.getMyBookmarks().isEmpty());}
}
