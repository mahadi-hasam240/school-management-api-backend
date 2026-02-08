-- =============================================
-- V20: Create Shamana (Equipment Rental) Tables
-- =============================================

-- 1. shamanas: rental equipment items
CREATE TABLE shamanas (
    id          BIGSERIAL PRIMARY KEY,
    name        VARCHAR(255)   NOT NULL,
    description TEXT           NOT NULL,
    rental_price NUMERIC(12,2) NOT NULL,
    rental_days  INTEGER       NOT NULL DEFAULT 40,
    is_available BOOLEAN       NOT NULL DEFAULT TRUE,
    image_url   VARCHAR(500),
    is_active   BOOLEAN        NOT NULL DEFAULT TRUE,
    created_at  TIMESTAMP      NOT NULL DEFAULT NOW(),
    updated_at  TIMESTAMP
);

CREATE INDEX idx_shamanas_name         ON shamanas (name);
CREATE INDEX idx_shamanas_is_available ON shamanas (is_available);
CREATE INDEX idx_shamanas_is_active    ON shamanas (is_active);
CREATE INDEX idx_shamanas_rental_price ON shamanas (rental_price);

-- 2. shamana_requests: rental requests from users
CREATE TABLE shamana_requests (
    id               BIGSERIAL PRIMARY KEY,
    user_id          VARCHAR(100)   NOT NULL,
    user_name        VARCHAR(200)   NOT NULL,
    user_phone       VARCHAR(40)    NOT NULL,
    address          TEXT           NOT NULL,
    notes            TEXT,
    shamana_id       BIGINT         NOT NULL REFERENCES shamanas(id),
    shamana_name     VARCHAR(255)   NOT NULL,
    rental_price     NUMERIC(12,2)  NOT NULL,
    rental_days      INTEGER        NOT NULL DEFAULT 40,
    start_date       DATE           NOT NULL,
    end_date         DATE           NOT NULL,
    status           VARCHAR(30)    NOT NULL DEFAULT 'PENDING',
    rejection_reason TEXT,
    is_active        BOOLEAN        NOT NULL DEFAULT TRUE,
    created_at       TIMESTAMP      NOT NULL DEFAULT NOW(),
    approved_at      TIMESTAMP,
    updated_at       TIMESTAMP,

    CONSTRAINT chk_shamana_request_status
        CHECK (status IN ('PENDING','APPROVED','REJECTED','COMPLETED','CANCELLED'))
);

CREATE INDEX idx_shamana_requests_user_id    ON shamana_requests (user_id);
CREATE INDEX idx_shamana_requests_shamana_id ON shamana_requests (shamana_id);
CREATE INDEX idx_shamana_requests_status     ON shamana_requests (status);
CREATE INDEX idx_shamana_requests_start_date ON shamana_requests (start_date);
CREATE INDEX idx_shamana_requests_created_at ON shamana_requests (created_at);
CREATE INDEX idx_shamana_requests_user_status ON shamana_requests (user_id, status);
