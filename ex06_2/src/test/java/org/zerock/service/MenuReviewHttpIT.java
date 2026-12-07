package org.zerock.service;

import static org.junit.Assert.*;
import java.io.*;
import java.net.*;
import java.nio.charset.StandardCharsets;
import java.util.*;
import java.util.regex.*;
import org.junit.*;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

/** Opt-in test of the deployed JSP, Security filter chain, PRG and Oracle persistence.
 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
 * @brief MenuReviewHttp 관련 동작을 검증하는 테스트 또는 테스트 보조 클래스
 * @details 패키지 org.zerock.service. 테스트 소스에 선언되어 있다.
 */
public class MenuReviewHttpIT {
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief fixture: fixture 테스트 상태 또는 검증 입력(MenuReviewOracleIT).
     */
    private MenuReviewOracleIT fixture;
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief password: 인증용 비밀번호(문서에 값은 노출하지 않음).
     */
    private String password;
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief path: path 테스트 상태 또는 검증 입력(String).
     */
    private String path;
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief alice: alice 테스트 상태 또는 검증 입력(Client).
     */
    private Client alice;
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief bob: bob 테스트 상태 또는 검증 입력(Client).
     */
    private Client bob;
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief BASE: BASE 테스트 상태 또는 검증 입력(String).
     * @details 초기화 후 참조를 다시 대입하지 않는 멤버이다.
     */
    private static final String BASE=System.getProperty("menuReview.baseUrl","http://localhost:8080");

    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief MenuReviewHttpIT: connect에서 테스트 실행에 필요한 상태와 의존 객체를 준비한다.
     * @details 본문에서 호출하는 주요 처리: Assume.assumeTrue, Boolean.getBoolean, MenuReviewOracleIT.connect. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.
     * @throws Exception 본문의 해당 예외 발생 조건 또는 호출한 처리에서 이 예외가 전파될 때.
     */
    @BeforeClass public static void connect() throws Exception {
        Assume.assumeTrue(Boolean.getBoolean("menuReview.httpTest"));
        MenuReviewOracleIT.connect();
    }
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief MenuReviewHttpIT: setup에서 테스트 실행에 필요한 상태와 의존 객체를 준비한다.
     * @details 본문에서 호출하는 주요 처리: fixture.fixture, UUID.randomUUID().toString, UUID.randomUUID, Arrays.asList, MenuReviewOracleIT.jdbc.update. JdbcTemplate을 통해 SQL을 직접 실행한다. MyBatis Mapper를 거치지 않는다. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.
     * @throws Exception 본문의 해당 예외 발생 조건 또는 호출한 처리에서 이 예외가 전파될 때.
     */
    @Before public void setup() throws Exception {
        fixture=new MenuReviewOracleIT();fixture.fixture();path="/menu/"+fixture.menuId;
        password=UUID.randomUUID().toString();String encoded=new BCryptPasswordEncoder().encode(password);
        for(String user:Arrays.asList(fixture.alice,fixture.bob)){
            MenuReviewOracleIT.jdbc.update("UPDATE tbl_member SET userpw=?,enabled='1' WHERE userid=?",encoded,user);
            MenuReviewOracleIT.jdbc.update("INSERT INTO tbl_member_auth(userid,auth) VALUES(?,'ROLE_MEMBER')",user);
        }
        alice=new Client();bob=new Client();
    }
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief MenuReviewHttpIT: cleanup에서 테스트 실행 후 상태 또는 자원을 정리한다.
     * @details 본문에서 호출하는 주요 처리: Arrays.asList, client.post, params, token, client.get, fixture.cleanup. 조건 분기 2개가 있으며 분기별 반환식과 예외는 메서드 상세 및 구현 소스를 참조한다. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.
     * @throws Exception 본문의 해당 예외 발생 조건 또는 호출한 처리에서 이 예외가 전파될 때.
     */
    @After public void cleanup() throws Exception {
        try {
            for(Client client:Arrays.asList(alice,bob)) if(client!=null) {
                client.post("/customLogout",params("_csrf",token(client.get("/customLogin").body)));
            }
        } finally {if(fixture!=null)fixture.cleanup();}
    }

    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief MenuReviewHttpIT: login에서 선언된 입력에 대한 처리 절차를 수행한다.
     * @details 본문에서 호출하는 주요 처리: token, client.get, client.post, params, assertEquals, assertFalse, response.location.contains, assertTrue 등. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.
     * @param client client 테스트 상태 또는 검증 입력(Client).
     * @param user user 테스트 상태 또는 검증 입력(String).
     * @throws Exception 본문의 해당 예외 발생 조건 또는 호출한 처리에서 이 예외가 전파될 때.
     */
    private void login(Client client,String user) throws Exception {
        String csrf=token(client.get("/customLogin").body);
        Response response=client.post("/login",params("username",user,"password",password,"_csrf",csrf));
        assertEquals(302,response.code);assertFalse(response.location.contains("error"));
        assertTrue(client.get(path).body.contains("id=\"new-review\""));
    }
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief MenuReviewHttpIT: params에서 선언된 입력에 대한 처리 절차를 수행한다.
     * @details 본문에서 호출하는 주요 처리: result.put. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.
     * @param pairs pairs 테스트 상태 또는 검증 입력(String...).
     * @return Map<String,String> 형태의 테스트 보조 결과. 분기별 반환식은 구현 소스를 참조한다.
     */
    private Map<String,String> params(String... pairs) {
        Map<String,String> result=new LinkedHashMap<>();for(int i=0;i<pairs.length;i+=2)result.put(pairs[i],pairs[i+1]);return result;
    }
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief MenuReviewHttpIT: token에서 선언된 입력에 대한 처리 절차를 수행한다.
     * @details 본문에서 호출하는 주요 처리: Pattern.compile("[비공개 테스트 값]").matcher, Pattern.compile, assertTrue, m.find, m.group. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.
     * @param html html 테스트 상태 또는 검증 입력(String).
     * @return String 형태의 테스트 보조 결과. 분기별 반환식은 구현 소스를 참조한다.
     */
    private String token(String html) {
        Matcher m=Pattern.compile("name=\"_csrf\"\\s+value=\"([^\"]+)\"").matcher(html);assertTrue("CSRF field missing",m.find());return m.group(1);
    }
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief MenuReviewHttpIT: post에서 선언된 입력에 대한 처리 절차를 수행한다.
     * @details 본문에서 호출하는 주요 처리: params, form.put, token, client.get, client.post. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.
     * @param client client 테스트 상태 또는 검증 입력(Client).
     * @param url url 테스트 상태 또는 검증 입력(String).
     * @param fields fields 테스트 상태 또는 검증 입력(String...).
     * @return Response 형태의 테스트 보조 결과. 분기별 반환식은 구현 소스를 참조한다.
     * @throws Exception 본문의 해당 예외 발생 조건 또는 호출한 처리에서 이 예외가 전파될 때.
     */
    private Response post(Client client,String url,String... fields) throws Exception {
        Map<String,String> form=params(fields);form.put("_csrf",token(client.get(path).body));return client.post(url,form);
    }
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief MenuReviewHttpIT: redirected에서 선언된 입력에 대한 처리 절차를 수행한다.
     * @details 본문에서 호출하는 주요 처리: assertEquals, assertTrue, result.location.endsWith. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.
     * @param result result 테스트 상태 또는 검증 입력(Response).
     */
    private void redirected(Response result) {assertEquals(302,result.code);assertTrue(result.location.endsWith(path));}

    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief anonymousReadAndSecurityFiltersPreserveExistingPages 시나리오의 결과와 예외를 검증한다.
     * @details 본문에서 호출하는 주요 처리: alice.get, assertEquals, assertTrue, popup.body.contains, assertFalse, alice.post, params, missingCsrf.location.endsWith 등. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.
     * @throws Exception 본문의 해당 예외 발생 조건 또는 호출한 처리에서 이 예외가 전파될 때.
     */
    @Test public void anonymousReadAndSecurityFiltersPreserveExistingPages() throws Exception {
        Response popup=alice.get(path);assertEquals(200,popup.code);assertTrue(popup.body.contains("아직 등록된 리뷰가 없습니다."));
        assertFalse(popup.body.contains("sidebar"));assertFalse(popup.body.contains("id=\"new-review\""));
        Response missingCsrf=alice.post(path+"/reviews",params("starScore","5","reviewText","blocked"));
        assertTrue(missingCsrf.code==403 || (missingCsrf.code==302&&missingCsrf.location.endsWith("/accessError")));
        String csrf=token(alice.get("/customLogin").body);
        Response anonymous=alice.post(path+"/reviews",params("starScore","5","reviewText","blocked","_csrf",csrf));
        assertEquals(302,anonymous.code);assertTrue(anonymous.location.endsWith("/customLogin"));
        assertEquals(0,fixture.service.getSummary(fixture.menuId).getReviewCount());
        assertEquals(404,alice.get("/menu/9223372036854775807").code);
        for(String url:Arrays.asList("/category?type=main","/main","/board/list","/customLogin"))assertEquals(200,alice.get(url).code);
        Response admin=alice.get("/admin");assertEquals(302,admin.code);assertTrue(admin.location.endsWith("/customLogin"));
    }

    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief loginCrudPrgXssAndParentSummaryUseCommittedValues 시나리오의 결과와 예외를 검증한다.
     * @details 본문에서 호출하는 주요 처리: alice.get, assertEquals, assertTrue, loginPrompt.location.endsWith, login, redirected, post, MenuReviewOracleIT.mapper.read(fixture.reviewId()).getUserid 등. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.
     * @throws Exception 본문의 해당 예외 발생 조건 또는 호출한 처리에서 이 예외가 전파될 때.
     */
    @Test public void loginCrudPrgXssAndParentSummaryUseCommittedValues() throws Exception {
        Response loginPrompt=alice.get(path+"/write");
        assertEquals(302,loginPrompt.code);assertTrue(loginPrompt.location.endsWith("/customLogin"));
        login(alice,fixture.alice);
        Response returnToFood=alice.get(path+"/write");
        redirected(returnToFood);
        String xss="<script>alert('review')</script> 맛있어요";
        redirected(post(alice,path+"/reviews","starScore","5","reviewText",xss,"userid",fixture.bob));
        assertEquals(fixture.alice,MenuReviewOracleIT.mapper.read(fixture.reviewId()).getUserid());
        Response page=alice.get(path);assertEquals(200,page.code);assertTrue(page.body.contains("data-review-saved=\"true\""));
        assertTrue(page.body.contains("&lt;script&gt;"));assertFalse(page.body.contains("<script>alert('review')"));
        assertTrue(page.body.contains("수정 저장"));assertTrue(page.body.contains("삭제"));
        assertFalse(alice.get(path).body.contains("data-review-saved=\"true\""));
        assertTrue(alice.get(path+"/summary").body.contains("\"avgRating\":5.0"));
        Long id=fixture.reviewId();
        redirected(post(alice,path+"/reviews/"+id+"/modify","starScore","2","reviewText","바뀐 한줄평"));
        page=alice.get(path);assertTrue(page.body.contains("바뀐 한줄평"));assertTrue(page.body.contains("수정됨"));assertEquals(2,fixture.storedAverage(),0);
        redirected(post(alice,path+"/reviews/"+id+"/remove"));
        page=alice.get(path);assertTrue(page.body.contains("아직 등록된 리뷰가 없습니다."));assertTrue(page.body.contains("data-review-saved=\"true\""));
        assertTrue(alice.get(path+"/summary").body.contains("\"avgRating\":0.0"));
    }

    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief authenticatedTamperingDuplicatesAndPastDateAreBlocked 시나리오의 결과와 예외를 검증한다.
     * @details 본문에서 호출하는 주요 처리: login, redirected, post, fixture.reviewId, alice.get, assertTrue, duplicate.body.contains, assertFalse 등. JdbcTemplate을 통해 SQL을 직접 실행한다. MyBatis Mapper를 거치지 않는다. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.
     * @throws Exception 본문의 해당 예외 발생 조건 또는 호출한 처리에서 이 예외가 전파될 때.
     */
    @Test public void authenticatedTamperingDuplicatesAndPastDateAreBlocked() throws Exception {
        login(alice,fixture.alice);login(bob,fixture.bob);
        redirected(post(alice,path+"/reviews","starScore","4","reviewText","first"));Long id=fixture.reviewId();
        redirected(post(alice,path+"/reviews","starScore","5","reviewText","duplicate"));
        Response duplicate=alice.get(path);assertTrue(duplicate.body.contains("하루에 한 번"));assertFalse(duplicate.body.contains("data-review-saved=\"true\""));
        assertEquals(1,fixture.service.getSummary(fixture.menuId).getReviewCount());
        assertEquals(403,post(bob,path+"/reviews/"+id+"/modify","starScore","1","reviewText","attack").code);
        assertEquals(403,post(bob,path+"/reviews/"+id+"/remove").code);
        assertFalse(bob.get(path).body.contains("수정 저장"));
        assertEquals(404,post(alice,"/menu/"+fixture.otherMenuId+"/reviews/"+id+"/remove").code);
        MenuReviewOracleIT.jdbc.update("UPDATE tbl_menu_review SET regdate=SYSDATE-1 WHERE review_id=?",id);
        assertEquals(403,post(alice,path+"/reviews/"+id+"/modify","starScore","2","reviewText","late").code);
        assertFalse(alice.get(path).body.contains("수정 저장"));
        redirected(post(alice,path+"/reviews/"+id+"/remove"));assertEquals(0,fixture.storedAverage(),0);
    }

    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief Response 관련 동작을 검증하는 테스트 또는 테스트 보조 클래스
     * @details 패키지 org.zerock.service. 테스트 소스에 선언되어 있다.
     */
    private static class Response {/**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief code: 변환 또는 확인할 코드.
     */
    int code;/**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief body: body 테스트 상태 또는 검증 입력(String).
     */
    String body;/**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief location: location 테스트 상태 또는 검증 입력(String).
     */
    String location;}
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief Client 관련 동작을 검증하는 테스트 또는 테스트 보조 클래스
     * @details 패키지 org.zerock.service. 테스트 소스에 선언되어 있다.
     */
    private static class Client {
        /**
         * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
         * @brief cookies: cookies 테스트 상태 또는 검증 입력(CookieManager).
         * @details 초기화 후 참조를 다시 대입하지 않는 멤버이다.
         */
        final CookieManager cookies=new CookieManager(null,CookiePolicy.ACCEPT_ALL);
        /**
         * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
         * @brief Client: 단건 정보를 조회한다.
         * @details 본문에서 호출하는 주요 처리: request. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.
         * @param path path 테스트 상태 또는 검증 입력(String).
         * @return Response 형태의 테스트 보조 결과. 분기별 반환식은 구현 소스를 참조한다.
         * @throws Exception 본문의 해당 예외 발생 조건 또는 호출한 처리에서 이 예외가 전파될 때.
         */
        Response get(String path)throws Exception{return request(path,null);}
        /**
         * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
         * @brief Client: post에서 선언된 입력에 대한 처리 절차를 수행한다.
         * @details 본문에서 호출하는 주요 처리: request. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.
         * @param path path 테스트 상태 또는 검증 입력(String).
         * @param values values 테스트 상태 또는 검증 입력(Map<String,String>).
         * @return Response 형태의 테스트 보조 결과. 분기별 반환식은 구현 소스를 참조한다.
         * @throws Exception 본문의 해당 예외 발생 조건 또는 호출한 처리에서 이 예외가 전파될 때.
         */
        Response post(String path,Map<String,String> values)throws Exception{return request(path,values);}
        /**
         * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
         * @brief Client: request에서 선언된 입력에 대한 처리 절차를 수행한다.
         * @details 본문에서 호출하는 주요 처리: URI.create, uri.toURL().openConnection, uri.toURL, conn.setInstanceFollowRedirects, conn.setConnectTimeout, conn.setReadTimeout, cookies.get(uri, Collections.emptyMap()).entrySet, cookies.get 등. 조건 분기 3개가 있으며 분기별 반환식과 예외는 메서드 상세 및 구현 소스를 참조한다. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.
         * @param path path 테스트 상태 또는 검증 입력(String).
         * @param values values 테스트 상태 또는 검증 입력(Map<String,String>).
         * @return Response 형태의 테스트 보조 결과. 분기별 반환식은 구현 소스를 참조한다.
         * @throws Exception 본문의 해당 예외 발생 조건 또는 호출한 처리에서 이 예외가 전파될 때.
         */
        Response request(String path,Map<String,String> values)throws Exception {
            URI uri=URI.create(BASE+path);HttpURLConnection conn=(HttpURLConnection)uri.toURL().openConnection();
            conn.setInstanceFollowRedirects(false);conn.setConnectTimeout(5000);conn.setReadTimeout(15000);
            for(Map.Entry<String,List<String>> h:cookies.get(uri,Collections.emptyMap()).entrySet())conn.setRequestProperty(h.getKey(),String.join("; ",h.getValue()));
            if(values!=null){conn.setRequestMethod("POST");conn.setDoOutput(true);conn.setRequestProperty("Content-Type","application/x-www-form-urlencoded; charset=UTF-8");StringBuilder form=new StringBuilder();for(Map.Entry<String,String> e:values.entrySet()){if(form.length()>0)form.append('&');form.append(URLEncoder.encode(e.getKey(),"UTF-8")).append('=').append(URLEncoder.encode(e.getValue(),"UTF-8"));}try(OutputStream out=conn.getOutputStream()){out.write(form.toString().getBytes(StandardCharsets.UTF_8));}}
            Response result=new Response();result.code=conn.getResponseCode();result.location=conn.getHeaderField("Location");cookies.put(uri,conn.getHeaderFields());
            InputStream stream=result.code>=400?conn.getErrorStream():conn.getInputStream();ByteArrayOutputStream bytes=new ByteArrayOutputStream();
            if(stream!=null)try(InputStream in=stream){byte[] buffer=new byte[4096];int n;while((n=in.read(buffer))!=-1)bytes.write(buffer,0,n);}
            result.body=new String(bytes.toByteArray(),StandardCharsets.UTF_8);conn.disconnect();return result;
        }
    }
}
