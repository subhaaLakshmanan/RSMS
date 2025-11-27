/*
alter table operator_update_history add column created_by varchar(255);
alter table bulk_service_history add column role varchar(100);
alter table bulk_service_history add column username varchar(50);
alter table mso_master add column ishybridmso boolean not null default 0;


CREATE TABLE reconciliationreport (
    id INT NOT NULL AUTO_INCREMENT PRIMARY KEY,
    smsproductname VARCHAR(100),
    smsproductid INT not null DEFAULT 0,
    casproductname VARCHAR(100),
    casproductid INT not null DEFAULT 0,
    producttype INT not null DEFAULT 0,
    syncdate DATETIME DEFAULT CURRENT_TIMESTAMP,
    ismismatch TINYINT(1) not null DEFAULT 0,
    smsproductlist TEXT,
    casproductlist TEXT,
    mismatchsms TEXT,
    mismatchcas TEXT
);
*/
alter table verification_master modify column isactive boolean not null default 1;

