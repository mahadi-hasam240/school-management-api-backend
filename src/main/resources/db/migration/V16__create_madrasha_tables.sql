-- Madrasha table
CREATE TABLE madrashas (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    location VARCHAR(120),
    address TEXT NOT NULL,
    tablig_member_count INTEGER,
    district_id VARCHAR(50),
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP,
    created_by VARCHAR(100),
    updated_by VARCHAR(100),
    is_active BOOLEAN NOT NULL DEFAULT TRUE
);

-- Madrasha contact persons table
CREATE TABLE madrasha_contact_persons (
    id BIGSERIAL PRIMARY KEY,
    madrasha_id BIGINT NOT NULL,
    name VARCHAR(180) NOT NULL,
    phone VARCHAR(40) NOT NULL,
    email VARCHAR(100),
    designation VARCHAR(200),
    CONSTRAINT fk_madrasha_contact_persons_madrasha
        FOREIGN KEY (madrasha_id) REFERENCES madrashas(id) ON DELETE CASCADE
);

-- Indexes
CREATE INDEX idx_madrashas_name ON madrashas(name);
CREATE INDEX idx_madrashas_district_id ON madrashas(district_id);
CREATE INDEX idx_madrasha_contact_persons_madrasha_id ON madrasha_contact_persons(madrasha_id);
