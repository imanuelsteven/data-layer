-- =====================================================================
-- FIFAPP_CREDIT SCHEMA - ORACLE 11g COMPATIBLE VERSION
-- Single-run script. Safe to re-run (drops existing objects first).
-- Notes on conversion from PostgreSQL:
--   * Oracle 11g has no IDENTITY columns -> SEQUENCE + BEFORE INSERT TRIGGER
--   * Oracle 11g has no BOOLEAN -> NUMBER(1) CHECK (col IN (0,1))
--   * TEXT -> CLOB
--   * VARCHAR -> VARCHAR2
--   * NUMERIC(p,s) -> NUMBER(p,s)
--   * CURRENT_TIMESTAMP -> SYSTIMESTAMP (DEFAULT)
--   * DROP TABLE IF EXISTS / DROP SCHEMA IF EXISTS -> wrapped in PL/SQL
--     blocks that swallow ORA-00942 / ORA-00955 / ORA-02289 etc.
--   * No native schema-drop statement in 11g; this script instead drops
--     every object that belongs to this logical model, in dependency
--     order, inside the current connected schema/user.
-- =====================================================================

-- ---------------------------------------------------------------------
-- 1. DROP EXISTING OBJECTS (tables, sequences, triggers) IF THEY EXIST
-- ---------------------------------------------------------------------
BEGIN
   FOR t IN (
      SELECT table_name FROM user_tables
      WHERE table_name IN (
         'AUDIT_LOGS','PAYMENTS','INSTALLMENTS','RISK_ASSESSMENTS',
         'CREDIT_APPLICATIONS','VEHICLES','DEALERS','CUSTOMERS',
         'USERS','BRANCHES'
      )
   ) LOOP
      EXECUTE IMMEDIATE 'DROP TABLE ' || t.table_name || ' CASCADE CONSTRAINTS PURGE';
   END LOOP;
END;
/

BEGIN
   FOR s IN (
      SELECT sequence_name FROM user_sequences
      WHERE sequence_name IN (
         'SEQ_BRANCHES','SEQ_USERS','SEQ_CUSTOMERS','SEQ_DEALERS',
         'SEQ_VEHICLES','SEQ_CREDIT_APPLICATIONS','SEQ_RISK_ASSESSMENTS',
         'SEQ_INSTALLMENTS','SEQ_PAYMENTS','SEQ_AUDIT_LOGS'
      )
   ) LOOP
      EXECUTE IMMEDIATE 'DROP SEQUENCE ' || s.sequence_name;
   END LOOP;
END;
/

-- ---------------------------------------------------------------------
-- 2. TABLE: BRANCHES
-- ---------------------------------------------------------------------
CREATE TABLE branches (
    id           NUMBER         NOT NULL,
    branch_code  VARCHAR2(20)   NOT NULL,
    branch_name  VARCHAR2(100)  NOT NULL,
    region       VARCHAR2(100),
    city         VARCHAR2(100),
    address      CLOB,
    created_at   TIMESTAMP      DEFAULT SYSTIMESTAMP NOT NULL,
    updated_at   TIMESTAMP      DEFAULT SYSTIMESTAMP NOT NULL,
    CONSTRAINT pk_branches PRIMARY KEY (id),
    CONSTRAINT uq_branches_code UNIQUE (branch_code)
);

CREATE SEQUENCE seq_branches START WITH 1 INCREMENT BY 1 NOCACHE;

CREATE OR REPLACE TRIGGER trg_branches_bi
BEFORE INSERT ON branches
FOR EACH ROW
BEGIN
   IF :NEW.id IS NULL THEN
      SELECT seq_branches.NEXTVAL INTO :NEW.id FROM dual;
   END IF;
END;
/

-- ---------------------------------------------------------------------
-- 3. TABLE: USERS
-- ---------------------------------------------------------------------
CREATE TABLE users (
    id               NUMBER        NOT NULL,
    branch_id        NUMBER,
    employee_number  VARCHAR2(30)  NOT NULL,
    username         VARCHAR2(50)  NOT NULL,
    full_name        VARCHAR2(100) NOT NULL,
    role             VARCHAR2(50)  NOT NULL,
    is_active        NUMBER(1)     DEFAULT 1 NOT NULL,
    created_at       TIMESTAMP     DEFAULT SYSTIMESTAMP NOT NULL,
    updated_at       TIMESTAMP     DEFAULT SYSTIMESTAMP NOT NULL,
    CONSTRAINT pk_users PRIMARY KEY (id),
    CONSTRAINT uq_users_employee_number UNIQUE (employee_number),
    CONSTRAINT uq_users_username UNIQUE (username),
    CONSTRAINT fk_users_branch FOREIGN KEY (branch_id) REFERENCES branches(id),
    CONSTRAINT chk_users_role CHECK (
        role IN ('AGENT', 'CREDIT_ANALYST', 'SUPERVISOR', 'ADMIN', 'COLLECTION')
    ),
    CONSTRAINT chk_users_is_active CHECK (is_active IN (0,1))
);

CREATE SEQUENCE seq_users START WITH 1 INCREMENT BY 1 NOCACHE;

CREATE OR REPLACE TRIGGER trg_users_bi
BEFORE INSERT ON users
FOR EACH ROW
BEGIN
   IF :NEW.id IS NULL THEN
      SELECT seq_users.NEXTVAL INTO :NEW.id FROM dual;
   END IF;
END;
/

-- ---------------------------------------------------------------------
-- 4. TABLE: CUSTOMERS
-- ---------------------------------------------------------------------
CREATE TABLE customers (
    id               NUMBER         NOT NULL,
    customer_number  VARCHAR2(30)   NOT NULL,
    full_name        VARCHAR2(100)  NOT NULL,
    nik              VARCHAR2(30)   NOT NULL,
    birth_date       DATE,
    gender           VARCHAR2(20),
    phone_number     VARCHAR2(30),
    email            VARCHAR2(100),
    address          CLOB,
    city             VARCHAR2(100),
    occupation       VARCHAR2(100),
    monthly_income   NUMBER(18,2),
    income_range     VARCHAR2(50),
    created_at       TIMESTAMP      DEFAULT SYSTIMESTAMP NOT NULL,
    updated_at       TIMESTAMP      DEFAULT SYSTIMESTAMP NOT NULL,
    CONSTRAINT pk_customers PRIMARY KEY (id),
    CONSTRAINT uq_customers_number UNIQUE (customer_number),
    CONSTRAINT uq_customers_nik UNIQUE (nik),
    CONSTRAINT chk_customers_gender CHECK (
        gender IS NULL OR gender IN ('MALE', 'FEMALE')
    ),
    CONSTRAINT chk_customers_income_range CHECK (
        income_range IS NULL OR income_range IN ('LOW', 'MEDIUM', 'HIGH', 'VERY_HIGH')
    ),
    CONSTRAINT chk_customers_monthly_income CHECK (
        monthly_income IS NULL OR monthly_income >= 0
    )
);

CREATE SEQUENCE seq_customers START WITH 1 INCREMENT BY 1 NOCACHE;

CREATE OR REPLACE TRIGGER trg_customers_bi
BEFORE INSERT ON customers
FOR EACH ROW
BEGIN
   IF :NEW.id IS NULL THEN
      SELECT seq_customers.NEXTVAL INTO :NEW.id FROM dual;
   END IF;
END;
/

-- ---------------------------------------------------------------------
-- 5. TABLE: DEALERS
-- ---------------------------------------------------------------------
CREATE TABLE dealers (
    id           NUMBER        NOT NULL,
    dealer_code  VARCHAR2(30)  NOT NULL,
    dealer_name  VARCHAR2(100) NOT NULL,
    city         VARCHAR2(100),
    region       VARCHAR2(100),
    is_active    NUMBER(1)     DEFAULT 1 NOT NULL,
    created_at   TIMESTAMP     DEFAULT SYSTIMESTAMP NOT NULL,
    updated_at   TIMESTAMP     DEFAULT SYSTIMESTAMP NOT NULL,
    CONSTRAINT pk_dealers PRIMARY KEY (id),
    CONSTRAINT uq_dealers_code UNIQUE (dealer_code),
    CONSTRAINT chk_dealers_is_active CHECK (is_active IN (0,1))
);

CREATE SEQUENCE seq_dealers START WITH 1 INCREMENT BY 1 NOCACHE;

CREATE OR REPLACE TRIGGER trg_dealers_bi
BEFORE INSERT ON dealers
FOR EACH ROW
BEGIN
   IF :NEW.id IS NULL THEN
      SELECT seq_dealers.NEXTVAL INTO :NEW.id FROM dual;
   END IF;
END;
/

-- ---------------------------------------------------------------------
-- 6. TABLE: VEHICLES
-- ---------------------------------------------------------------------
CREATE TABLE vehicles (
    id                NUMBER        NOT NULL,
    dealer_id         NUMBER,
    vehicle_code      VARCHAR2(30)  NOT NULL,
    brand             VARCHAR2(100) NOT NULL,
    model             VARCHAR2(100) NOT NULL,
    vehicle_type      VARCHAR2(50),
    vehicle_category  VARCHAR2(50),
    production_year   NUMBER(4),
    is_new            NUMBER(1)     DEFAULT 1 NOT NULL,
    price             NUMBER(18,2)  NOT NULL,
    created_at        TIMESTAMP     DEFAULT SYSTIMESTAMP NOT NULL,
    updated_at        TIMESTAMP     DEFAULT SYSTIMESTAMP NOT NULL,
    CONSTRAINT pk_vehicles PRIMARY KEY (id),
    CONSTRAINT uq_vehicles_code UNIQUE (vehicle_code),
    CONSTRAINT fk_vehicles_dealer FOREIGN KEY (dealer_id) REFERENCES dealers(id),
    CONSTRAINT chk_vehicles_type CHECK (
        vehicle_type IS NULL OR vehicle_type IN ('MOTORCYCLE', 'CAR')
    ),
    CONSTRAINT chk_vehicles_category CHECK (
        vehicle_category IS NULL OR vehicle_category IN ('MATIC', 'SPORT', 'SUV', 'MPV', 'COMMERCIAL')
    ),
    CONSTRAINT chk_vehicles_price CHECK (price >= 0),
    CONSTRAINT chk_vehicles_production_year CHECK (
        production_year IS NULL OR production_year BETWEEN 1980 AND 2100
    ),
    CONSTRAINT chk_vehicles_is_new CHECK (is_new IN (0,1))
);

CREATE SEQUENCE seq_vehicles START WITH 1 INCREMENT BY 1 NOCACHE;

CREATE OR REPLACE TRIGGER trg_vehicles_bi
BEFORE INSERT ON vehicles
FOR EACH ROW
BEGIN
   IF :NEW.id IS NULL THEN
      SELECT seq_vehicles.NEXTVAL INTO :NEW.id FROM dual;
   END IF;
END;
/

-- ---------------------------------------------------------------------
-- 7. TABLE: CREDIT_APPLICATIONS
-- ---------------------------------------------------------------------
CREATE TABLE credit_applications (
    id                  NUMBER        NOT NULL,
    application_number  VARCHAR2(30)  NOT NULL,
    customer_id         NUMBER        NOT NULL,
    vehicle_id          NUMBER        NOT NULL,
    branch_id           NUMBER        NOT NULL,
    created_by          NUMBER        NOT NULL,
    application_date    DATE          NOT NULL,
    vehicle_price       NUMBER(18,2)  NOT NULL,
    dp_amount           NUMBER(18,2)  NOT NULL,
    loan_amount         NUMBER(18,2)  NOT NULL,
    approved_amount     NUMBER(18,2),
    tenor_months        NUMBER(5)     NOT NULL,
    interest_rate       NUMBER(5,2),
    status              VARCHAR2(30)  NOT NULL,
    submitted_at        TIMESTAMP,
    approved_at         TIMESTAMP,
    rejected_at         TIMESTAMP,
    manual_review_at    TIMESTAMP,
    cancelled_at        TIMESTAMP,
    decision_reason     CLOB,
    created_at          TIMESTAMP     DEFAULT SYSTIMESTAMP NOT NULL,
    updated_at          TIMESTAMP     DEFAULT SYSTIMESTAMP NOT NULL,
    CONSTRAINT pk_credit_applications PRIMARY KEY (id),
    CONSTRAINT uq_credit_applications_number UNIQUE (application_number),
    CONSTRAINT fk_ca_customer FOREIGN KEY (customer_id) REFERENCES customers(id),
    CONSTRAINT fk_ca_vehicle  FOREIGN KEY (vehicle_id)  REFERENCES vehicles(id),
    CONSTRAINT fk_ca_branch   FOREIGN KEY (branch_id)   REFERENCES branches(id),
    CONSTRAINT fk_ca_created_by FOREIGN KEY (created_by) REFERENCES users(id),
    CONSTRAINT chk_ca_status CHECK (
        status IN ('DRAFT', 'SUBMITTED', 'APPROVED', 'REJECTED', 'MANUAL_REVIEW', 'CANCELLED')
    ),
    CONSTRAINT chk_ca_amounts CHECK (
        vehicle_price >= 0
        AND dp_amount >= 0
        AND loan_amount >= 0
        AND (approved_amount IS NULL OR approved_amount >= 0)
    ),
    CONSTRAINT chk_ca_tenor CHECK (tenor_months > 0),
    CONSTRAINT chk_ca_interest CHECK (
        interest_rate IS NULL OR interest_rate >= 0
    )
);

CREATE SEQUENCE seq_credit_applications START WITH 1 INCREMENT BY 1 NOCACHE;

CREATE OR REPLACE TRIGGER trg_credit_applications_bi
BEFORE INSERT ON credit_applications
FOR EACH ROW
BEGIN
   IF :NEW.id IS NULL THEN
      SELECT seq_credit_applications.NEXTVAL INTO :NEW.id FROM dual;
   END IF;
END;
/

-- ---------------------------------------------------------------------
-- 8. TABLE: RISK_ASSESSMENTS
-- ---------------------------------------------------------------------
CREATE TABLE risk_assessments (
    id                      NUMBER        NOT NULL,
    credit_application_id   NUMBER        NOT NULL,
    assessed_by             NUMBER,
    risk_score              NUMBER(5),
    risk_level              VARCHAR2(30),
    decision                VARCHAR2(30)  NOT NULL,
    income_score            NUMBER(5),
    age_score                NUMBER(5),
    loan_amount_score       NUMBER(5),
    dbr_score                NUMBER(5),
    previous_payment_score  NUMBER(5),
    dbr_percentage          NUMBER(5,2),
    notes                   CLOB,
    assessed_at             TIMESTAMP     NOT NULL,
    created_at              TIMESTAMP     DEFAULT SYSTIMESTAMP NOT NULL,
    updated_at              TIMESTAMP     DEFAULT SYSTIMESTAMP NOT NULL,
    CONSTRAINT pk_risk_assessments PRIMARY KEY (id),
    CONSTRAINT uq_risk_assessments_ca UNIQUE (credit_application_id),
    CONSTRAINT fk_ra_ca FOREIGN KEY (credit_application_id) REFERENCES credit_applications(id),
    CONSTRAINT fk_ra_assessed_by FOREIGN KEY (assessed_by) REFERENCES users(id),
    CONSTRAINT chk_ra_risk_level CHECK (
        risk_level IS NULL OR risk_level IN ('LOW', 'MEDIUM', 'HIGH')
    ),
    CONSTRAINT chk_ra_decision CHECK (
        decision IN ('APPROVED', 'REJECTED', 'MANUAL_REVIEW')
    ),
    CONSTRAINT chk_ra_score CHECK (
        risk_score IS NULL OR risk_score BETWEEN 0 AND 100
    ),
    CONSTRAINT chk_ra_dbr CHECK (
        dbr_percentage IS NULL OR dbr_percentage >= 0
    )
);

CREATE SEQUENCE seq_risk_assessments START WITH 1 INCREMENT BY 1 NOCACHE;

CREATE OR REPLACE TRIGGER trg_risk_assessments_bi
BEFORE INSERT ON risk_assessments
FOR EACH ROW
BEGIN
   IF :NEW.id IS NULL THEN
      SELECT seq_risk_assessments.NEXTVAL INTO :NEW.id FROM dual;
   END IF;
END;
/

-- ---------------------------------------------------------------------
-- 9. TABLE: INSTALLMENTS
-- ---------------------------------------------------------------------
CREATE TABLE installments (
    id                     NUMBER        NOT NULL,
    credit_application_id  NUMBER        NOT NULL,
    installment_number     NUMBER(6)     NOT NULL,
    due_date               DATE          NOT NULL,
    amount                 NUMBER(18,2)  NOT NULL,
    paid_amount            NUMBER(18,2)  DEFAULT 0 NOT NULL,
    outstanding_amount     NUMBER(18,2),
    payment_date           DATE,
    days_overdue           NUMBER(6)     DEFAULT 0 NOT NULL,
    status                 VARCHAR2(30)  NOT NULL,
    created_at             TIMESTAMP     DEFAULT SYSTIMESTAMP NOT NULL,
    updated_at             TIMESTAMP     DEFAULT SYSTIMESTAMP NOT NULL,
    CONSTRAINT pk_installments PRIMARY KEY (id),
    CONSTRAINT uq_installments_application_number UNIQUE (credit_application_id, installment_number),
    CONSTRAINT fk_inst_ca FOREIGN KEY (credit_application_id) REFERENCES credit_applications(id),
    CONSTRAINT chk_installments_status CHECK (
        status IN ('UNPAID', 'PARTIAL_PAID', 'PAID', 'LATE', 'DEFAULTED')
    ),
    CONSTRAINT chk_installments_number CHECK (installment_number > 0),
    CONSTRAINT chk_installments_amount CHECK (
        amount >= 0
        AND paid_amount >= 0
        AND (outstanding_amount IS NULL OR outstanding_amount >= 0)
    ),
    CONSTRAINT chk_installments_days_overdue CHECK (days_overdue >= 0)
);

CREATE SEQUENCE seq_installments START WITH 1 INCREMENT BY 1 NOCACHE;

CREATE OR REPLACE TRIGGER trg_installments_bi
BEFORE INSERT ON installments
FOR EACH ROW
BEGIN
   IF :NEW.id IS NULL THEN
      SELECT seq_installments.NEXTVAL INTO :NEW.id FROM dual;
   END IF;
END;
/

-- ---------------------------------------------------------------------
-- 10. TABLE: PAYMENTS
-- ---------------------------------------------------------------------
CREATE TABLE payments (
    id              NUMBER        NOT NULL,
    installment_id  NUMBER        NOT NULL,
    paid_by         NUMBER,
    payment_number  VARCHAR2(30)  NOT NULL,
    payment_date    DATE          NOT NULL,
    payment_amount  NUMBER(18,2)  NOT NULL,
    payment_method  VARCHAR2(50),
    payment_channel VARCHAR2(50),
    created_at      TIMESTAMP     DEFAULT SYSTIMESTAMP NOT NULL,
    CONSTRAINT pk_payments PRIMARY KEY (id),
    CONSTRAINT uq_payments_number UNIQUE (payment_number),
    CONSTRAINT fk_payments_installment FOREIGN KEY (installment_id) REFERENCES installments(id),
    CONSTRAINT fk_payments_paid_by FOREIGN KEY (paid_by) REFERENCES users(id),
    CONSTRAINT chk_payments_amount CHECK (payment_amount > 0),
    CONSTRAINT chk_payments_method CHECK (
        payment_method IS NULL OR payment_method IN ('CASH', 'TRANSFER', 'VIRTUAL_ACCOUNT', 'AUTODEBIT')
    ),
    CONSTRAINT chk_payments_channel CHECK (
        payment_channel IS NULL OR payment_channel IN ('BRANCH', 'MOBILE_APP', 'BANK', 'PARTNER')
    )
);

CREATE SEQUENCE seq_payments START WITH 1 INCREMENT BY 1 NOCACHE;

CREATE OR REPLACE TRIGGER trg_payments_bi
BEFORE INSERT ON payments
FOR EACH ROW
BEGIN
   IF :NEW.id IS NULL THEN
      SELECT seq_payments.NEXTVAL INTO :NEW.id FROM dual;
   END IF;
END;
/

-- ---------------------------------------------------------------------
-- 11. TABLE: AUDIT_LOGS
-- ---------------------------------------------------------------------
CREATE TABLE audit_logs (
    id           NUMBER        NOT NULL,
    user_id      NUMBER,
    entity_name  VARCHAR2(100) NOT NULL,
    entity_id    NUMBER        NOT NULL,
    action       VARCHAR2(50)  NOT NULL,
    old_value    CLOB,
    new_value    CLOB,
    ip_address   VARCHAR2(50),
    user_agent   CLOB,
    created_at   TIMESTAMP     DEFAULT SYSTIMESTAMP NOT NULL,
    CONSTRAINT pk_audit_logs PRIMARY KEY (id),
    CONSTRAINT fk_audit_logs_user FOREIGN KEY (user_id) REFERENCES users(id),
    CONSTRAINT chk_audit_logs_action CHECK (
        action IN ('CREATE', 'UPDATE', 'DELETE', 'SUBMIT', 'APPROVE', 'REJECT', 'LOGIN', 'PAYMENT')
    )
);

CREATE SEQUENCE seq_audit_logs START WITH 1 INCREMENT BY 1 NOCACHE;

CREATE OR REPLACE TRIGGER trg_audit_logs_bi
BEFORE INSERT ON audit_logs
FOR EACH ROW
BEGIN
   IF :NEW.id IS NULL THEN
      SELECT seq_audit_logs.NEXTVAL INTO :NEW.id FROM dual;
   END IF;
END;
/

COMMIT;