-- V2__seed_sample_mosque.sql
-- Flyway-safe seed using PL/pgSQL (works reliably with PostgreSQL + Flyway)

DO $$
DECLARE
v_mosque_id BIGINT;
BEGIN
  -- Insert mosque
INSERT INTO mosques (
    name,
    address,
    city,
    district,
    description,
    imam,
    phone_number,
    latitude,
    longitude,
    created_by,
    updated_by,
    is_active
)
VALUES (
           'আস-সালাম জামে মসজিদ',
           'রামপুরা বাজার থেকে পূ: দিকে ভুঁইয়া গলির বিপরীতে কবরস্থানের পাশে গলির ভিতরে। জামাত উঠা নিষেধ।',
           '',
           '',
           '',
           '',
           '',
           NULL,
           NULL,
           'seed',
           'seed',
           TRUE
       )
    RETURNING id INTO v_mosque_id;

-- Prayer times (1:1)
INSERT INTO mosque_prayer_times (
    mosque_id, fajr, dhuhr, asr, maghrib, isha, jummah
)
VALUES (
           v_mosque_id, NULL, NULL, NULL, NULL, NULL, NULL
       );

-- Tabligh info (1:1)
INSERT INTO mosque_tabligh_info (
    mosque_id,
    five_kaj,
    max_man_stay,
    is_building_concrete,
    is_foreign_tablig_jatamat_can_stay,
    language_translator,
    pie_room,
    bath_room,
    toilet_count,
    high_commode_toilet,
    is_ac,
    female_stay_houses,
    three_chilla_member,
    one_chilla_member,
    mosque_tablig_member,
    status,
    monthly_max_jamat_take_willingly,
    help_by_tablig_member,
    ekram,
    max_three_jamat_khuruj,
    different_language_can_speak_female
)
VALUES (
           v_mosque_id,
           '৫-কাজ:',
           '১৫ জন',
           'পাকা',
           '',
           '',
           5,
           1,
           2,
           '০ টি',
           'আছে',
           '০',
           1,
           0,
           '',
           '',
           '১ টি',
           '',
           '',
           '১ টি',
           'ভাষা: '
       );

-- Contact person(s) (BaseEntity fields)
INSERT INTO mosque_contact_persons (
    mosque_id,
    name,
    phone,
    max_period,
    created_by,
    updated_by,
    is_active
)
VALUES (
           v_mosque_id,
           'তোফাজ্জল হোসেন',
           '01912501393',
           '',
           'seed',
           'seed',
           TRUE
       );

-- Facilities
INSERT INTO mosque_facilities (mosque_id, facility)
VALUES (v_mosque_id, 'ওজুখানা');

INSERT INTO mosque_facilities (mosque_id, facility)
VALUES (v_mosque_id, 'পার্কিং');

END $$;
