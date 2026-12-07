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
 * @brief 회원 권한과 작성 제한 처리를 담당하는 서비스
 * @details 패키지 org.zerock.service. 운영 소스에 선언되어 있다.
 */
@Service
public class UserManagementService {
    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief 작성 제한 종류별 DB 컬럼 값을 정의하는 열거형
     * @details 패키지 org.zerock.service. 운영 소스에 선언되어 있다.
     * @see org.zerock.service.UserManagementService.Writing
     */
    public enum Writing {
        /**
         * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
         * @brief BOARD: BOARD 처리 데이터(Writing).
         * @details 초기화 후 참조를 다시 대입하지 않는 멤버이다.
         */
        BOARD("board_write_blocked"), /**
         * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
         * @brief REPLY: REPLY 처리 데이터(Writing).
         * @details 초기화 후 참조를 다시 대입하지 않는 멤버이다.
         */
        REPLY("reply_write_blocked"), /**
         * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
         * @brief REVIEW: REVIEW 처리 데이터(Writing).
         * @details 초기화 후 참조를 다시 대입하지 않는 멤버이다.
         */
        REVIEW("review_write_blocked");
        /**
         * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
         * @brief column: 작성 제한에 대응하는 DB 컬럼명.
         * @details 초기화 후 참조를 다시 대입하지 않는 멤버이다.
         */
        final String column;
        /**
         * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
         * @brief 작성 제한 종류별 DB 컬럼 객체의 초기 상태와 의존 객체를 설정한다.
         * @details 선언된 값을 사용하며 구현 소스의 반환·대입 절차를 따른다.
         * @param column 작성 제한에 대응하는 DB 컬럼명.
         */
        Writing(String column) { this.column = column; }
    }

    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief db: SQL을 실행하는 JDBC 도우미.
     * @details 초기화 후 참조를 다시 대입하지 않는 멤버이다.
     */
    private final JdbcTemplate db;

    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief 회원 권한과 작성 제한 객체의 초기 상태와 의존 객체를 설정한다.
     * @details 선언된 값을 사용하며 구현 소스의 반환·대입 절차를 따른다.
     * @param source 주입받는 데이터 소스 또는 조회 SQL 조각.
     */
    public UserManagementService(DataSource source) {
        db = new JdbcTemplate(source);
    }

    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief 회원 권한과 작성 제한: 해당 회원의 작성 제한 여부를 DB에서 확인한다.
     * @details 본문에서 호출하는 주요 처리: db.queryForObject, Writing.valueOf. JdbcTemplate을 통해 SQL을 직접 실행한다. MyBatis Mapper를 거치지 않는다.
     * @param userid 회원 식별 아이디.
     * @param kind 작성 제한 종류(BOARD, REPLY, REVIEW).
     * @return 회원이 존재하고 해당 작성 제한 컬럼이 N이면 true, 아니면 false.
     */
    public boolean canWrite(String userid, String kind) {
        return db.queryForObject("SELECT COUNT(*) FROM tbl_member WHERE userid=? AND "
                + Writing.valueOf(kind).column + "='N'", Integer.class, userid) == 1;
    }

    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief 회원 권한과 작성 제한: DB에 관리자 권한이 존재하는지 확인한다.
     * @details 본문에서 호출하는 주요 처리: db.queryForObject. JdbcTemplate을 통해 SQL을 직접 실행한다. MyBatis Mapper를 거치지 않는다.
     * @param userid 회원 식별 아이디.
     * @return 해당 회원의 ROLE_ADMIN 권한 행이 하나 이상이면 true, 아니면 false.
     */
    public boolean isAdmin(String userid) {
        return db.queryForObject("SELECT COUNT(*) FROM tbl_member_auth WHERE userid=? AND auth='ROLE_ADMIN'",
                Integer.class, userid) > 0;
    }

    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief 회원 권한과 작성 제한: 조건에 맞는 목록을 조회한다.
     * @details 본문에서 호출하는 주요 처리: db.queryForList. JdbcTemplate을 통해 SQL을 직접 실행한다. MyBatis Mapper를 거치지 않는다.
     * @param search 회원 아이디 또는 이름 검색어.
     * @param page 요청 또는 응답 페이지 번호.
     * @return 조건에 해당하는 데이터 목록. 조회 결과가 없을 때의 빈 목록 처리는 구현 및 SQL을 참조한다.
     */
    public List<Map<String,Object>> list(String search, int page) {
        long start = (page - 1L) * 20 + 1;
        return db.queryForList("SELECT * FROM (SELECT m.userid,m.username,m.board_write_blocked,m.reply_write_blocked,"
                + "m.review_write_blocked, CASE WHEN EXISTS (SELECT 1 FROM tbl_member_auth a WHERE a.userid=m.userid"
                + " AND a.auth='ROLE_ADMIN') THEN 'Y' ELSE 'N' END admin_role, ROW_NUMBER() OVER (ORDER BY m.userid) rn"
                + " FROM tbl_member m WHERE ? IS NULL OR INSTR(LOWER(m.userid),LOWER(?))>0 OR INSTR(LOWER(m.username),LOWER(?))>0)"
                + " WHERE rn BETWEEN ? AND ? ORDER BY rn", search, search, search, start, start + 20);
    }

    /**
     * 문서화 분석: 실제 선언과 본문을 기준으로 작성.
     * @brief 관리자 자격과 자기 권한 해제 금지를 확인하고 회원 권한·작성 제한을 변경한다.
     * @details Spring 트랜잭션 경계에서 변경을 수행한다. 본문에서 호출하는 주요 처리: db.execute, isAdmin, actor.equals, db.update. 조건 분기 5개가 있으며 분기별 반환식과 예외는 메서드 상세 및 구현 소스를 참조한다. JdbcTemplate을 통해 SQL을 직접 실행한다. MyBatis Mapper를 거치지 않는다.
     * @param actor 관리 작업을 수행하는 사용자 아이디.
     * @param userid 회원 식별 아이디.
     * @param admin 관리자 권한 부여 여부.
     * @param board 게시글 작성 제한 여부(true이면 차단).
     * @param reply 댓글 작성 제한 여부(true이면 차단).
     * @param review 리뷰 작성 제한 여부(true이면 차단).
     * @throws ResponseStatusException 본문의 해당 예외 발생 조건 또는 호출한 처리에서 이 예외가 전파될 때.
     */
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
