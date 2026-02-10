-- V1__create_mosque_tables.sql
-- Mosque module - PostgreSQL schema (matches current entities)

-- =========================
-- mosques (extends BaseEntity)
-- =========================
CREATE TABLE IF NOT EXISTS mosques (
                                       id              BIGSERIAL PRIMARY KEY,

                                       name            VARCHAR(255) NOT NULL,
    address         TEXT NOT NULL,

    city            VARCHAR(120),
    district        VARCHAR(120),
    description     TEXT,
    imam            VARCHAR(180),
    phone_number    VARCHAR(40),

    latitude        NUMERIC(10, 7),
    longitude       NUMERIC(10, 7),
    geo_location_id NUMERIC(10),

    created_at      TIMESTAMP NOT NULL DEFAULT now(),
    updated_at      TIMESTAMP NULL DEFAULT now(),
    created_by      VARCHAR(120),
    updated_by      VARCHAR(120),
    is_active       BOOLEAN NOT NULL DEFAULT TRUE,
    CONSTRAINT fk_mosque_geo_location
    FOREIGN KEY (geo_location_id) REFERENCES geo_locations(id)
    ON DELETE CASCADE
    );

CREATE INDEX IF NOT EXISTS idx_mosques_name
    ON mosques (name);

CREATE INDEX IF NOT EXISTS idx_mosques_district_city
    ON mosques (district, city);



-- =========================
-- mosque_prayer_times (1:1 shared PK, NOT BaseEntity)
-- =========================
CREATE TABLE IF NOT EXISTS mosque_prayer_times (
                                                   mosque_id   BIGINT PRIMARY KEY,
                                                   fajr        TIME,
                                                   dhuhr       TIME,
                                                   asr         TIME,
                                                   maghrib     TIME,
                                                   isha        TIME,
                                                   jummah      TIME,
                                                   CONSTRAINT fk_prayer_times_mosque
                                                   FOREIGN KEY (mosque_id) REFERENCES mosques(id)
    ON DELETE CASCADE
    );

-- =========================
-- mosque_tabligh_info (1:1 shared PK, NOT BaseEntity)
-- =========================
CREATE TABLE IF NOT EXISTS mosque_tabligh_info (
                                                   mosque_id   BIGINT PRIMARY KEY,

                                                   five_kaj                                 VARCHAR(255),
    max_man_stay                             VARCHAR(60),
    is_building_concrete                     VARCHAR(60),
    is_foreign_tablig_jatamat_can_stay       VARCHAR(120),
    language_translator                      VARCHAR(255),

    pie_room                                 INT,
    bath_room                                INT,
    toilet_count                             INT,

    high_commode_toilet                      VARCHAR(60),
    is_ac                                    VARCHAR(60),
    female_stay_houses                       VARCHAR(60),

    three_chilla_member                      INT,
    one_chilla_member                        INT,

    mosque_tablig_member                     VARCHAR(255),
    status                                   VARCHAR(120),

    monthly_max_jamat_take_willingly         VARCHAR(60),
    help_by_tablig_member                    VARCHAR(255),
    ekram                                    VARCHAR(255),
    max_three_jamat_khuruj                   VARCHAR(60),

    different_language_can_speak_female      VARCHAR(255),

    CONSTRAINT fk_tabligh_info_mosque
    FOREIGN KEY (mosque_id) REFERENCES mosques(id)
    ON DELETE CASCADE
    );

-- =========================
-- mosque_contact_persons (extends BaseEntity)
-- =========================
CREATE TABLE IF NOT EXISTS mosque_contact_persons (
                                                      id          BIGSERIAL PRIMARY KEY,
                                                      mosque_id   BIGINT NOT NULL,

                                                      name        VARCHAR(180) NOT NULL,
    phone       VARCHAR(40) NOT NULL,
    max_period  VARCHAR(120),

    created_at  TIMESTAMP NOT NULL DEFAULT now(),
    updated_at  TIMESTAMP NULL DEFAULT now(),
    created_by  VARCHAR(120),
    updated_by  VARCHAR(120),
    is_active   BOOLEAN NOT NULL DEFAULT TRUE,

    CONSTRAINT fk_contact_persons_mosque
    FOREIGN KEY (mosque_id) REFERENCES mosques(id)
    ON DELETE CASCADE
    );

CREATE INDEX IF NOT EXISTS idx_contact_mosque_id
    ON mosque_contact_persons (mosque_id);

-- =========================
-- mosque_facilities (NOT BaseEntity in your code)
-- =========================
CREATE TABLE IF NOT EXISTS mosque_facilities (
                                                 id          BIGSERIAL PRIMARY KEY,
                                                 mosque_id   BIGINT NOT NULL,
                                                 facility    VARCHAR(120) NOT NULL,

    CONSTRAINT fk_facilities_mosque
    FOREIGN KEY (mosque_id) REFERENCES mosques(id)
    ON DELETE CASCADE
    );

CREATE INDEX IF NOT EXISTS idx_facilities_mosque_id
    ON mosque_facilities (mosque_id);
