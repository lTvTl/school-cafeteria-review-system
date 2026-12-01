package org.zerock.service;

import java.util.List;
import java.util.Map;
import javax.sql.DataSource;
import org.springframework.http.HttpStatus;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
public class ActualMenuService {
    private final JdbcTemplate jdbc;

    public ActualMenuService(DataSource source) {
        jdbc = new JdbcTemplate(source);
    }

    public List<Map<String,Object>> search(String query) {
        return jdbc.queryForList("SELECT * FROM (SELECT menu_id id, menu_name name, category FROM tbl_menu"
                + " WHERE INSTR(LOWER(menu_name), LOWER(?)) > 0"
                + " ORDER BY CASE WHEN menu_name = ? THEN 0 ELSE 1 END, menu_name, category, menu_id)"
                + " WHERE ROWNUM <= 10", query.trim(), query.trim());
    }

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
