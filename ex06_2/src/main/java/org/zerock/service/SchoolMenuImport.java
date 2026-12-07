package org.zerock.service;

import java.sql.Date;
import java.time.LocalDate;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.sql.DataSource;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.zerock.domain.DailyDietVO;

/**
 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
 * @brief 수집 식단의 데이터베이스 저장 기능을 담당하는 클래스
 * @details 패키지 org.zerock.service. 운영 소스에 선언되어 있다.
 */
@Service
public class SchoolMenuImport {
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief jdbc: SQL을 실행하는 JDBC 도우미.
     * @details 초기화 후 참조를 다시 대입하지 않는 멤버이다.
     */
    private final JdbcTemplate jdbc;

    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief 수집 식단의 데이터베이스 저장 객체의 초기 상태와 의존 객체를 설정한다.
     * @details 선언된 값을 사용하며 구현 소스의 반환·대입 절차를 따른다.
     * @param dataSource DB 연결을 제공하는 데이터 소스.
     */
    public SchoolMenuImport(DataSource dataSource) {
        this.jdbc = new JdbcTemplate(dataSource);
    }

    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief 수집 식단의 데이터베이스 저장: 기존 끼니를 보존하면서 수집 식단과 메뉴를 저장한다.
     * @details Spring 트랜잭션 경계에서 변경을 수행한다. 본문에서 호출하는 주요 처리: jdbc.execute, week.entrySet, Date.valueOf, day.getKey, jdbc.queryForList, day.getValue, existing.contains, row.getMealTime 등. 조건 분기 3개가 있으며 분기별 반환식과 예외는 메서드 상세 및 구현 소스를 참조한다. JdbcTemplate을 통해 SQL을 직접 실행한다. MyBatis Mapper를 거치지 않는다.
     * @param week 날짜별 수집 식단 목록.
     */
    @Transactional
    public void save(Map<LocalDate, List<DailyDietVO>> week) {
        // Serialize imports across server instances before checking for existing meals.
        jdbc.execute("LOCK TABLE tbl_daily_diet IN SHARE ROW EXCLUSIVE MODE NOWAIT");
        jdbc.execute("LOCK TABLE tbl_menu IN SHARE ROW EXCLUSIVE MODE NOWAIT");
        for (Map.Entry<LocalDate, List<DailyDietVO>> day : week.entrySet()) {
            Date date = Date.valueOf(day.getKey());
            Set<String> existing = new HashSet<>(jdbc.queryForList(
                    "SELECT DISTINCT meal_time FROM tbl_daily_diet WHERE serve_date = ?", String.class, date));
            for (DailyDietVO row : day.getValue()) {
                if (existing.contains(row.getMealTime())) continue;
                Long id;
                if ("ETC".equals(row.getCategory())) {
                    id = jdbc.queryForObject("SELECT COALESCE("
                            + "MIN(CASE WHEN category_confirmed = 'Y' THEN menu_id END), "
                            + "MIN(CASE WHEN category = 'ETC' THEN menu_id END)) "
                            + "FROM tbl_menu WHERE menu_name = ? AND category <> 'MAIN'",
                            Long.class, row.getMenuName());
                } else {
                    id = jdbc.queryForObject("SELECT MIN(menu_id) FROM tbl_menu WHERE menu_name = ? AND category = ?",
                            Long.class, row.getMenuName(), row.getCategory());
                }
                if (id == null) {
                    id = jdbc.queryForObject("SELECT seq_menu.NEXTVAL FROM dual", Long.class);
                    jdbc.update("INSERT INTO tbl_menu (menu_id, menu_name, category) VALUES (?, ?, ?)",
                            id, row.getMenuName(), row.getCategory());
                }
                jdbc.update("INSERT INTO tbl_daily_diet (diet_id, serve_date, meal_time, planned_menu_id) "
                        + "SELECT seq_diet.NEXTVAL, ?, ?, ? FROM dual WHERE NOT EXISTS "
                        + "(SELECT 1 FROM tbl_daily_diet WHERE serve_date = ? AND meal_time = ? AND planned_menu_id = ?)",
                        date, row.getMealTime(), id, date, row.getMealTime(), id);
            }
        }
    }
}
