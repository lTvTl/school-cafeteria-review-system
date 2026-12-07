package org.zerock.mapper;

import static org.junit.Assert.*;
import java.util.*;
import org.apache.ibatis.mapping.BoundSql;
import org.apache.ibatis.session.Configuration;
import org.junit.Test;

/**
 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
 * @brief BookmarkMapperXml 관련 동작을 검증하는 테스트 또는 테스트 보조 클래스
 * @details 패키지 org.zerock.mapper. 테스트 소스에 선언되어 있다.
 */
public class BookmarkMapperXmlTest {
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief allOperationsBindUserAndMenuAndDoNotAlterReviews 시나리오의 결과와 예외를 검증한다.
     * @details 본문에서 호출하는 주요 처리: c.addMapper, p.put, BookmarkMapper.class.getMethods, c.getMappedStatement(BookmarkMapper.class.getName() + "[비공개 테스트 값]" + m.getName()).getBoundSql, c.getMappedStatement, BookmarkMapper.class.getName, m.getName, assertFalse 등. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.
     */
    @Test public void allOperationsBindUserAndMenuAndDoNotAlterReviews() {
        Configuration c=new Configuration();c.addMapper(BookmarkMapper.class);
        Map<String,Object> p=new HashMap<>();p.put("userid","' OR 1=1 --");p.put("menuId",1L);
        for(java.lang.reflect.Method m:BookmarkMapper.class.getMethods()) {
            BoundSql sql=c.getMappedStatement(BookmarkMapper.class.getName()+"."+m.getName()).getBoundSql(p);
            assertFalse(sql.getSql().contains("' OR 1=1"));assertFalse(sql.getParameterMappings().isEmpty());
            assertFalse(sql.getSql().contains("tbl_menu_review"));assertFalse(sql.getSql().contains("tbl_daily_review"));assertFalse(sql.getSql().contains("avg_rating"));
        }
        assertTrue(c.getMappedStatement(BookmarkMapper.class.getName()+".lockMenu").getBoundSql(p).getSql().contains("FOR UPDATE"));
        assertTrue(c.getMappedStatement(BookmarkMapper.class.getName()+".refreshCount").getBoundSql(p).getSql().contains("COUNT(*)"));
    }
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief categoryQueryIncludesUserStateAndActualTotalTogether 시나리오의 결과와 예외를 검증한다.
     * @details 본문에서 호출하는 주요 처리: c.addMapper, p.put, c.getMappedStatement(MenuMapper.class.getName() + "[비공개 테스트 값]").getBoundSql, c.getMappedStatement, MenuMapper.class.getName, assertTrue, sql.getSql().contains, sql.getSql 등. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.
     */
    @Test public void categoryQueryIncludesUserStateAndActualTotalTogether() {
        Configuration c=new Configuration();c.addMapper(MenuMapper.class);Map<String,Object> p=new HashMap<>();p.put("userid",null);p.put("category","MAIN");
        BoundSql sql=c.getMappedStatement(MenuMapper.class.getName()+".getListByCategory").getBoundSql(p);
        assertTrue(sql.getSql().contains("as bookmarked"));assertTrue(sql.getSql().contains("as bookmark_cnt"));
        assertEquals(2,sql.getParameterMappings().size());assertEquals("userid",sql.getParameterMappings().get(0).getProperty());
    }
}
