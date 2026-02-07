-- Khuruj table
CREATE TABLE khuruj (
    id BIGSERIAL PRIMARY KEY,
    type VARCHAR(50) NOT NULL,
    created_by VARCHAR(255) NOT NULL,
    date TIMESTAMP NOT NULL,
    district VARCHAR(100) NOT NULL,
    halka VARCHAR(255) NOT NULL,
    member INTEGER NOT NULL,
    mosjid_id VARCHAR(255) NOT NULL,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP,
    updated_by VARCHAR(100),
    is_active BOOLEAN NOT NULL DEFAULT TRUE,
    CONSTRAINT chk_khuruj_type CHECK (type IN ('MALE3', 'MALE40', 'MALE360', 'MASTURAT3', 'MASTURAT10', 'MASTURAT40', 'BIDESHI')),
    CONSTRAINT chk_member_positive CHECK (member > 0)
);

-- Single column indexes
CREATE INDEX idx_khuruj_created_at ON khuruj(created_at DESC);
CREATE INDEX idx_khuruj_date ON khuruj(date DESC);
CREATE INDEX idx_khuruj_type ON khuruj(type);
CREATE INDEX idx_khuruj_district ON khuruj(district);
CREATE INDEX idx_khuruj_halka ON khuruj(halka);
CREATE INDEX idx_khuruj_mosjid_id ON khuruj(mosjid_id);
CREATE INDEX idx_khuruj_created_by ON khuruj(created_by);

-- Composite indexes
CREATE INDEX idx_khuruj_type_date ON khuruj(type, date DESC);
CREATE INDEX idx_khuruj_district_date ON khuruj(district, date DESC);
CREATE INDEX idx_khuruj_halka_date ON khuruj(halka, date DESC);
CREATE INDEX idx_khuruj_type_district_date ON khuruj(type, district, date DESC);
CREATE INDEX idx_khuruj_type_halka_date ON khuruj(type, halka, date DESC);
