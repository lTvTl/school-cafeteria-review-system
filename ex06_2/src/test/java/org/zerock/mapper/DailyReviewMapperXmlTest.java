package org.zerock.mapper;

import static org.junit.Assert.*;
import java.util.*;
import org.apache.ibatis.mapping.BoundSql;
import org.apache.ibatis.session.Configuration;
import org.junit.Test;

/**
 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
 * @brief DailyReviewMapperXml 관련 동작을 검증하는 테스트 또는 테스트 보조 클래스
 * @details 패키지 org.zerock.mapper. 테스트 소스에 선언되어 있다.
 */
public class DailyReviewMapperXmlTest {
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief statementsBindValuesAndNeverTouchMenuOrDietData 시나리오의 결과와 예외를 검증한다.
     * @details 본문에서 호출하는 주요 처리: c.addMapper, p.put, DailyReviewMapper.class.getMethods, c.getMappedStatement(DailyReviewMapper.class.getName() + "[비공개 테스트 값]" + method.getName()).getBoundSql, c.getMappedStatement, DailyReviewMapper.class.getName, method.getName, assertFalse 등. 조건 분기 1개가 있으며 분기별 반환식과 예외는 메서드 상세 및 구현 소스를 참조한다. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.
     */
    @Test public void statementsBindValuesAndNeverTouchMenuOrDietData() {
        Configuration c = new Configuration(); c.addMapper(DailyReviewMapper.class);
        Map<String,Object> p = new HashMap<>(); p.put("userid","' OR 1=1 --"); p.put("reviewText","<script>x</script>");
        for (java.lang.reflect.Method method : DailyReviewMapper.class.getMethods()) {
            BoundSql sql = c.getMappedStatement(DailyReviewMapper.class.getName()+"."+method.getName()).getBoundSql(p);
            assertFalse(sql.getSql().contains("' OR 1=1 --")); assertFalse(sql.getSql().contains("<script>"));
            assertFalse(sql.getSql().contains("tbl_menu")); assertFalse(sql.getSql().contains("tbl_daily_diet"));
            if (!method.getName().equals("today")) assertFalse(sql.getParameterMappings().isEmpty());
        }
        for (String id : Arrays.asList("today","insert","update","read"))
            assertTrue(c.getMappedStatement(DailyReviewMapper.class.getName()+"."+id).getBoundSql(p).getSql().contains("Asia/Seoul"));
        c.addMapper(MenuReviewMapper.class);
        for (java.lang.reflect.Method method : MenuReviewMapper.class.getMethods())
            assertFalse(c.getMappedStatement(MenuReviewMapper.class.getName()+"."+method.getName()).getBoundSql(p).getSql().contains("tbl_daily_review"));
    }
}
