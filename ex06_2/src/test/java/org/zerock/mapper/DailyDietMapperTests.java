package org.zerock.mapper;

import static org.junit.Assert.*;
import java.util.HashMap;
import java.util.Map;
import org.apache.ibatis.mapping.BoundSql;
import org.apache.ibatis.session.Configuration;
import org.junit.Test;
import org.zerock.domain.DailyDietVO;

/**
 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
 * @brief DailyDietMapper 관련 동작을 검증하는 테스트 또는 테스트 보조 클래스
 * @details 패키지 org.zerock.mapper. 테스트 소스에 선언되어 있다.
 */
public class DailyDietMapperTests {
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief homeQueryBindsUserAndDateWithoutReviewDependency 시나리오의 결과와 예외를 검증한다.
     * @details 본문에서 호출하는 주요 처리: config.addMapper, params.put, config.getMappedStatement(DailyDietMapper.class.getName() + "[비공개 테스트 값]").getBoundSql, config.getMappedStatement, DailyDietMapper.class.getName, assertFalse, sql.getSql().contains, sql.getSql 등. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.
     */
    @Test public void homeQueryBindsUserAndDateWithoutReviewDependency() {
        Configuration config = new Configuration();
        config.addMapper(DailyDietMapper.class);
        for (String userid : new String[]{null, "user0", "' OR 1=1 --"}) {
            for (int offset = 0; offset <= 1; offset++) {
                Map<String, Object> params = new HashMap<>();
                params.put("userid", userid);
                params.put("dayOffset", offset);
                BoundSql sql = config.getMappedStatement(DailyDietMapper.class.getName() + ".getDietList").getBoundSql(params);
                assertFalse(sql.getSql().contains("tbl_menu_review"));
                assertFalse(sql.getSql().contains("' OR 1=1 --"));
                assertTrue(sql.getSql().contains("tbl_bookmark"));
                assertTrue(sql.getSql().contains("NVL(d.actual_menu_id, d.planned_menu_id)"));
                assertEquals(2, sql.getParameterMappings().size());
                assertEquals("userid", sql.getParameterMappings().get(0).getProperty());
                assertEquals("dayOffset", sql.getParameterMappings().get(1).getProperty());
            }
        }
        assertEquals(boolean.class, config.getReflectorFactory().findForClass(DailyDietVO.class).getSetterType("bookmarked"));
    }
}
