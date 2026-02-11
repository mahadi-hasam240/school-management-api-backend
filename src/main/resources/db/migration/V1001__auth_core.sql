DO $$ BEGIN
CREATE TYPE user_type AS ENUM ('ADMIN','APP');
EXCEPTION WHEN duplicate_object THEN null; END $$;

DO $$ BEGIN
CREATE TYPE user_status AS ENUM ('ACTIVE','DISABLED','LOCKED','PENDING_VERIFICATION');
EXCEPTION WHEN duplicate_object THEN null; END $$;

DO $$ BEGIN
CREATE TYPE client_type AS ENUM ('ADMIN','APP');
EXCEPTION WHEN duplicate_object THEN null; END $$;

CREATE TABLE IF NOT EXISTS users (
                                     id               BIGSERIAL PRIMARY KEY,
                                     email            VARCHAR(190) NOT NULL UNIQUE,
    password_hash    VARCHAR(255) NOT NULL,
    first_name       VARCHAR(120) NOT NULL,
    last_name        VARCHAR(120) NOT NULL,
    mobile_no        VARCHAR(40),
    address_line     TEXT,
    geo_location_id  BIGINT NULL,
    user_type        user_type NOT NULL,
    status           user_status NOT NULL DEFAULT 'ACTIVE',
    email_verified   BOOLEAN NOT NULL DEFAULT FALSE,
    last_login_at    TIMESTAMP NULL,
    created_at       TIMESTAMP NOT NULL DEFAULT now(),
    updated_at       TIMESTAMP NOT NULL DEFAULT now(),
    created_by       VARCHAR(120),
    updated_by       VARCHAR(120),
    is_active        BOOLEAN NOT NULL DEFAULT TRUE
    );

CREATE INDEX IF NOT EXISTS idx_users_type ON users(user_type);
CREATE INDEX IF NOT EXISTS idx_users_status ON users(status);

CREATE TABLE IF NOT EXISTS roles (
                                     id          BIGSERIAL PRIMARY KEY,
                                     name        VARCHAR(80) NOT NULL UNIQUE,
    description VARCHAR(255),
    created_at  TIMESTAMP NOT NULL DEFAULT now(),
    updated_at  TIMESTAMP NOT NULL DEFAULT now()
    );

CREATE TABLE IF NOT EXISTS permissions (
                                           id          BIGSERIAL PRIMARY KEY,
                                           code        VARCHAR(120) NOT NULL UNIQUE,
    module      VARCHAR(80),
    description VARCHAR(255)
    );

CREATE TABLE IF NOT EXISTS role_permissions (
                                                role_id       BIGINT NOT NULL REFERENCES roles(id) ON DELETE CASCADE,
    permission_id BIGINT NOT NULL REFERENCES permissions(id) ON DELETE CASCADE,
    PRIMARY KEY (role_id, permission_id)
    );

CREATE TABLE IF NOT EXISTS user_roles (
                                          user_id BIGINT NOT NULL REFERENCES users(id) ON DELETE CASCADE,
    role_id BIGINT NOT NULL REFERENCES roles(id) ON DELETE CASCADE,
    PRIMARY KEY (user_id, role_id)
    );

CREATE TABLE IF NOT EXISTS refresh_tokens (
                                              id          BIGSERIAL PRIMARY KEY,
                                              user_id     BIGINT NOT NULL REFERENCES users(id) ON DELETE CASCADE,
    client_type client_type NOT NULL,
    token_hash  VARCHAR(255) NOT NULL,
    expires_at  TIMESTAMP NOT NULL,
    revoked_at  TIMESTAMP NULL,
    created_at  TIMESTAMP NOT NULL DEFAULT now(),
    device_id   VARCHAR(120),
    ip          VARCHAR(64),
    user_agent  VARCHAR(255)
    );

CREATE UNIQUE INDEX IF NOT EXISTS uq_refresh_token_hash ON refresh_tokens(token_hash);
CREATE INDEX IF NOT EXISTS idx_refresh_user_client ON refresh_tokens(user_id, client_type);

CREATE TABLE IF NOT EXISTS email_verification_tokens (
                                                         id         BIGSERIAL PRIMARY KEY,
                                                         user_id    BIGINT NOT NULL REFERENCES users(id) ON DELETE CASCADE,
    token_hash VARCHAR(255) NOT NULL,
    expires_at TIMESTAMP NOT NULL,
    used_at    TIMESTAMP NULL,
    created_at TIMESTAMP NOT NULL DEFAULT now()
    );

CREATE TABLE IF NOT EXISTS password_reset_tokens (
                                                     id         BIGSERIAL PRIMARY KEY,
                                                     user_id    BIGINT NOT NULL REFERENCES users(id) ON DELETE CASCADE,
    token_hash VARCHAR(255) NOT NULL,
    expires_at TIMESTAMP NOT NULL,
    used_at    TIMESTAMP NULL,
    created_at TIMESTAMP NOT NULL DEFAULT now()
    );
