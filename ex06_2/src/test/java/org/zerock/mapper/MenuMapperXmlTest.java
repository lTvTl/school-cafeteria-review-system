package org.zerock.mapper;

import static org.junit.Assert.*;

import java.util.HashMap;
import java.util.Map;

import org.apache.ibatis.mapping.BoundSql;
import org.apache.ibatis.mapping.ResultMap;
import org.apache.ibatis.mapping.ResultMapping;
import org.apache.ibatis.session.Configuration;
import org.junit.Before;
import org.junit.Test;
import org.zerock.domain.MenuVO;

/**
 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
 * @brief MenuMapperXml 관련 동작을 검증하는 테스트 또는 테스트 보조 클래스
 * @details 패키지 org.zerock.mapper. 테스트 소스에 선언되어 있다.
 */
public class MenuMapperXmlTest {
	/**
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @brief configuration: configuration 테스트 상태 또는 검증 입력(Configuration).
	 */
	private Configuration configuration;
	/**
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @brief PREFIX: PREFIX 테스트 상태 또는 검증 입력(String).
	 * @details 초기화 후 참조를 다시 대입하지 않는 멤버이다.
	 */
	private static final String PREFIX = "org.zerock.mapper.MenuMapper.";

	/**
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @brief MenuMapperXmlTest: loadMapperFromClasspath에서 선언된 입력에 대한 처리 절차를 수행한다.
	 * @details 본문에서 호출하는 주요 처리: configuration.addMapper. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.
	 */
	@Before
	public void loadMapperFromClasspath() {
		configuration = new Configuration();
		// Same interface/XML classpath discovery used by MyBatis-Spring scanning.
		configuration.addMapper(MenuMapper.class);
	}

	/**
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @brief explicitResultMapIncludesEveryColumn 시나리오의 결과와 예외를 검증한다.
	 * @details 본문에서 호출하는 주요 처리: configuration.getResultMap, assertEquals, resultMap.getType, resultMap.getResultMappings, actual.put, mapping.getColumn, mapping.getProperty, actual.size 등. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.
	 */
	@Test
	public void explicitResultMapIncludesEveryColumn() {
		ResultMap resultMap = configuration.getResultMap(PREFIX + "menuResultMap");
		assertEquals(MenuVO.class, resultMap.getType());
		Map<String, String> actual = new HashMap<>();
		for (ResultMapping mapping : resultMap.getResultMappings()) {
			actual.put(mapping.getColumn(), mapping.getProperty());
		}
		assertEquals(7, actual.size());
		assertEquals("bookmarked", actual.get("bookmarked"));
		assertEquals("menuId", actual.get("menu_id"));
		assertEquals("menuName", actual.get("menu_name"));
		assertEquals("category", actual.get("category"));
		assertEquals("avgRating", actual.get("avg_rating"));
		assertEquals("bookmarkCnt", actual.get("bookmark_cnt"));
		assertEquals("regDate", actual.get("regdate"));
	}

	/**
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @brief categoryQueriesBindValuesRatherThanInterpolateSql 시나리오의 결과와 예외를 검증한다.
	 * @details 본문에서 호출하는 주요 처리: params.put, configuration.getMappedStatement(PREFIX + statement).getBoundSql, configuration.getMappedStatement, bound.getSql().replaceAll("[비공개 테스트 값]", "[비공개 테스트 값]").trim, bound.getSql().replaceAll, bound.getSql, assertTrue, sql.contains 등. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.
	 */
	@Test
	public void categoryQueriesBindValuesRatherThanInterpolateSql() {
		Map<String, Object> params = new HashMap<>();
		String injection = "MAIN' OR 1=1--";
		params.put("category", injection);
		for (String statement : new String[] { "getListByCategory", "getCountByCategory" }) {
			BoundSql bound = configuration.getMappedStatement(PREFIX + statement).getBoundSql(params);
			String sql = bound.getSql().replaceAll("\\s+", " ").trim();
			assertTrue(sql.contains("where category = ?"));
			assertFalse(sql.contains(injection));
			assertTrue(bound.getParameterMappings().stream().anyMatch(p -> p.getProperty().equals("category")));
		}
	}

	/**
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @brief listOrderingAndDetailParameterAreRegistered 시나리오의 결과와 예외를 검증한다.
	 * @details 본문에서 호출하는 주요 처리: configuration.getMappedStatement(PREFIX + statement).getBoundSql(null).getSql, configuration.getMappedStatement(PREFIX + statement).getBoundSql, configuration.getMappedStatement, assertTrue, sql.contains, configuration.getMappedStatement(PREFIX + "[비공개 테스트 값]").getBoundSql, detail.getSql().contains, detail.getSql 등. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.
	 */
	@Test
	public void listOrderingAndDetailParameterAreRegistered() {
		for (String statement : new String[] { "getList", "getListByCategory" }) {
			String sql = configuration.getMappedStatement(PREFIX + statement).getBoundSql(null).getSql();
			assertTrue(sql.contains("order by menu_name asc, menu_id asc"));
		}
		BoundSql detail = configuration.getMappedStatement(PREFIX + "read").getBoundSql(null);
		assertTrue(detail.getSql().contains("where menu_id = ?"));
		assertEquals("menuId", detail.getParameterMappings().get(0).getProperty());
	}

	/**
	 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
	 * @brief bookmarkedListQueryBindsUseridAndJoinsMenusInRecentOrder 시나리오의 결과와 예외를 검증한다.
	 * @details 본문에서 호출하는 주요 처리: params.put, configuration.getMappedStatement(PREFIX + "[비공개 테스트 값]").getBoundSql, configuration.getMappedStatement, bound.getSql().replaceAll("[비공개 테스트 값]", "[비공개 테스트 값]").trim, bound.getSql().replaceAll, bound.getSql, assertTrue, sql.contains 등. 테스트 코드이며 운영 요청 처리 경로가 아니다. DB·HTTP·브라우저 통합 테스트의 실행 조건은 검증 보고서를 참조한다.
	 */
	@Test
	public void bookmarkedListQueryBindsUseridAndJoinsMenusInRecentOrder() {
		Map<String, Object> params = new HashMap<>();
		String injection = "alice' OR 1=1--";
		params.put("userid", injection);
		BoundSql bound = configuration.getMappedStatement(PREFIX + "getBookmarkedListByUserid").getBoundSql(params);
		String sql = bound.getSql().replaceAll("\\s+", " ").trim();
		assertTrue(sql.contains("from tbl_bookmark b"));
		assertTrue(sql.contains("join tbl_menu m on m.menu_id = b.menu_id"));
		assertTrue(sql.contains("where b.userid = ?"));
		assertTrue(sql.contains("order by b.regdate desc, b.bookmark_id desc"));
		assertFalse(sql.contains(injection));
		assertEquals(1, bound.getParameterMappings().size());
		assertEquals("userid", bound.getParameterMappings().get(0).getProperty());
	}
}
