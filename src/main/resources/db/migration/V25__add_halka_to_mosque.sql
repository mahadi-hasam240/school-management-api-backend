-- V25__add_halka_to_mosque.sql
-- Add halka column to mosques table for filtering by halka (sub-district area)

ALTER TABLE mosques ADD COLUMN IF NOT EXISTS halka VARCHAR(120);

CREATE INDEX IF NOT EXISTS idx_mosques_halka ON mosques (halka);
