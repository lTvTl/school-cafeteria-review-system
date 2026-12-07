package org.zerock.service;

import java.util.List;
import java.util.Map;
import javax.sql.DataSource;
import org.springframework.http.HttpStatus;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

/**
 * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
 * @brief 실제 제공 메뉴 보정 처리를 담당하는 서비스
 * @details 패키지 org.zerock.service. 운영 소스에 선언되어 있다.
 */
@Service
public class ActualMenuService {
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief jdbc: SQL을 실행하는 JDBC 도우미.
     * @details 초기화 후 참조를 다시 대입하지 않는 멤버이다.
     */
    private final JdbcTemplate jdbc;

    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief 실제 제공 메뉴 보정 객체의 초기 상태와 의존 객체를 설정한다.
     * @details 선언된 값을 사용하며 구현 소스의 반환·대입 절차를 따른다.
     * @param source 주입받는 데이터 소스 또는 조회 SQL 조각.
     */
    public ActualMenuService(DataSource source) {
        jdbc = new JdbcTemplate(source);
    }

    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief 실제 제공 메뉴 보정: 이름으로 메뉴 후보를 검색한다.
     * @details 본문에서 호출하는 주요 처리: jdbc.queryForList, query.trim. JdbcTemplate을 통해 SQL을 직접 실행한다. MyBatis Mapper를 거치지 않는다.
     * @param query 메뉴 검색어.
     * @return 조건에 해당하는 데이터 목록. 조회 결과가 없을 때의 빈 목록 처리는 구현 및 SQL을 참조한다.
     */
    public List<Map<String,Object>> search(String query) {
        return jdbc.queryForList("SELECT * FROM (SELECT menu_id id, menu_name name, category FROM tbl_menu"
                + " WHERE INSTR(LOWER(menu_name), LOWER(?)) > 0"
                + " ORDER BY CASE WHEN menu_name = ? THEN 0 ELSE 1 END, menu_name, category, menu_id)"
                + " WHERE ROWNUM <= 10", query.trim(), query.trim());
    }

    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief 실제 제공 메뉴 보정: 현재 메뉴 번호를 검사하고 실제 제공 메뉴를 교체한다.
     * @details Spring 트랜잭션 경계에서 변경을 수행한다. 본문에서 호출하는 주요 처리: input.trim, name.isEmpty, name.length, jdbc.execute, jdbc.queryForList, rows.isEmpty, rows.get, ((Number)row.get("CURRENT_ID")).longValue 등. 조건 분기 7개가 있으며 분기별 반환식과 예외는 메서드 상세 및 구현 소스를 참조한다. JdbcTemplate을 통해 SQL을 직접 실행한다. MyBatis Mapper를 거치지 않는다.
     * @param dietId 식단 행 식별번호.
     * @param expected 클라이언트가 알고 있는 현재 메뉴 번호(경합 검사).
     * @param input 실제 메뉴 이름 입력.
     * @param selected 선택한 기존 메뉴 번호(null이면 이름으로 조회·생성).
     * @throws ResponseStatusException 본문의 해당 예외 발생 조건 또는 호출한 처리에서 이 예외가 전파될 때.
     */
    @Transactional
    public void replace(long dietId, long expected, String input, Long selected) {
        String name = input.trim();
        if (name.isEmpty() || name.length() > 100)
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST);
        // Match the import lock order. Serialize duplicate checks across the meal's rows.
        jdbc.execute("LOCK TABLE tbl_daily_diet IN SHARE ROW EXCLUSIVE MODE");
        List<Map<String,Object>> rows = jdbc.queryForList("SELECT d.planned_menu_id, NVL(d.actual_menu_id,d.planned_menu_id) current_id,"
                + " d.meal_time, m.category FROM tbl_daily_diet d JOIN tbl_menu m ON m.menu_id=d.planned_menu_id"
                + " WHERE d.diet_id=? AND d.serve_date=TRUNC(SYSDATE)", dietId);
        if (rows.isEmpty()) throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        Map<String,Object> row = rows.get(0);
        if (((Number)row.get("CURRENT_ID")).longValue() != expected)
            throw new ResponseStatusException(HttpStatus.CONFLICT);
        Long id = selected;
        if (id == null) {
            jdbc.execute("LOCK TABLE tbl_menu IN SHARE ROW EXCLUSIVE MODE");
            List<Long> matches = jdbc.queryForList("SELECT menu_id FROM tbl_menu WHERE menu_name=?"
                    + " ORDER BY CASE WHEN category=? THEN 0 ELSE 1 END, menu_id", Long.class, name, row.get("CATEGORY"));
            if (matches.isEmpty()) {
                id = jdbc.queryForObject("SELECT seq_menu.NEXTVAL FROM dual", Long.class);
                try {
                    jdbc.update("INSERT INTO tbl_menu(menu_id,menu_name,category) VALUES(?,?,?)", id, name, row.get("CATEGORY"));
                } catch (org.springframework.dao.DataIntegrityViolationException e) {
                    throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "메뉴 이름을 저장할 수 없습니다.", e);
                }
            } else {
                id = matches.get(0);
            }
        } else if (jdbc.queryForObject("SELECT COUNT(*) FROM tbl_menu WHERE menu_id=? AND menu_name=?", Integer.class, id, name) == 0) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST);
        }
        if (jdbc.queryForObject("SELECT COUNT(*) FROM tbl_daily_diet WHERE serve_date=TRUNC(SYSDATE) AND meal_time=?"
                + " AND diet_id<>? AND NVL(actual_menu_id,planned_menu_id)=?", Integer.class, row.get("MEAL_TIME"), dietId, id) > 0)
            throw new ResponseStatusException(HttpStatus.CONFLICT);
        jdbc.update("UPDATE tbl_daily_diet SET actual_menu_id=?, is_matched=CASE WHEN planned_menu_id=? THEN 'Y' ELSE 'N' END"
                + " WHERE diet_id=?", id, id, dietId);
    }
}
