-- Insert sample madrasha data
INSERT INTO madrashas (name, location, address, tablig_member_count, district_id, created_at, is_active)
VALUES 
    ('দারুল উলূম দেওবন্দ বাংলাদেশ শাখা', 'ঢাকা', 'লালবাগ, পুরান ঢাকা, ঢাকা-১২১১', 200, 'dhaka', CURRENT_TIMESTAMP, TRUE),
    ('জামিয়া মাদানিয়া বারিধারা', 'ঢাকা', 'বারিধারা, ঢাকা-১২২৯', 150, 'dhaka', CURRENT_TIMESTAMP, TRUE),
    ('আল জামিয়াতুল আহলিয়া দারুল উলূম মুঈনুল ইসলাম', 'চট্টগ্রাম', 'হাটহাজারী, চট্টগ্রাম', 300, 'chittagong', CURRENT_TIMESTAMP, TRUE),
    ('জামিয়া ইসলামিয়া পটিয়া', 'চট্টগ্রাম', 'পটিয়া, চট্টগ্রাম', 250, 'chittagong', CURRENT_TIMESTAMP, TRUE),
    ('জামিয়া রাহমানিয়া আরাবিয়া', 'ঢাকা', 'মোহাম্মদপুর, ঢাকা-১২০৭', 120, 'dhaka', CURRENT_TIMESTAMP, TRUE),
    ('মারকাযুদ দাওয়া আল ইসলামিয়া', 'ঢাকা', 'কাকরাইল মসজিদ, রমনা, ঢাকা-১০০০', 180, 'dhaka', CURRENT_TIMESTAMP, TRUE),
    ('জামিয়া শারইয়্যাহ মালিবাগ', 'ঢাকা', 'মালিবাগ, ঢাকা-১২১৭', 90, 'dhaka', CURRENT_TIMESTAMP, TRUE),
    ('দারুল উলূম সিলেট', 'সিলেট', 'বন্দরবাজার, সিলেট-৩১০০', 110, 'sylhet', CURRENT_TIMESTAMP, TRUE);

-- Insert sample contact persons for madrasha 1
INSERT INTO madrasha_contact_persons (madrasha_id, name, phone, email, designation)
VALUES 
    (1, 'মাওলানা আব্দুল হক', '01711111111', 'abdulhaq@madrasha.bd', 'মুহতামিম'),
    (1, 'মাওলানা ইউসুফ', '01811111111', NULL, 'নায়েবে মুহতামিম');

-- Insert sample contact persons for madrasha 2
INSERT INTO madrasha_contact_persons (madrasha_id, name, phone, email, designation)
VALUES 
    (2, 'মাওলানা আমিনুল ইসলাম', '01911222333', 'aminul@madrasha.bd', 'মুহতামিম');

-- Insert sample contact persons for madrasha 3
INSERT INTO madrasha_contact_persons (madrasha_id, name, phone, email, designation)
VALUES 
    (3, 'মাওলানা আহমদুল্লাহ', '01611333444', 'ahmadullah@hathazari.bd', 'শাইখুল হাদিস'),
    (3, 'মাওলানা মুফতি ওবায়দুল্লাহ', '01711444555', NULL, 'মুহতামিম');

-- Insert sample contact persons for madrasha 4
INSERT INTO madrasha_contact_persons (madrasha_id, name, phone, email, designation)
VALUES 
    (4, 'মাওলানা ফখরুদ্দীন', '01811555666', 'fakhruddin@patiya.bd', 'মুহতামিম');

-- Insert sample contact persons for madrasha 5
INSERT INTO madrasha_contact_persons (madrasha_id, name, phone, email, designation)
VALUES 
    (5, 'মাওলানা তাহের', '01911666777', NULL, 'মুহতামিম');

-- Insert sample contact persons for madrasha 6
INSERT INTO madrasha_contact_persons (madrasha_id, name, phone, email, designation)
VALUES 
    (6, 'মাওলানা জুবায়ের আহমদ', '01711777888', 'jubaer@kakrail.bd', 'প্রধান সংগঠক'),
    (6, 'হাফিজ মোস্তাফিজুর রহমান', '01811888999', NULL, 'সহ-সংগঠক');

-- Insert sample contact persons for madrasha 7
INSERT INTO madrasha_contact_persons (madrasha_id, name, phone, email, designation)
VALUES 
    (7, 'মাওলানা নূরুল ইসলাম', '01611999000', 'nurul@malibagh.bd', 'মুহতামিম');

-- Insert sample contact persons for madrasha 8
INSERT INTO madrasha_contact_persons (madrasha_id, name, phone, email, designation)
VALUES 
    (8, 'মাওলানা শামসুল হক', '01712000111', 'shamsul@sylhet.bd', 'মুহতামিম'),
    (8, 'মাওলানা ইকবাল হোসাইন', '01812111222', NULL, 'শিক্ষা সচিব');
