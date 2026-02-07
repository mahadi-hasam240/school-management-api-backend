-- Seed sample jamat rokh data
INSERT INTO jamat_rokh (
    from_masjid_id, from_masjid_name, from_halka, from_district,
    to_masjid_id, to_masjid_name, to_halka, to_district,
    number_of_people, people_names, request_date, departure_date,
    status, porcha_number, requested_by, requested_by_name, notes,
    created_at, created_by, is_active
) VALUES
    -- Pending request from Dhaka to Sylhet
    (
        'masjid_001', 'রামপুরা জামে মসজিদ', 'halka_001', 'ঢাকা',
        'masjid_010', 'শাহজালাল দরগাহ মসজিদ', 'halka_005', 'সিলেট',
        4, ARRAY['মোহাম্মদ রহিম', 'আবদুল করিম', 'সাইফুল ইসলাম', 'রফিকুল ইসলাম'],
        CURRENT_TIMESTAMP + INTERVAL '3 days', NULL,
        'PENDING', NULL, 'user_001', 'মোহাম্মদ রহিম',
        '৩ দিনের তাবলিগ জামাত। সিলেটে দাওয়াতের কাজ করা হবে ইনশাআল্লাহ।',
        CURRENT_TIMESTAMP - INTERVAL '2 hours', 'seed', TRUE
    ),
    -- Pending request from Chittagong to Rajshahi
    (
        'masjid_005', 'আন্দরকিল্লা শাহী জামে মসজিদ', 'halka_002', 'চট্টগ্রাম',
        'masjid_015', 'বড় মসজিদ রাজশাহী', 'halka_008', 'রাজশাহী',
        3, ARRAY['মোহাম্মদ হাসান', 'জাফর ইকবাল', 'নাসির উদ্দিন'],
        CURRENT_TIMESTAMP + INTERVAL '5 days', NULL,
        'PENDING', NULL, 'user_003', 'মোহাম্মদ হাসান',
        '৪০ দিনের জামাত। রাজশাহী বিভাগে মেহনত করা হবে।',
        CURRENT_TIMESTAMP - INTERVAL '5 hours', 'seed', TRUE
    ),
    -- Completed request from Khulna to Barishal
    (
        'masjid_020', 'খুলনা কেন্দ্রীয় জামে মসজিদ', 'halka_010', 'খুলনা',
        'masjid_025', 'বরিশাল বড় মসজিদ', 'halka_012', 'বরিশাল',
        5, ARRAY['আহমদ আলী', 'ইউসুফ আলী', 'খালিদ ইবনে ওয়ালিদ', 'তানভীর আহমেদ', 'ফারুক হোসেন'],
        CURRENT_TIMESTAMP - INTERVAL '10 days', CURRENT_TIMESTAMP - INTERVAL '9 days',
        'COMPLETED', 'PRC-2026-001', 'user_004', 'আহমদ আলী',
        '৩ দিনের জামাত সম্পন্ন হয়েছে আলহামদুলিল্লাহ।',
        CURRENT_TIMESTAMP - INTERVAL '12 days', 'seed', TRUE
    ),
    -- Completed request from Rangpur to Mymensingh
    (
        'masjid_030', 'রংপুর কেন্দ্রীয় মসজিদ', 'halka_015', 'রংপুর',
        'masjid_035', 'ময়মনসিংহ বড় মসজিদ', 'halka_018', 'ময়মনসিংহ',
        6, ARRAY['ইব্রাহিম খলিল', 'শামসুল হক', 'মোস্তফা কামাল', 'আনিসুর রহমান', 'জহিরুল ইসলাম', 'হাবিবুর রহমান'],
        CURRENT_TIMESTAMP - INTERVAL '7 days', CURRENT_TIMESTAMP - INTERVAL '6 days',
        'COMPLETED', 'PRC-2026-002', 'user_006', 'ইউসুফ আলী',
        '৪ দিনের জামাত। আলহামদুলিল্লাহ অনেক ফলপ্রসূ হয়েছে।',
        CURRENT_TIMESTAMP - INTERVAL '8 days', 'seed', TRUE
    ),
    -- Cancelled request from Sylhet to Comilla
    (
        'masjid_010', 'শাহজালাল দরগাহ মসজিদ', 'halka_005', 'সিলেট',
        'masjid_040', 'কুমিল্লা কেন্দ্রীয় মসজিদ', 'halka_020', 'কুমিল্লা',
        2, ARRAY['কামরুজ্জামান', 'সাদিকুল ইসলাম'],
        CURRENT_TIMESTAMP - INTERVAL '3 days', NULL,
        'CANCELLED', NULL, 'user_007', 'সাইফুল ইসলাম',
        'আবহাওয়া খারাপ থাকায় জামাত বাতিল করা হয়েছে।',
        CURRENT_TIMESTAMP - INTERVAL '5 days', 'seed', TRUE
    ),
    -- Pending request from Dhaka to Chittagong
    (
        'masjid_002', 'বায়তুল মোকাররম জাতীয় মসজিদ', 'halka_001', 'ঢাকা',
        'masjid_005', 'আন্দরকিল্লা শাহী জামে মসজিদ', 'halka_002', 'চট্টগ্রাম',
        7, ARRAY['আব্দুল্লাহ আল মামুন', 'তারিকুল ইসলাম', 'শফিকুল ইসলাম', 'আসাদুজ্জামান', 'মাহমুদুল হাসান', 'ওবায়দুল হক', 'মজিবুর রহমান'],
        CURRENT_TIMESTAMP + INTERVAL '7 days', NULL,
        'PENDING', NULL, 'user_002', 'আবদুল করিম',
        '৪০ দিনের চিল্লা। চট্টগ্রাম বিভাগে দাওয়াতের কাজ হবে ইনশাআল্লাহ।',
        CURRENT_TIMESTAMP - INTERVAL '1 day', 'seed', TRUE
    ),
    -- Pending request from Gazipur to Tangail
    (
        'masjid_045', 'গাজীপুর জামে মসজিদ', NULL, 'গাজীপুর',
        'masjid_050', 'তিন দিনের গাশত মসজিদ তাংগাইল', NULL, 'টাঙ্গাইল',
        3, ARRAY['মোঃ আলাউদ্দিন', 'মোঃ নূরুল হুদা', 'মোঃ আতিকুর রহমান'],
        CURRENT_TIMESTAMP + INTERVAL '1 day', CURRENT_TIMESTAMP + INTERVAL '1 day',
        'PENDING', NULL, 'user_010', 'নাসির উদ্দিন',
        '৩ দিনের জামাত। গাজীপুর থেকে টাঙ্গাইলে রওনা হবো।',
        CURRENT_TIMESTAMP - INTERVAL '30 minutes', 'seed', TRUE
    );
