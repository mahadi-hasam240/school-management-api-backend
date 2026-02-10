-- Seed sample khuruj data
INSERT INTO khuruj (type, created_by, date, district, halka, member, mosjid_id, created_at, is_active)
VALUES
    -- Male 3-day jamaats
    ('MALE3', 'user_001', CURRENT_TIMESTAMP + INTERVAL '2 days', 'ঢাকা', 'halka_001', 8, 'masjid_001',
     CURRENT_TIMESTAMP - INTERVAL '1 hour', TRUE),

    ('MALE3', 'user_003', CURRENT_TIMESTAMP + INTERVAL '5 days', 'চট্টগ্রাম', 'halka_002', 6, 'masjid_005',
     CURRENT_TIMESTAMP - INTERVAL '3 hours', TRUE),

    -- Male 40-day jamaat
    ('MALE40', 'user_002', CURRENT_TIMESTAMP + INTERVAL '10 days', 'সিলেট', 'halka_005', 12, 'masjid_010',
     CURRENT_TIMESTAMP - INTERVAL '5 hours', TRUE),

    ('MALE40', 'user_004', CURRENT_TIMESTAMP - INTERVAL '5 days', 'রাজশাহী', 'halka_008', 10, 'masjid_015',
     CURRENT_TIMESTAMP - INTERVAL '7 days', TRUE),

    -- Male 360-day (1 year) jamaat
    ('MALE360', 'user_006', CURRENT_TIMESTAMP + INTERVAL '30 days', 'ঢাকা', 'halka_001', 5, 'masjid_002',
     CURRENT_TIMESTAMP - INTERVAL '2 days', TRUE),

    -- Masturat 3-day jamaat
    ('MASTURAT3', 'user_005', CURRENT_TIMESTAMP + INTERVAL '7 days', 'খুলনা', 'halka_010', 4, 'masjid_020',
     CURRENT_TIMESTAMP - INTERVAL '6 hours', TRUE),

    -- Masturat 10-day jamaat
    ('MASTURAT10', 'user_007', CURRENT_TIMESTAMP + INTERVAL '14 days', 'বরিশাল', 'halka_012', 6, 'masjid_025',
     CURRENT_TIMESTAMP - INTERVAL '1 day', TRUE),

    -- Masturat 40-day jamaat
    ('MASTURAT40', 'user_010', CURRENT_TIMESTAMP + INTERVAL '20 days', 'ময়মনসিংহ', 'halka_018', 8, 'masjid_035',
     CURRENT_TIMESTAMP - INTERVAL '3 days', TRUE),

    -- Bideshi jamaat
    ('BIDESHI', 'user_006', CURRENT_TIMESTAMP + INTERVAL '15 days', 'ঢাকা', 'halka_001', 15, 'masjid_002',
     CURRENT_TIMESTAMP - INTERVAL '4 hours', TRUE),

    ('BIDESHI', 'user_002', CURRENT_TIMESTAMP - INTERVAL '2 days', 'চট্টগ্রাম', 'halka_002', 20, 'masjid_005',
     CURRENT_TIMESTAMP - INTERVAL '10 days', TRUE),

    -- More MALE3 for variety
    ('MALE3', 'user_010', CURRENT_TIMESTAMP + INTERVAL '1 day', 'টাঙ্গাইল', 'halka_020', 5, 'masjid_050',
     CURRENT_TIMESTAMP - INTERVAL '30 minutes', TRUE),

    ('MALE3', 'user_001', CURRENT_TIMESTAMP + INTERVAL '3 days', 'গাজীপুর', 'halka_001', 7, 'masjid_045',
     CURRENT_TIMESTAMP - INTERVAL '2 hours', TRUE);
