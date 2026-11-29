-- 선택: 선호 메뉴 화면 테스트 DB 전용. SQL Developer에서 별도 연결로 F5.
-- 활성 일반 회원 최대 3명과 기존 메뉴 ID가 작은 순서로 5개를 사용한다.
-- 계정 수가 1명이면 북마크는 1/0개로 구분된다. 기존 리뷰와 북마크는 보존한다.
WHENEVER SQLERROR EXIT SQL.SQLCODE ROLLBACK
SET SERVEROUTPUT ON

DECLARE
    TYPE user_list IS TABLE OF tbl_member.userid%TYPE;
    users_for_test user_list;
    menu_count NUMBER;
    pos NUMBER := 0;
    score NUMBER;
    marker tbl_menu_review.review_text%TYPE;
BEGIN
    SELECT userid BULK COLLECT INTO users_for_test
    FROM (SELECT m.userid FROM tbl_member m
          WHERE m.enabled = 1
            AND EXISTS (SELECT 1 FROM tbl_member_auth a WHERE a.userid=m.userid AND a.auth='ROLE_USER')
            AND NOT EXISTS (SELECT 1 FROM tbl_member_auth a WHERE a.userid=m.userid AND a.auth <> 'ROLE_USER')
          ORDER BY CASE WHEN m.userid='user0' THEN 0 ELSE 1 END, m.userid)
    WHERE ROWNUM <= 3;

    IF users_for_test.COUNT = 0 THEN
        RAISE_APPLICATION_ERROR(-20021, 'An enabled ROLE_USER account is required.');
    END IF;
    SELECT COUNT(*) INTO menu_count FROM tbl_menu WHERE ROWNUM <= 5;
    IF menu_count < 5 THEN
        RAISE_APPLICATION_ERROR(-20022, 'At least five existing menus are required.');
    END IF;

    FOR m IN (SELECT menu_id, menu_name FROM
              (SELECT menu_id, menu_name FROM tbl_menu ORDER BY menu_id) WHERE ROWNUM <= 5
              ORDER BY menu_id) LOOP
        pos := pos + 1;
        score := 6 - pos;
        marker := '[선호메뉴 테스트] ' || score || '점';
        INSERT INTO tbl_menu_review (review_id, menu_id, userid, star_score, review_text)
        SELECT seq_menu_review.NEXTVAL, m.menu_id, users_for_test(1), score, marker FROM dual
        WHERE NOT EXISTS (
            SELECT 1 FROM tbl_menu_review r
            WHERE r.menu_id=m.menu_id AND r.userid=users_for_test(1)
              AND (TRUNC(r.regdate)=TRUNC(SYSDATE) OR r.review_text=marker)
        );
        DBMS_OUTPUT.PUT_LINE(m.menu_name || ' / ' || score || '점 리뷰 추가: ' || SQL%ROWCOUNT);

        FOR i IN 1 .. LEAST(users_for_test.COUNT, GREATEST(score-2, 0)) LOOP
            INSERT INTO tbl_bookmark (bookmark_id, userid, menu_id)
            SELECT seq_bookmark.NEXTVAL, users_for_test(i), m.menu_id FROM dual
            WHERE NOT EXISTS (SELECT 1 FROM tbl_bookmark b
                              WHERE b.userid=users_for_test(i) AND b.menu_id=m.menu_id);
        END LOOP;

        UPDATE tbl_menu SET
            avg_rating=(SELECT NVL(ROUND(AVG(star_score),2),0) FROM tbl_menu_review
                        WHERE menu_id=m.menu_id AND is_deleted=0),
            bookmark_cnt=(SELECT COUNT(*) FROM tbl_bookmark WHERE menu_id=m.menu_id)
        WHERE menu_id=m.menu_id;
    END LOOP;
END;
/
COMMIT;

SELECT menu_id, menu_name, category, avg_rating, bookmark_cnt FROM
    (SELECT menu_id, menu_name, category, avg_rating, bookmark_cnt FROM tbl_menu ORDER BY menu_id)
WHERE ROWNUM <= 5 ORDER BY menu_id;
