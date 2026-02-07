-- Insert sample varsity data
INSERT INTO varsities (name, location, address, tablig_member_count, district_id, created_at, is_active)
VALUES 
    ('ঢাকা বিশ্ববিদ্যালয়', 'ঢাকা', 'ঢাকা বিশ্ববিদ্যালয়, ঢাকা-১০০০', 150, 'dhaka', CURRENT_TIMESTAMP, TRUE),
    ('চট্টগ্রাম বিশ্ববিদ্যালয়', 'চট্টগ্রাম', 'চট্টগ্রাম বিশ্ববিদ্যালয়, চট্টগ্রাম-৪৩৩১', 120, 'chittagong', CURRENT_TIMESTAMP, TRUE),
    ('রাজশাহী বিশ্ববিদ্যালয়', 'রাজশাহী', 'রাজশাহী বিশ্ববিদ্যালয়, রাজশাহী-৬২০৫', 80, 'rajshahi', CURRENT_TIMESTAMP, TRUE),
    ('জাহাঙ্গীরনগর বিশ্ববিদ্যালয়', 'সাভার, ঢাকা', 'জাহাঙ্গীরনগর বিশ্ববিদ্যালয়, সাভার-১৩৪২', 90, 'dhaka', CURRENT_TIMESTAMP, TRUE),
    ('বাংলাদেশ প্রকৌশল বিশ্ববিদ্যালয় (বুয়েট)', 'ঢাকা', 'বুয়েট, ঢাকা-১০০০', 110, 'dhaka', CURRENT_TIMESTAMP, TRUE),
    ('ইসলামী বিশ্ববিদ্যালয়', 'কুষ্টিয়া', 'ইসলামী বিশ্ববিদ্যালয়, কুষ্টিয়া-৭০০৩', 200, 'kushtia', CURRENT_TIMESTAMP, TRUE);


-- Insert sample contact persons for Dhaka University (varsity_id = 1)
INSERT INTO varsity_contact_persons (varsity_id, name, phone, email, designation)
VALUES 
    (1, 'মোহাম্মদ রহিম', '01712345678', 'rahim@du.ac.bd', 'সভাপতি, তাবলিগ সংগঠন'),
    (1, 'আবদুল করিম', '01812345678', NULL, 'সাধারণ সম্পাদক');

-- Insert sample contact persons for Chittagong University (varsity_id = 2)
INSERT INTO varsity_contact_persons (varsity_id, name, phone, email, designation)
VALUES 
    (2, 'মোহাম্মদ হাসান', '01912345678', 'hasan@cu.ac.bd', 'সভাপতি, তাবলিগ সংগঠন');

-- Insert sample contact persons for Rajshahi University (varsity_id = 3)
INSERT INTO varsity_contact_persons (varsity_id, name, phone, email, designation)
VALUES 
    (3, 'আহমদ আলী', '01612345678', 'ahmad@ru.ac.bd', 'সভাপতি, তাবলিগ সংগঠন');

-- Insert sample contact persons for Jahangirnagar University (varsity_id = 4)
INSERT INTO varsity_contact_persons (varsity_id, name, phone, email, designation)
VALUES 
    (4, 'মোহাম্মদ শফিক', '01712445566', 'shafiq@ju.ac.bd', 'সভাপতি, তাবলিগ সংগঠন'),
    (4, 'আবু তালহা', '01812556677', NULL, 'সাধারণ সম্পাদক');

-- Insert sample contact persons for BUET (varsity_id = 5)
INSERT INTO varsity_contact_persons (varsity_id, name, phone, email, designation)
VALUES 
    (5, 'ইঞ্জিনিয়ার কামরুল', '01912778899', 'kamrul@buet.ac.bd', 'সভাপতি, তাবলিগ সংগঠন');

-- Insert sample contact persons for Islamic University (varsity_id = 6)
INSERT INTO varsity_contact_persons (varsity_id, name, phone, email, designation)
VALUES 
    (6, 'মাওলানা আব্দুর রহমান', '01612889900', 'rahman@iu.ac.bd', 'প্রধান সংগঠক'),
    (6, 'হাফিজ নাসির', '01712990011', NULL, 'সহ-সভাপতি');

