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
public class UserManagementService {
    public enum Writing {
        BOARD("board_write_blocked"), REPLY("reply_write_blocked"), REVIEW("review_write_blocked");
        final String column;
        Writing(String column) { this.column = column; }
    }

    private final JdbcTemplate db;

    public UserManagementService(DataSource source) {
        db = new JdbcTemplate(source);
    }

    public boolean canWrite(String userid, String kind) {
        return db.queryForObject("SELECT COUNT(*) FROM tbl_member WHERE userid=? AND "
                + Writing.valueOf(kind).column + "='N'", Integer.class, userid) == 1;
    }

    public boolean isAdmin(String userid) {
        return db.queryForObject("SELECT COUNT(*) FROM tbl_member_auth WHERE userid=? AND auth='ROLE_ADMIN'",
                Integer.class, userid) > 0;
    }

    public List<Map<String,Object>> list(String search, int page) {
        long start = (page - 1L) * 20 + 1;
        return db.queryForList("SELECT * FROM (SELECT m.userid,m.username,m.board_write_blocked,m.reply_write_blocked,"
                + "m.review_write_blocked, CASE WHEN EXISTS (SELECT 1 FROM tbl_member_auth a WHERE a.userid=m.userid"
                + " AND a.auth='ROLE_ADMIN') THEN 'Y' ELSE 'N' END admin_role, ROW_NUMBER() OVER (ORDER BY m.userid) rn"
                + " FROM tbl_member m WHERE ? IS NULL OR INSTR(LOWER(m.userid),LOWER(?))>0 OR INSTR(LOWER(m.username),LOWER(?))>0)"
                + " WHERE rn BETWEEN ? AND ? ORDER BY rn", search, search, search, start, start + 20);
    }

    @Transactional
    public void update(String actor, String userid, boolean admin, boolean board, boolean reply, boolean review) {
        db.execute("LOCK TABLE tbl_member_auth IN SHARE ROW EXCLUSIVE MODE");
        if (!isAdmin(actor)) throw new ResponseStatusException(HttpStatus.FORBIDDEN);
        if (actor.equals(userid) && !admin)
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "본인의 관리자 권한은 해제할 수 없습니다.");
        int changed = db.update("UPDATE tbl_member SET board_write_blocked=?, reply_write_blocked=?, review_write_blocked=? WHERE userid=?",
                board ? "Y" : "N", reply ? "Y" : "N", review ? "Y" : "N", userid);
        if (changed == 0) throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        if (admin && !isAdmin(userid)) {
            db.update("INSERT INTO tbl_member_auth(userid,auth) VALUES (?,'ROLE_ADMIN')", userid);
        } else if (!admin) {
            db.update("DELETE FROM tbl_member_auth WHERE userid=? AND auth='ROLE_ADMIN'", userid);
            db.update("INSERT INTO tbl_member_auth(userid, auth) SELECT ?, 'ROLE_USER' FROM dual"
                    + " WHERE NOT EXISTS (SELECT 1 FROM tbl_member_auth WHERE userid=?)", userid, userid);
        }
    }
}
