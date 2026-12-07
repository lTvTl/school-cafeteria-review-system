package org.zerock.mapper;
import static org.junit.Assert.*;
import java.io.InputStream;


import org.apache.ibatis.builder.xml.XMLMapperBuilder;
import org.apache.ibatis.session.Configuration;
import org.junit.Test;
import org.zerock.domain.MenuReviewVO;

/**
 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
 * @brief MenuReviewMapper 관련 동작을 검증하는 테스트 또는 테스트 보조 클래스
 * @details 패키지 org.zerock.mapper. 테스트 소스에 선언되어 있다.
 */
public class MenuReviewMapperTests {
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief mapperParsesAndBindsAnonymousListingAndWrites 시나리오의 결과와 예외를 검증한다.
     * @details 본문에서 호출하는 주요 처리: getClass().getClassLoader().getResourceAsStream, getClass().getClassLoader, getClass, assertNotNull, config.getSqlFragments, assertFalse, config.hasStatement, MenuReviewMapper.class.getName 등. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.
     * @throws Exception 본문의 해당 예외 발생 조건 또는 호출한 처리에서 이 예외가 전파될 때.
     */
    @Test public void mapperParsesAndBindsAnonymousListingAndWrites() throws Exception {
        Configuration config = new Configuration();
        String resource = "org/zerock/mapper/MenuReviewMapper.xml";
        try (InputStream input = getClass().getClassLoader().getResourceAsStream(resource)) {
            assertNotNull(input);
            new XMLMapperBuilder(input, config, resource, config.getSqlFragments()).parse();
        }
        for (String removed : new String[]{"getDietList", "getDietReviews", "getCount", "insertDietReview", "updateDietReview", "deleteDietReview"}) {
            assertFalse(config.hasStatement(MenuReviewMapper.class.getName() + "." + removed));
        }
        MenuReviewVO review = new MenuReviewVO(); review.setUserid("alice");
        for (String method : new String[]{"insert", "update"}) {
            assertNotNull(config.getMappedStatement(MenuReviewMapper.class.getName() + "." + method).getBoundSql(review));
        }
        for (java.lang.reflect.Method method : MenuReviewMapper.class.getMethods()) {
            assertTrue("Missing mapping: " + method.getName(), config.hasStatement(MenuReviewMapper.class.getName() + "." + method.getName()));
        }
    }
}
