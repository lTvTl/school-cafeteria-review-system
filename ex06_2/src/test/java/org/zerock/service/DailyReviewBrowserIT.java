package org.zerock.service;

import static org.junit.Assert.*;
import java.io.File;
import java.util.*;
import java.util.concurrent.TimeUnit;
import org.junit.*;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

/** Optional real Chromium test; no browser dependency is added to the application.
 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
 * @brief DailyReviewBrowser 관련 동작을 검증하는 테스트 또는 테스트 보조 클래스
 * @details 패키지 org.zerock.service. 테스트 소스에 선언되어 있다.
 */
public class DailyReviewBrowserIT {
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief realBrowserCrudHoverKeyboardTouchAndIsolation 시나리오의 결과와 예외를 검증한다.
     * @details 본문에서 호출하는 주요 처리: Assume.assumeTrue, Boolean.getBoolean, MenuReviewOracleIT.connect, fixture.fixture, UUID.randomUUID().toString, UUID.randomUUID, Arrays.asList, MenuReviewOracleIT.jdbc.update 등. 조건 분기 2개가 있으며 분기별 반환식과 예외는 메서드 상세 및 구현 소스를 참조한다. JdbcTemplate을 통해 SQL을 직접 실행한다. MyBatis Mapper를 거치지 않는다. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.
     * @throws Exception 본문의 해당 예외 발생 조건 또는 호출한 처리에서 이 예외가 전파될 때.
     */
    @Test public void realBrowserCrudHoverKeyboardTouchAndIsolation() throws Exception {
        Assume.assumeTrue(Boolean.getBoolean("dailyReview.browserTest"));
        MenuReviewOracleIT.connect();
        MenuReviewOracleIT fixture = new MenuReviewOracleIT();
        try {
            fixture.fixture();
            String password=UUID.randomUUID().toString(); String hash=new BCryptPasswordEncoder().encode(password);
            for(String user:Arrays.asList(fixture.alice,fixture.bob)) {
                MenuReviewOracleIT.jdbc.update("UPDATE tbl_member SET userpw=?,enabled='1' WHERE userid=?",hash,user);
                MenuReviewOracleIT.jdbc.update("INSERT INTO tbl_member_auth(userid,auth) VALUES(?,'ROLE_USER')",user);
            }
            ProcessBuilder builder=new ProcessBuilder("node", "src/test/browser/daily-review.browser.js").inheritIO();
            Map<String,String> env=builder.environment();
            env.put("REVIEW_TEST_ALICE",fixture.alice); env.put("REVIEW_TEST_BOB",fixture.bob); env.put("REVIEW_TEST_PASSWORD",password);
            env.put("REVIEW_TEST_MENU",String.valueOf(fixture.menuId));
            env.put("REVIEW_BASE_URL",System.getProperty("dailyReview.baseUrl","http://localhost:8080/controller"));
            env.put("PLAYWRIGHT_MODULE",new File(System.getProperty("dailyReview.playwrightModule","target/server-tools/browser/node_modules/playwright")).getAbsolutePath());
            env.put("CHROME_EXECUTABLE",System.getProperty("dailyReview.chrome","C:\\Program Files\\Google\\Chrome\\Application\\chrome.exe"));
            Process process=builder.start();
            if(!process.waitFor(120,TimeUnit.SECONDS)){process.destroyForcibly();fail("Browser test timed out");}
            assertEquals("See browser assertions above",0,process.exitValue());
        } finally {
            for(String user:Arrays.asList(fixture.alice,fixture.bob))if(user!=null)
                MenuReviewOracleIT.jdbc.update("DELETE FROM tbl_daily_review WHERE userid=?",user);
            fixture.cleanup();
        }
    }
}
