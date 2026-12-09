-- Adds tbl_menu.category_confirmed ('Y'/'N') used by AdminMenuCategoryMapper.xml and SchoolMenuImport.java.
-- Run once on an existing installation, as the application schema owner, with Tomcat stopped.
-- Fresh installs already get the column from 01_create_menu.sql; this script then stops at the guard.
-- Oracle DDL commits implicitly.
WHENEVER SQLERROR EXIT SQL.SQLCODE ROLLBACK

DECLARE
    existing_count NUMBER;
BEGIN
    SELECT COUNT(*) INTO existing_count FROM user_tab_columns
    WHERE table_name = 'TBL_MENU' AND column_name = 'CATEGORY_CONFIRMED';
    IF existing_count > 0 THEN
        RAISE_APPLICATION_ERROR(-20016,
            'tbl_menu.category_confirmed already exists. Nothing was changed.');
    END IF;
    SELECT COUNT(*) INTO existing_count FROM user_constraints
    WHERE constraint_name = 'CK_MENU_CATEGORY_CONFIRMED';
    IF existing_count > 0 THEN
        RAISE_APPLICATION_ERROR(-20017, 'Constraint ck_menu_category_confirmed already exists; review first.');
    END IF;
END;
/

-- 'N' = category not yet confirmed by an administrator (new imports start here).
-- 'Y' = category confirmed. Existing rows get 'N' from the DEFAULT, then are corrected below.
ALTER TABLE tbl_menu ADD (
    category_confirmed CHAR(1) DEFAULT 'N' NOT NULL
        CONSTRAINT ck_menu_category_confirmed CHECK (category_confirmed IN ('Y', 'N'))
);

-- Initial values: the admin queue (AdminMenuCategoryMapper "pending") lists only
-- category = 'ETC' AND category_confirmed = 'N'. A menu whose category is already something other
-- than the 'ETC' fallback (MAIN/SIDE/DESSERT/DRINK) was classified deliberately, so it is 'Y'.
-- Existing 'ETC' rows stay 'N' because it cannot be known whether ETC was chosen or defaulted;
-- they will appear in the admin queue only if served in the selected week and can be confirmed there.
UPDATE tbl_menu SET category_confirmed = 'Y' WHERE category <> 'ETC';
COMMIT;

SELECT category, category_confirmed, COUNT(*) AS cnt
FROM tbl_menu GROUP BY category, category_confirmed ORDER BY category, category_confirmed;
