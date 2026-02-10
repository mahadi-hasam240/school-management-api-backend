-- V3__create_geo_locations.sql
CREATE TABLE IF NOT EXISTS geo_locations (
                                             id              BIGSERIAL PRIMARY KEY,
                                             code            VARCHAR(32)  NOT NULL UNIQUE,   -- official code (string to preserve leading zeros)
    type            VARCHAR(40)  NOT NULL,          -- DIVISION/DISTRICT/UPAZILA/UNION/WARD/CITY_CORPORATION/THANA...
    name_en         VARCHAR(255) NOT NULL,
    name_bn         VARCHAR(255),
    parent_id       BIGINT REFERENCES geo_locations(id) ON DELETE RESTRICT,
    path            VARCHAR(512),                    -- e.g. /30/3026/30260072
    sort_order      INT DEFAULT 0,

    created_at      TIMESTAMP NOT NULL DEFAULT now(),
    updated_at      TIMESTAMP NOT NULL DEFAULT now(),
    created_by      VARCHAR(120),
    updated_by      VARCHAR(120),
    is_active       BOOLEAN NOT NULL DEFAULT TRUE
    );

CREATE INDEX IF NOT EXISTS idx_geo_locations_type ON geo_locations(type);
CREATE INDEX IF NOT EXISTS idx_geo_locations_parent ON geo_locations(parent_id);
CREATE INDEX IF NOT EXISTS idx_geo_locations_path ON geo_locations(path);
CREATE INDEX IF NOT EXISTS idx_geo_locations_name_en ON geo_locations(name_en);
