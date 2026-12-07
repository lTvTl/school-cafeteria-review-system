package org.zerock.service;

import static org.junit.Assert.*;
import java.io.File;
import java.lang.reflect.*;
import java.util.*;
import java.util.concurrent.*;
import javax.sql.DataSource;
import javax.xml.parsers.DocumentBuilderFactory;
import org.junit.*;
import org.mybatis.spring.SqlSessionFactoryBean;
import org.mybatis.spring.SqlSessionTemplate;
import org.springframework.aop.framework.ProxyFactory;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.http.HttpStatus;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.datasource.*;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.transaction.annotation.AnnotationTransactionAttributeSource;
import org.springframework.transaction.interceptor.TransactionInterceptor;
import org.springframework.web.server.ResponseStatusException;
import org.w3c.dom.*;
import org.zerock.domain.*;
import org.zerock.mapper.*;

/** Opt-in Oracle integration tests. Only random, test-owned fixture rows are removed.
 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
 * @brief MenuReviewOracle 관련 동작을 검증하는 테스트 또는 테스트 보조 클래스
 * @details 패키지 org.zerock.service. 테스트 소스에 선언되어 있다.
 * @see org.zerock.mapper.MenuMapper
 * @see org.zerock.mapper.MenuReviewMapper
 * @see org.zerock.service.MenuReviewService
 */
public class MenuReviewOracleIT {
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief dataSource: DB 연결을 제공하는 데이터 소스.
     */
    protected static DataSource dataSource;
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief jdbc: SQL을 실행하는 JDBC 도우미.
     */
    protected static JdbcTemplate jdbc;
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief menus: 메뉴 데이터 접근 또는 처리 의존 객체.
     */
    protected static MenuMapper menus;
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief mapper: MenuReviewMapper 처리 의존 객체.
     */
    protected static MenuReviewMapper mapper;
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief service: MenuReviewService 처리 의존 객체.
     */
    protected MenuReviewService service;
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief menuId: 음식 메뉴 식별번호.
     */
    protected Long menuId;
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief otherMenuId: otherMenuId 테스트 상태 또는 검증 입력(Long).
     */
    protected Long otherMenuId;
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief alice: alice 테스트 상태 또는 검증 입력(String).
     */
    protected String alice;
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief bob: bob 테스트 상태 또는 검증 입력(String).
     */
    protected String bob;

    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief MenuReviewOracleIT: connect에서 테스트 실행에 필요한 상태와 의존 객체를 준비한다.
     * @details 본문에서 호출하는 주요 처리: Assume.assumeTrue, Boolean.getBoolean, DocumentBuilderFactory.newInstance, f.setFeature, f.newDocumentBuilder().parse, f.newDocumentBuilder, doc.getElementsByTagName, beans.getLength 등. 조건 분기 1개가 있으며 분기별 반환식과 예외는 메서드 상세 및 구현 소스를 참조한다. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.
     * @throws Exception 본문의 해당 예외 발생 조건 또는 호출한 처리에서 이 예외가 전파될 때.
     */
    @BeforeClass public static void connect() throws Exception {
        Assume.assumeTrue(Boolean.getBoolean("menuReview.dbTest"));
        DocumentBuilderFactory f=DocumentBuilderFactory.newInstance();
        f.setFeature("http://apache.org/xml/features/disallow-doctype-decl",true);
        Document doc=f.newDocumentBuilder().parse(new File("src/main/webapp/WEB-INF/spring/root-context.xml"));
        Properties values=new Properties(); NodeList beans=doc.getElementsByTagName("bean");
        for(int i=0;i<beans.getLength();i++){Element b=(Element)beans.item(i);if("hikariConfig".equals(b.getAttribute("id"))){NodeList props=b.getElementsByTagName("property");for(int j=0;j<props.getLength();j++){Element p=(Element)props.item(j);values.setProperty(p.getAttribute("name"),p.getAttribute("value"));}}}
        DriverManagerDataSource ds=new DriverManagerDataSource();
        ds.setDriverClassName("oracle.jdbc.OracleDriver");
        ds.setUrl(values.getProperty("jdbcUrl").replace("jdbc:log4jdbc:","jdbc:"));
        ds.setUsername(values.getProperty("username"));ds.setPassword(values.getProperty("password"));
        Properties timeouts=new Properties();timeouts.setProperty("oracle.net.CONNECT_TIMEOUT","5000");timeouts.setProperty("oracle.jdbc.ReadTimeout","15000");ds.setConnectionProperties(timeouts);
        dataSource=ds;jdbc=new JdbcTemplate(ds);
        SqlSessionFactoryBean factory=new SqlSessionFactoryBean();factory.setDataSource(ds);
        org.apache.ibatis.session.Configuration config=new org.apache.ibatis.session.Configuration();
        config.addMapper(MenuMapper.class);config.addMapper(MenuReviewMapper.class);factory.setConfiguration(config);
        SqlSessionTemplate session=new SqlSessionTemplate(factory.getObject());
        menus=session.getMapper(MenuMapper.class);mapper=session.getMapper(MenuReviewMapper.class);
    }

    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief MenuReviewOracleIT: transactional에서 선언된 입력에 대한 처리 절차를 수행한다.
     * @details 본문에서 호출하는 주요 처리: proxy.addAdvice, proxy.getProxy. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.
     * @param reviewMapper MenuReviewMapper 처리 의존 객체.
     * @return MenuReviewService 형태의 테스트 보조 결과. 분기별 반환식은 구현 소스를 참조한다.
     */
    protected MenuReviewService transactional(MenuReviewMapper reviewMapper) {
        ProxyFactory proxy=new ProxyFactory(new MenuReviewServiceImpl(menus,reviewMapper));
        proxy.addAdvice(new TransactionInterceptor(new DataSourceTransactionManager(dataSource),new AnnotationTransactionAttributeSource()));
        return (MenuReviewService)proxy.getProxy();
    }

    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief MenuReviewOracleIT: fixture에서 테스트 실행에 필요한 상태와 의존 객체를 준비한다.
     * @details 본문에서 호출하는 주요 처리: UUID.randomUUID().toString().replace("[비공개 테스트 값]", "[비공개 테스트 값]").substring, UUID.randomUUID().toString().replace, UUID.randomUUID().toString, UUID.randomUUID, Arrays.asList, jdbc.update, newMenu, transactional 등. JdbcTemplate을 통해 SQL을 직접 실행한다. MyBatis Mapper를 거치지 않는다. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.
     */
    @Before public void fixture() {
        String suffix=UUID.randomUUID().toString().replace("-","").substring(0,20);
        alice="review_it_a_"+suffix;bob="review_it_b_"+suffix;
        for(String user:Arrays.asList(alice,bob))jdbc.update("INSERT INTO tbl_member(userid,userpw,username,enabled) VALUES(?,?,?,?)",user,"disabled-test-account","리뷰 테스트", "0");
        menuId=newMenu();otherMenuId=newMenu();service=transactional(mapper);login(alice);
    }
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief MenuReviewOracleIT: newMenu에서 선언된 입력에 대한 처리 절차를 수행한다.
     * @details 본문에서 호출하는 주요 처리: jdbc.queryForObject, jdbc.update. JdbcTemplate을 통해 SQL을 직접 실행한다. MyBatis Mapper를 거치지 않는다. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.
     * @return Long 형태의 테스트 보조 결과. 분기별 반환식은 구현 소스를 참조한다.
     */
    protected Long newMenu() {
        Long id=jdbc.queryForObject("SELECT seq_menu.NEXTVAL FROM dual",Long.class);
        jdbc.update("INSERT INTO tbl_menu(menu_id,menu_name,category) VALUES(?,?,'MAIN')",id,"Review integration fixture");return id;
    }
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief MenuReviewOracleIT: login에서 선언된 입력에 대한 처리 절차를 수행한다.
     * @details 본문에서 호출하는 주요 처리: SecurityContextHolder.getContext().setAuthentication, SecurityContextHolder.getContext, Collections.emptyList. 현재 스레드의 Spring Security 인증 컨텍스트를 사용한다. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.
     * @param user user 테스트 상태 또는 검증 입력(String).
     */
    protected void login(String user) {SecurityContextHolder.getContext().setAuthentication(new UsernamePasswordAuthenticationToken(user,"unused",Collections.emptyList()));}
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief MenuReviewOracleIT: expect에서 선언된 입력에 대한 처리 절차를 수행한다.
     * @details 본문에서 호출하는 주요 처리: action.run, fail, assertEquals, e.getStatus. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.
     * @param status 응답 HTTP 상태.
     * @param action action 테스트 상태 또는 검증 입력(Runnable).
     */
    protected void expect(HttpStatus status,Runnable action) {try{action.run();fail("Expected "+status);}catch(ResponseStatusException e){assertEquals(status,e.getStatus());}}
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief MenuReviewOracleIT: reviewId에서 선언된 입력에 대한 처리 절차를 수행한다.
     * @details 본문에서 호출하는 주요 처리: jdbc.queryForObject. JdbcTemplate을 통해 SQL을 직접 실행한다. MyBatis Mapper를 거치지 않는다. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.
     * @return Long 형태의 테스트 보조 결과. 분기별 반환식은 구현 소스를 참조한다.
     */
    protected Long reviewId() {return jdbc.queryForObject("SELECT review_id FROM tbl_menu_review WHERE menu_id=? AND userid=?",Long.class,menuId,alice);}
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief MenuReviewOracleIT: storedAverage에서 선언된 입력에 대한 처리 절차를 수행한다.
     * @details 본문에서 호출하는 주요 처리: jdbc.queryForObject. JdbcTemplate을 통해 SQL을 직접 실행한다. MyBatis Mapper를 거치지 않는다. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.
     * @return double 형태의 테스트 보조 결과. 분기별 반환식은 구현 소스를 참조한다.
     */
    protected double storedAverage() {return jdbc.queryForObject("SELECT avg_rating FROM tbl_menu WHERE menu_id=?",Double.class,menuId);}
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief MenuReviewOracleIT: cleanup에서 테스트 실행 후 상태 또는 자원을 정리한다.
     * @details 본문에서 호출하는 주요 처리: SecurityContextHolder.clearContext, Arrays.asList, jdbc.update. 조건 분기 2개가 있으며 분기별 반환식과 예외는 메서드 상세 및 구현 소스를 참조한다. 현재 스레드의 Spring Security 인증 컨텍스트를 사용한다. JdbcTemplate을 통해 SQL을 직접 실행한다. MyBatis Mapper를 거치지 않는다. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.
     */
    @After public void cleanup() {
        SecurityContextHolder.clearContext();
        for(Long id:Arrays.asList(menuId,otherMenuId))if(id!=null){jdbc.update("DELETE FROM tbl_menu_review WHERE menu_id=?",id);jdbc.update("DELETE FROM tbl_menu WHERE menu_id=? AND menu_name='Review integration fixture'",id);}
        for(String user:Arrays.asList(alice,bob))if(user!=null){jdbc.update("DELETE FROM tbl_member_auth WHERE userid=?",user);jdbc.update("DELETE FROM tbl_member WHERE userid=?",user);}
    }

    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief persistsCrudAndAverageWithRealMapper 시나리오의 결과와 예외를 검증한다.
     * @details 본문에서 호출하는 주요 처리: service.register, reviewId, assertEquals, storedAverage, service.getSummary(menuId).getStar5, service.getSummary, service.getPage(menuId, 1).getReviews().get, service.getPage(menuId, 1).getReviews 등. JdbcTemplate을 통해 SQL을 직접 실행한다. MyBatis Mapper를 거치지 않는다. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.
     */
    @Test public void persistsCrudAndAverageWithRealMapper() {
        service.register(menuId,5,"맛있어요");Long id=reviewId();
        assertEquals(5,storedAverage(),0);assertEquals(1,service.getSummary(menuId).getStar5());
        MenuReviewVO row=service.getPage(menuId,1).getReviews().get(0);assertEquals("리뷰 테스트",row.getUserName());assertTrue(row.isEditable());
        service.modify(menuId,id,3,"수정한 리뷰");assertEquals(3,storedAverage(),0);assertNotNull(mapper.read(id).getUpdateDate());
        service.remove(menuId,id);assertEquals(0,storedAverage(),0);assertEquals(0,service.getSummary(menuId).getReviewCount());
        assertNull(mapper.read(id));
        assertEquals("[deleted]",jdbc.queryForObject("SELECT review_text FROM tbl_menu_review WHERE review_id=?",String.class,id));
        expect(HttpStatus.CONFLICT,()->service.register(menuId,5,"cannot bypass daily limit after deletion"));
    }
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief enforcesDayAndOwnershipInDatabaseBackedService 시나리오의 결과와 예외를 검증한다.
     * @details 본문에서 호출하는 주요 처리: service.register, reviewId, login, expect, service.modify, service.remove, jdbc.update, assertFalse 등. JdbcTemplate을 통해 SQL을 직접 실행한다. MyBatis Mapper를 거치지 않는다. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.
     */
    @Test public void enforcesDayAndOwnershipInDatabaseBackedService() {
        service.register(menuId,4,"original");Long id=reviewId();
        login(bob);expect(HttpStatus.FORBIDDEN,()->service.modify(menuId,id,2,"attack"));expect(HttpStatus.FORBIDDEN,()->service.remove(menuId,id));
        login(alice);expect(HttpStatus.NOT_FOUND,()->service.remove(otherMenuId,id));
        jdbc.update("UPDATE tbl_menu_review SET regdate=SYSDATE-1 WHERE review_id=?",id);
        assertFalse(mapper.read(id).isEditable());expect(HttpStatus.FORBIDDEN,()->service.modify(menuId,id,2,"late"));
        service.remove(menuId,id);assertEquals(0,storedAverage(),0);
    }
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief databaseUniqueIndexRejectsBypassedDuplicateInsert 시나리오의 결과와 예외를 검증한다.
     * @details 본문에서 호출하는 주요 처리: service.register, expect, jdbc.update, fail, assertEquals, service.getSummary(menuId).getReviewCount, service.getSummary. JdbcTemplate을 통해 SQL을 직접 실행한다. MyBatis Mapper를 거치지 않는다. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.
     */
    @Test public void databaseUniqueIndexRejectsBypassedDuplicateInsert() {
        service.register(menuId,4,"first");
        expect(HttpStatus.CONFLICT,()->service.register(menuId,3,"duplicate"));
        try{jdbc.update("INSERT INTO tbl_menu_review(review_id,menu_id,userid,star_score,review_text) VALUES(seq_menu_review.NEXTVAL,?,?,5,'bypass')",menuId,alice);fail("unique index missing");}
        catch(DuplicateKeyException expected){assertEquals(1,service.getSummary(menuId).getReviewCount());}
    }
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief storesThousandKoreanCharactersAndEscapableTextUnmodified 시나리오의 결과와 예외를 검증한다.
     * @details 본문에서 호출하는 주요 처리: String.join, Collections.nCopies, service.register, assertEquals, mapper.read(reviewId()).getReviewText, mapper.read, reviewId, service.modify. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.
     */
    @Test public void storesThousandKoreanCharactersAndEscapableTextUnmodified() {
        String text=String.join("",Collections.nCopies(1000,"김"));service.register(menuId,5,text);assertEquals(text,mapper.read(reviewId()).getReviewText());
        service.modify(menuId,reviewId(),4,"<script>alert('x')</script>");assertEquals("<script>alert('x')</script>",mapper.read(reviewId()).getReviewText());
    }
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief paginationIsStableAndMenuScoped 시나리오의 결과와 예외를 검증한다.
     * @details 본문에서 호출하는 주요 처리: jdbc.update, service.register, service.getPage, assertEquals, first.getReviews().size, first.getReviews, second.getReviews().size, second.getReviews 등. JdbcTemplate을 통해 SQL을 직접 실행한다. MyBatis Mapper를 거치지 않는다. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.
     */
    @Test public void paginationIsStableAndMenuScoped() {
        for(int i=0;i<11;i++)jdbc.update("INSERT INTO tbl_menu_review(review_id,menu_id,userid,star_score,review_text,regdate) VALUES(seq_menu_review.NEXTVAL,?,?,5,?,SYSDATE-?)",menuId,alice,"page-"+i,i);
        service.register(otherMenuId,1,"different menu");
        MenuReviewPage first=service.getPage(menuId,1),second=service.getPage(menuId,2);
        assertEquals(10,first.getReviews().size());assertEquals(1,second.getReviews().size());assertEquals(2,first.getTotalPages());
        assertEquals("page-0",first.getReviews().get(0).getReviewText());assertEquals("page-10",second.getReviews().get(0).getReviewText());
        assertEquals(11,first.getSummary().getStar5());
    }
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief averageFailureRollsBackReviewInsertion 시나리오의 결과와 예외를 검증한다.
     * @details 본문에서 호출하는 주요 처리: Proxy.newProxyInstance, MenuReviewMapper.class.getClassLoader, m.getName().equals, m.getName, m.invoke, e.getCause, transactional(failing).register, transactional 등. 조건 분기 1개가 있으며 분기별 반환식과 예외는 메서드 상세 및 구현 소스를 참조한다. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.
     */
    @Test public void averageFailureRollsBackReviewInsertion() {
        MenuReviewMapper failing=(MenuReviewMapper)Proxy.newProxyInstance(MenuReviewMapper.class.getClassLoader(),new Class<?>[]{MenuReviewMapper.class},(p,m,a)->{
            if(m.getName().equals("refreshAverage"))throw new IllegalStateException("test rollback");
            try{return m.invoke(mapper,a);}catch(InvocationTargetException e){throw e.getCause();}
        });
        try{transactional(failing).register(menuId,5,"must rollback");fail("Expected failure");}catch(IllegalStateException expected){assertEquals("test rollback",expected.getMessage());}
        assertEquals(0,service.getSummary(menuId).getReviewCount());assertEquals(0,storedAverage(),0);
    }
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief MenuReviewOracleIT: concurrent에서 선언된 입력에 대한 처리 절차를 수행한다.
     * @details 본문에서 호출하는 주요 처리: Executors.newFixedThreadPool, Arrays.asList, futures.add, executor.submit, login, ready.countDown, go.await, service.register 등. 현재 스레드의 Spring Security 인증 컨텍스트를 사용한다. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.
     * @param first first 테스트 상태 또는 검증 입력(String).
     * @param second second 테스트 상태 또는 검증 입력(String).
     * @return List<Integer> 형태의 테스트 보조 결과. 분기별 반환식은 구현 소스를 참조한다.
     * @throws Exception 본문의 해당 예외 발생 조건 또는 호출한 처리에서 이 예외가 전파될 때.
     */
    private List<Integer> concurrent(String first,String second) throws Exception {
        ExecutorService executor=Executors.newFixedThreadPool(2);CountDownLatch ready=new CountDownLatch(2),go=new CountDownLatch(1);
        try {
            List<Future<Integer>> futures=new ArrayList<>();int score=1;
            for(String user:Arrays.asList(first,second)){final int rating=score;score=5;futures.add(executor.submit(()->{
                login(user);ready.countDown();go.await(5,TimeUnit.SECONDS);
                try{service.register(menuId,rating,"parallel");return 200;}catch(ResponseStatusException e){return e.getStatus().value();}finally{SecurityContextHolder.clearContext();}
            }));}
            assertTrue(ready.await(5,TimeUnit.SECONDS));go.countDown();List<Integer> results=new ArrayList<>();for(Future<Integer> f:futures)results.add(f.get(20,TimeUnit.SECONDS));return results;
        } finally {go.countDown();executor.shutdownNow();}
    }
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief concurrentSameUserHasExactlyOneSuccess 시나리오의 결과와 예외를 검증한다.
     * @details 본문에서 호출하는 주요 처리: concurrent, Collections.sort, assertEquals, Arrays.asList, service.getSummary(menuId).getReviewCount, service.getSummary, service.getSummary(menuId).getAvgRating, storedAverage. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.
     * @throws Exception 본문의 해당 예외 발생 조건 또는 호출한 처리에서 이 예외가 전파될 때.
     */
    @Test public void concurrentSameUserHasExactlyOneSuccess() throws Exception {
        List<Integer> results=concurrent(alice,alice);Collections.sort(results);assertEquals(Arrays.asList(200,409),results);assertEquals(1,service.getSummary(menuId).getReviewCount());
        assertEquals(service.getSummary(menuId).getAvgRating(),storedAverage(),0);
    }
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief concurrentDifferentUsersKeepAverageConsistent 시나리오의 결과와 예외를 검증한다.
     * @details 본문에서 호출하는 주요 처리: assertEquals, Arrays.asList, concurrent, service.getSummary(menuId).getReviewCount, service.getSummary, storedAverage. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.
     * @throws Exception 본문의 해당 예외 발생 조건 또는 호출한 처리에서 이 예외가 전파될 때.
     */
    @Test public void concurrentDifferentUsersKeepAverageConsistent() throws Exception {
        assertEquals(Arrays.asList(200,200),concurrent(alice,bob));assertEquals(2,service.getSummary(menuId).getReviewCount());assertEquals(3,storedAverage(),0);
    }
}
