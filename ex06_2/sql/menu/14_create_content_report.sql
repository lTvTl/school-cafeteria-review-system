CREATE TABLE tbl_content_report (
    report_id NUMBER PRIMARY KEY,
    target_type VARCHAR2(5) NOT NULL CONSTRAINT ck_report_target_type CHECK (target_type IN ('BOARD','MENU','DAILY','REPLY')),
    target_id NUMBER NOT NULL,
    reporter VARCHAR2(50 CHAR) NOT NULL,
    reason VARCHAR2(20 CHAR) NOT NULL,
    detail VARCHAR2(500 CHAR),
    regdate DATE DEFAULT SYSDATE NOT NULL,
    CONSTRAINT uq_content_report UNIQUE (target_type, target_id, reporter)
);
CREATE SEQUENCE seq_content_report;
