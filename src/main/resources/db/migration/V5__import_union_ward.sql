-- V5__import_union_ward.sql
-- 1) staging table
CREATE TABLE IF NOT EXISTS geo_locations_staging (
                                                     code        VARCHAR(32) NOT NULL,
    type        VARCHAR(40) NOT NULL,
    name_en     VARCHAR(255) NOT NULL,
    name_bn     VARCHAR(255),
    parent_code VARCHAR(32)
    );

TRUNCATE TABLE geo_locations_staging;

-- 2) COPY CSV into staging (Flyway runs on server side path; for local dev it’s ok)
-- Put CSV under: src/main/resources/seed/bd_union_ward.csv
-- For Flyway, easiest is: spring.flyway.locations=classpath:db/migration,classpath:seed/sql
-- and load CSV via app-side script. If you want pure SQL, use absolute path in local.
-- Recommended: Use a Java migration for CSV too (portable).

-- 3) Insert into geo_locations
INSERT INTO geo_locations (code, type, name_en, name_bn, parent_id, path, is_active)
SELECT
    s.code,
    s.type,
    s.name_en,
    s.name_bn,
    p.id AS parent_id,
    COALESCE(p.path, '/'||s.parent_code) || '/' || s.code AS path,
    TRUE
FROM geo_locations_staging s
         LEFT JOIN geo_locations p ON p.code = s.parent_code
    ON CONFLICT (code) DO NOTHING;

DROP TABLE geo_locations_staging;
