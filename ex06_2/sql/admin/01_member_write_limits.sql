-- Run once as the application schema owner before deploying user management.
ALTER TABLE tbl_member ADD (
    board_write_blocked CHAR(1) DEFAULT 'N' NOT NULL CHECK (board_write_blocked IN ('Y','N')),
    reply_write_blocked CHAR(1) DEFAULT 'N' NOT NULL CHECK (reply_write_blocked IN ('Y','N')),
    review_write_blocked CHAR(1) DEFAULT 'N' NOT NULL CHECK (review_write_blocked IN ('Y','N'))
);
