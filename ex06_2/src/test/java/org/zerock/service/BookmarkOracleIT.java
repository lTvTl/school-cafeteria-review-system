package org.zerock.service;

import static org.junit.Assert.*;
import java.lang.reflect.*;
import java.util.*;
import java.util.concurrent.*;
import org.junit.*;
import org.mybatis.spring.SqlSessionFactoryBean;
import org.mybatis.spring.SqlSessionTemplate;
import org.springframework.aop.framework.ProxyFactory;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.http.HttpStatus;
import org.springframework.jdbc.datasource.DataSourceTransactionManager;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.transaction.annotation.AnnotationTransactionAttributeSource;
import org.springframework.transaction.interceptor.TransactionInterceptor;
import org.zerock.domain.*;
import org.zerock.mapper.*;

/** Opt-in local Oracle integration checks. Only random fixture records are cleaned up.
 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
 * @brief BookmarkOracle 관련 동작을 검증하는 테스트 또는 테스트 보조 클래스
 * @details 패키지 org.zerock.service. 테스트 소스에 선언되어 있다.
 * @see org.zerock.mapper.BookmarkMapper
 * @see org.zerock.mapper.DailyDietMapper
 * @see org.zerock.service.BookmarkService
 */
public class BookmarkOracleIT {
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief mapper: BookmarkMapper 처리 의존 객체.
     */
    private static BookmarkMapper mapper;
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief diets: DailyDietMapper 처리 의존 객체.
     */
    private static DailyDietMapper diets;
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief fixture: fixture 테스트 상태 또는 검증 입력(MenuReviewOracleIT).
     */
    private MenuReviewOracleIT fixture;
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief service: BookmarkService 처리 의존 객체.
     */
    private BookmarkService service;
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief dietId: 식단 행 식별번호.
     */
    private Long dietId;

    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief BookmarkOracleIT: connect에서 테스트 실행에 필요한 상태와 의존 객체를 준비한다.
     * @details 본문에서 호출하는 주요 처리: Assume.assumeTrue, Boolean.getBoolean, MenuReviewOracleIT.connect, factory.setDataSource, config.addMapper, factory.setConfiguration, factory.getObject, session.getMapper. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.
     * @throws Exception 본문의 해당 예외 발생 조건 또는 호출한 처리에서 이 예외가 전파될 때.
     */
    @BeforeClass public static void connect() throws Exception {
        Assume.assumeTrue(Boolean.getBoolean("bookmark.dbTest"));MenuReviewOracleIT.connect();
        SqlSessionFactoryBean factory=new SqlSessionFactoryBean();factory.setDataSource(MenuReviewOracleIT.dataSource);
        org.apache.ibatis.session.Configuration config=new org.apache.ibatis.session.Configuration();config.addMapper(BookmarkMapper.class);config.addMapper(DailyDietMapper.class);factory.setConfiguration(config);
        SqlSessionTemplate session=new SqlSessionTemplate(factory.getObject());mapper=session.getMapper(BookmarkMapper.class);diets=session.getMapper(DailyDietMapper.class);
    }
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief BookmarkOracleIT: setup에서 테스트 실행에 필요한 상태와 의존 객체를 준비한다.
     * @details 본문에서 호출하는 주요 처리: fixture.fixture, transactional. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.
     */
    @Before public void setup(){fixture=new MenuReviewOracleIT();fixture.fixture();service=transactional(mapper);}
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief BookmarkOracleIT: transactional에서 선언된 입력에 대한 처리 절차를 수행한다.
     * @details 본문에서 호출하는 주요 처리: proxy.addAdvice, proxy.getProxy. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.
     * @param delegate BookmarkMapper 처리 의존 객체.
     * @return BookmarkService 형태의 테스트 보조 결과. 분기별 반환식은 구현 소스를 참조한다.
     */
    private BookmarkService transactional(BookmarkMapper delegate) {
        ProxyFactory proxy=new ProxyFactory(new BookmarkServiceImpl(MenuReviewOracleIT.menus,delegate));
        proxy.addAdvice(new TransactionInterceptor(new DataSourceTransactionManager(MenuReviewOracleIT.dataSource),new AnnotationTransactionAttributeSource()));return (BookmarkService)proxy.getProxy();
    }
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief BookmarkOracleIT: cleanup에서 테스트 실행 후 상태 또는 자원을 정리한다.
     * @details 본문에서 호출하는 주요 처리: MenuReviewOracleIT.jdbc.update, Arrays.asList, fixture.cleanup. 조건 분기 3개가 있으며 분기별 반환식과 예외는 메서드 상세 및 구현 소스를 참조한다. JdbcTemplate을 통해 SQL을 직접 실행한다. MyBatis Mapper를 거치지 않는다. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.
     */
    @After public void cleanup(){
        if(fixture==null)return;
        if(dietId!=null)MenuReviewOracleIT.jdbc.update("DELETE FROM tbl_daily_diet WHERE diet_id=?",dietId);
        for(Long id:Arrays.asList(fixture.menuId,fixture.otherMenuId))if(id!=null)MenuReviewOracleIT.jdbc.update("DELETE FROM tbl_bookmark WHERE menu_id=?",id);
        fixture.cleanup();
    }
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief BookmarkOracleIT: storedCount에서 선언된 입력에 대한 처리 절차를 수행한다.
     * @details 본문에서 호출하는 주요 처리: MenuReviewOracleIT.jdbc.queryForObject. JdbcTemplate을 통해 SQL을 직접 실행한다. MyBatis Mapper를 거치지 않는다. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.
     * @return int 형태의 테스트 보조 결과. 분기별 반환식은 구현 소스를 참조한다.
     */
    private int storedCount(){return MenuReviewOracleIT.jdbc.queryForObject("SELECT bookmark_cnt FROM tbl_menu WHERE menu_id=?",Integer.class,fixture.menuId);}
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief addRemoveAndRepeatedRequestsKeepAuthoritativeCount 시나리오의 결과와 예외를 검증한다.
     * @details 본문에서 호출하는 주요 처리: MenuReviewOracleIT.jdbc.update, assertEquals, service.add(fixture.menuId).getBookmarkCnt, service.add, storedCount, service.getMyBookmarks().size, service.getMyBookmarks, assertFalse 등. JdbcTemplate을 통해 SQL을 직접 실행한다. MyBatis Mapper를 거치지 않는다. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.
     */
    @Test public void addRemoveAndRepeatedRequestsKeepAuthoritativeCount() {
        MenuReviewOracleIT.jdbc.update("UPDATE tbl_menu SET bookmark_cnt=99 WHERE menu_id=?",fixture.menuId);
        assertEquals(1,service.add(fixture.menuId).getBookmarkCnt());assertEquals(1,service.add(fixture.menuId).getBookmarkCnt());
        assertEquals(1,storedCount());assertEquals(1,service.getMyBookmarks().size());
        assertFalse(service.remove(fixture.menuId).isBookmarked());assertEquals(0,service.remove(fixture.menuId).getBookmarkCnt());assertEquals(0,storedCount());
    }
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief usersAreIndependentAndCategoryLoadsBothStateAndCount 시나리오의 결과와 예외를 검증한다.
     * @details 본문에서 호출하는 주요 처리: service.add, fixture.login, assertFalse, service.getStatus(fixture.menuId).isBookmarked, service.getStatus, assertEquals, service.getStatus(fixture.menuId).getBookmarkCnt, service.remove(fixture.menuId).getBookmarkCnt 등. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.
     */
    @Test public void usersAreIndependentAndCategoryLoadsBothStateAndCount() {
        service.add(fixture.menuId);fixture.login(fixture.bob);assertFalse(service.getStatus(fixture.menuId).isBookmarked());
        assertEquals(1,service.getStatus(fixture.menuId).getBookmarkCnt());assertEquals(1,service.remove(fixture.menuId).getBookmarkCnt());
        assertEquals(2,service.add(fixture.menuId).getBookmarkCnt());fixture.login(fixture.alice);service.remove(fixture.menuId);
        for(String user:Arrays.asList(null,fixture.alice,fixture.bob)) {
            MenuVO row=MenuReviewOracleIT.menus.getListByCategory("MAIN",user).stream().filter(m->m.getMenuId().equals(fixture.menuId)).findFirst().get();
            assertEquals(1,row.getBookmarkCnt());assertEquals(fixture.bob.equals(user),row.isBookmarked());
        }
        assertEquals(1,storedCount());
    }
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief missingMenuAndAnonymousWritesAreBlocked 시나리오의 결과와 예외를 검증한다.
     * @details 본문에서 호출하는 주요 처리: fixture.expect, service.add, service.remove, SecurityContextHolder.clearContext, assertEquals, storedCount. 현재 스레드의 Spring Security 인증 컨텍스트를 사용한다. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.
     */
    @Test public void missingMenuAndAnonymousWritesAreBlocked() {
        fixture.expect(HttpStatus.NOT_FOUND,()->service.add(Long.MAX_VALUE));fixture.expect(HttpStatus.NOT_FOUND,()->service.remove(Long.MAX_VALUE));
        SecurityContextHolder.clearContext();fixture.expect(HttpStatus.UNAUTHORIZED,()->service.add(fixture.menuId));fixture.expect(HttpStatus.UNAUTHORIZED,()->service.remove(fixture.menuId));assertEquals(0,storedCount());
    }
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief uniqueConstraintStopsOutOfServiceDuplicate 시나리오의 결과와 예외를 검증한다.
     * @details 본문에서 호출하는 주요 처리: service.add, MenuReviewOracleIT.jdbc.update, fail, assertEquals, storedCount, mapper.countByMenu. JdbcTemplate을 통해 SQL을 직접 실행한다. MyBatis Mapper를 거치지 않는다. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.
     */
    @Test public void uniqueConstraintStopsOutOfServiceDuplicate() {
        service.add(fixture.menuId);
        try{MenuReviewOracleIT.jdbc.update("INSERT INTO tbl_bookmark(bookmark_id,userid,menu_id) VALUES(seq_bookmark.NEXTVAL,?,?)",fixture.alice,fixture.menuId);fail("Missing UNIQUE");}
        catch(DuplicateKeyException expected){assertEquals(1,storedCount());assertEquals(1,mapper.countByMenu(fixture.menuId));}
    }
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief countFailureRollsBackInsertAndDelete 시나리오의 결과와 예외를 검증한다.
     * @details 본문에서 호출하는 주요 처리: Proxy.newProxyInstance, getClass().getClassLoader, getClass, m.getName().equals, m.getName, m.invoke, e.getCause, transactional(failing).add 등. 조건 분기 1개가 있으며 분기별 반환식과 예외는 메서드 상세 및 구현 소스를 참조한다. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.
     */
    @Test public void countFailureRollsBackInsertAndDelete() {
        BookmarkMapper failing=(BookmarkMapper)Proxy.newProxyInstance(getClass().getClassLoader(),new Class<?>[]{BookmarkMapper.class},(p,m,a)->{
            if(m.getName().equals("refreshCount"))throw new IllegalStateException("rollback check");
            try{return m.invoke(mapper,a);}catch(InvocationTargetException e){throw e.getCause();}
        });
        try{transactional(failing).add(fixture.menuId);fail("Expected rollback");}catch(IllegalStateException expected){assertEquals(0,mapper.countByMenu(fixture.menuId));assertEquals(0,storedCount());}
        service.add(fixture.menuId);
        try{transactional(failing).remove(fixture.menuId);fail("Expected rollback");}catch(IllegalStateException expected){assertEquals(1,mapper.countByMenu(fixture.menuId));assertEquals(1,storedCount());}
    }
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief bookmarkDoesNotChangeFoodReviewsAndDietReadsTheSameState 시나리오의 결과와 예외를 검증한다.
     * @details 본문에서 호출하는 주요 처리: fixture.service.register, service.add, assertEquals, fixture.storedAverage, fixture.service.getSummary(fixture.menuId).getReviewCount, fixture.service.getSummary, MenuReviewOracleIT.jdbc.queryForObject, MenuReviewOracleIT.jdbc.update 등. JdbcTemplate을 통해 SQL을 직접 실행한다. MyBatis Mapper를 거치지 않는다. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.
     */
    @Test public void bookmarkDoesNotChangeFoodReviewsAndDietReadsTheSameState() {
        fixture.service.register(fixture.menuId,4,"unchanged food review");service.add(fixture.menuId);
        assertEquals(4,fixture.storedAverage(),0);assertEquals(1,fixture.service.getSummary(fixture.menuId).getReviewCount());
        dietId=MenuReviewOracleIT.jdbc.queryForObject("SELECT seq_diet.NEXTVAL FROM dual",Long.class);
        MenuReviewOracleIT.jdbc.update("INSERT INTO tbl_daily_diet(diet_id,serve_date,meal_time,planned_menu_id) VALUES(?,TRUNC(SYSDATE),'LUNCH',?)",dietId,fixture.menuId);
        assertTrue(diets.getDietList(0,fixture.alice).stream().filter(d->d.getDietId().equals(dietId)).findFirst().get().isBookmarked());
        assertFalse(diets.getDietList(0,fixture.bob).stream().filter(d->d.getDietId().equals(dietId)).findFirst().get().isBookmarked());
        service.remove(fixture.menuId);assertFalse(diets.getDietList(0,fixture.alice).stream().filter(d->d.getDietId().equals(dietId)).findFirst().get().isBookmarked());assertEquals(4,fixture.storedAverage(),0);
    }
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief BookmarkOracleIT: simultaneous에서 선언된 입력에 대한 처리 절차를 수행한다.
     * @details 본문에서 호출하는 주요 처리: Executors.newFixedThreadPool, futures.add, pool.submit, fixture.login, ready.countDown, assertTrue, go.await, service.remove 등. 조건 분기 1개가 있으며 분기별 반환식과 예외는 메서드 상세 및 구현 소스를 참조한다. 현재 스레드의 Spring Security 인증 컨텍스트를 사용한다. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.
     * @param first first 테스트 상태 또는 검증 입력(String).
     * @param second second 테스트 상태 또는 검증 입력(String).
     * @param removeFirst removeFirst 테스트 상태 또는 검증 입력(boolean).
     * @throws Exception 본문의 해당 예외 발생 조건 또는 호출한 처리에서 이 예외가 전파될 때.
     */
    private void simultaneous(String first, String second, boolean removeFirst) throws Exception {
        ExecutorService pool=Executors.newFixedThreadPool(2);CountDownLatch ready=new CountDownLatch(2),go=new CountDownLatch(1);
        try{
            List<Future<?>> futures=new ArrayList<>();String[] users={first,second};
            for(int i=0;i<2;i++){final String user=users[i];final boolean remove=removeFirst&&i==0;futures.add(pool.submit(()->{
                fixture.login(user);ready.countDown();try{assertTrue(go.await(5,TimeUnit.SECONDS));if(remove)service.remove(fixture.menuId);else service.add(fixture.menuId);}finally{SecurityContextHolder.clearContext();}return null;
            }));}
            assertTrue(ready.await(5,TimeUnit.SECONDS));go.countDown();for(Future<?> future:futures)future.get(20,TimeUnit.SECONDS);
            assertEquals(mapper.countByMenu(fixture.menuId),storedCount());
        }finally{go.countDown();pool.shutdownNow();}
    }
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief concurrentDuplicateHasExactlyOneRow 시나리오의 결과와 예외를 검증한다.
     * @details 본문에서 호출하는 주요 처리: simultaneous, assertEquals, storedCount. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.
     * @throws Exception 본문의 해당 예외 발생 조건 또는 호출한 처리에서 이 예외가 전파될 때.
     */
    @Test public void concurrentDuplicateHasExactlyOneRow() throws Exception {simultaneous(fixture.alice,fixture.alice,false);assertEquals(1,storedCount());}
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief concurrentDifferentUsersAndMixedMutationsKeepCount 시나리오의 결과와 예외를 검증한다.
     * @details 본문에서 호출하는 주요 처리: simultaneous, assertEquals, storedCount, fixture.login, service.remove. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.
     * @throws Exception 본문의 해당 예외 발생 조건 또는 호출한 처리에서 이 예외가 전파될 때.
     */
    @Test public void concurrentDifferentUsersAndMixedMutationsKeepCount() throws Exception {
        simultaneous(fixture.alice,fixture.bob,false);assertEquals(2,storedCount());
        fixture.login(fixture.bob);service.remove(fixture.menuId);simultaneous(fixture.alice,fixture.bob,true);assertEquals(1,storedCount());
    }
}
