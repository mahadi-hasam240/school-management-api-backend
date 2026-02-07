-- Jamat Rokh table
CREATE TABLE jamat_rokh (
    id BIGSERIAL PRIMARY KEY,
    from_masjid_id VARCHAR(255) NOT NULL,
    from_masjid_name VARCHAR(255) NOT NULL,
    from_halka VARCHAR(255),
    from_district VARCHAR(100),
    to_masjid_id VARCHAR(255) NOT NULL,
    to_masjid_name VARCHAR(255) NOT NULL,
    to_halka VARCHAR(255),
    to_district VARCHAR(100),
    number_of_people INTEGER NOT NULL,
    people_names TEXT[] NOT NULL,
    request_date TIMESTAMP NOT NULL,
    departure_date TIMESTAMP,
    status VARCHAR(50) NOT NULL DEFAULT 'PENDING',
    porcha_number VARCHAR(100),
    requested_by VARCHAR(255) NOT NULL,
    requested_by_name VARCHAR(255),
    notes TEXT,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP,
    created_by VARCHAR(100),
    updated_by VARCHAR(100),
    is_active BOOLEAN NOT NULL DEFAULT TRUE,
    CONSTRAINT chk_status CHECK (status IN ('PENDING', 'COMPLETED', 'CANCELLED')),
    CONSTRAINT chk_from_to_different CHECK (from_masjid_id != to_masjid_id)
);

-- Indexes for jamat_rokh
CREATE INDEX idx_jamat_rokh_created_at ON jamat_rokh(created_at DESC);
CREATE INDEX idx_jamat_rokh_requested_by ON jamat_rokh(requested_by);
CREATE INDEX idx_jamat_rokh_status ON jamat_rokh(status);
CREATE INDEX idx_jamat_rokh_from_masjid_id ON jamat_rokh(from_masjid_id);
CREATE INDEX idx_jamat_rokh_to_masjid_id ON jamat_rokh(to_masjid_id);
CREATE INDEX idx_jamat_rokh_requested_by_created_at ON jamat_rokh(requested_by, created_at DESC);
CREATE INDEX idx_jamat_rokh_status_created_at ON jamat_rokh(status, created_at DESC);
