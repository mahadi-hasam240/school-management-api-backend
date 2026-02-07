-- Varsity table
CREATE TABLE varsities (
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

-- Varsity contact persons table
CREATE TABLE varsity_contact_persons (
    id BIGSERIAL PRIMARY KEY,
    varsity_id BIGINT NOT NULL,
    name VARCHAR(180) NOT NULL,
    phone VARCHAR(40) NOT NULL,
    email VARCHAR(100),
    designation VARCHAR(200),
    CONSTRAINT fk_varsity_contact_persons_varsity
        FOREIGN KEY (varsity_id) REFERENCES varsities(id) ON DELETE CASCADE
);

-- Indexes
CREATE INDEX idx_varsities_name ON varsities(name);
CREATE INDEX idx_varsities_district_id ON varsities(district_id);
CREATE INDEX idx_varsity_contact_persons_varsity_id ON varsity_contact_persons(varsity_id);
