-- ─────────────────────────────────────────────────────────────────────────────
-- hr_management — full schema
-- Run once against MySQL: mysql -u root -p hr_management < schema.sql
-- ─────────────────────────────────────────────────────────────────────────────

CREATE DATABASE IF NOT EXISTS hr_management
    CHARACTER SET utf8mb4
    COLLATE utf8mb4_unicode_ci;

USE hr_management;

-- ── employees ────────────────────────────────────────────────────────────────
CREATE TABLE IF NOT EXISTS employees (
    employee_id INT          PRIMARY KEY AUTO_INCREMENT,
    full_name   VARCHAR(150) NOT NULL,
    job_role    VARCHAR(100) NOT NULL,
    department  VARCHAR(100) NOT NULL,
    salary      DECIMAL(12, 2) NOT NULL,
    hire_date   DATE         NOT NULL
);

-- ── users (application users — login / register) ─────────────────────────────
CREATE TABLE IF NOT EXISTS users (
    id              INT          PRIMARY KEY AUTO_INCREMENT,
    full_name       VARCHAR(150) NOT NULL,
    document_type   VARCHAR(30)  NOT NULL,
    document_number VARCHAR(50)  NOT NULL,
    age             INT,
    role            VARCHAR(30)  NOT NULL DEFAULT 'USER',
    CONSTRAINT uq_document_number UNIQUE (document_number)
);

-- ── contracts ────────────────────────────────────────────────────────────────
CREATE TABLE IF NOT EXISTS contracts (
    id              INT          PRIMARY KEY AUTO_INCREMENT,
    contract_code   VARCHAR(80)  NOT NULL,
    start_date      DATE         NOT NULL,
    end_date        DATE,
    contract_type   VARCHAR(50)  NOT NULL DEFAULT 'Fixed-term',
    employee_name   VARCHAR(150) NOT NULL,
    job_title       VARCHAR(100),
    salary          DECIMAL(12, 2),
    status          VARCHAR(30)  NOT NULL DEFAULT 'Active'
);

-- ── application (used by hiring FK) ──────────────────────────────────────────
CREATE TABLE IF NOT EXISTS application (
    application_id     INT         PRIMARY KEY AUTO_INCREMENT,
    application_date   DATE        NOT NULL,
    status             VARCHAR(50) NOT NULL,
    application_method VARCHAR(50) NOT NULL,
    education_level    VARCHAR(50) NOT NULL,
    applicant_id       INT         NOT NULL,
    vacancy_id         INT         NOT NULL
);

-- ── hiring ───────────────────────────────────────────────────────────────────
CREATE TABLE IF NOT EXISTS hiring (
    hiring_id      INT            PRIMARY KEY AUTO_INCREMENT,
    hiring_date    DATE           NOT NULL,
    contract_type  VARCHAR(50)    NOT NULL,
    final_salary   DECIMAL(12, 2) NOT NULL,
    application_id INT            NOT NULL,
    CONSTRAINT fk_hiring_application
        FOREIGN KEY (application_id)
        REFERENCES application(application_id)
        ON DELETE CASCADE
        ON UPDATE CASCADE
);

-- ── applications (legacy / analytics table) ──────────────────────────────────
CREATE TABLE IF NOT EXISTS applications (
    id                  INT          PRIMARY KEY AUTO_INCREMENT,
    application_date    DATE         NOT NULL,
    status              VARCHAR(50)  NOT NULL,
    application_channel VARCHAR(100) NOT NULL,
    education_level     VARCHAR(100) NOT NULL,
    candidate_id        INT,
    vacancy_id          INT
);

-- ── seed demo user ───────────────────────────────────────────────────────────
INSERT IGNORE INTO users (full_name, document_type, document_number, age, role)
VALUES ('Demo Admin', 'CC', '123456789', 30, 'ADMIN');
