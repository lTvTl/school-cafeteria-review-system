-- Existing installations of the original 12 script only. Stop the app before applying.
-- Delete only legacy whole-day reviews. Keep menu reviews, reports and sequence IDs.
WHENEVER SQLERROR EXIT SQL.SQLCODE ROLLBACK
DECLARE
    n NUMBER;
BEGIN
    SELECT COUNT(*) INTO n FROM user_tab_columns
    WHERE table_name='TBL_DAILY_REVIEW' AND column_name='MEAL_TIME';
    IF n <> 0 THEN RAISE_APPLICATION_ERROR(-20001, 'Meal column already exists; inspect schema before running.'); END IF;
END;
/
ALTER TABLE tbl_daily_review ADD (meal_time VARCHAR2(10));
DELETE FROM tbl_daily_review WHERE meal_time IS NULL;
ALTER TABLE tbl_daily_review MODIFY (meal_time NOT NULL);
ALTER TABLE tbl_daily_review ADD CONSTRAINT ck_dr_meal CHECK (meal_time IN ('BREAKFAST','LUNCH'));
ALTER TABLE tbl_daily_review DROP CONSTRAINT ux_daily_review_day;
ALTER TABLE tbl_daily_review ADD CONSTRAINT ux_daily_review_day UNIQUE (serve_date,meal_time,userid);
