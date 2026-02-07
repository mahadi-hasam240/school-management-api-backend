ALTER TABLE mosques
    ADD COLUMN geo_location_id BIGINT,
ADD CONSTRAINT fk_mosque_geo_location
FOREIGN KEY (geo_location_id) REFERENCES geo_locations(id);
