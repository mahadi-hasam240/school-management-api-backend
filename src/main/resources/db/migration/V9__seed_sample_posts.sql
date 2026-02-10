-- Insert sample posts data
INSERT INTO posts (user_id, user_name, user_halka_id, text, privacy, comment_count, created_at, created_by, is_active)
VALUES 
    ('user_001', 'মোহাম্মদ রহিম', 'halka_001', 'আলহামদুলিল্লাহ, আজ আমরা রামপুরা মসজিদে জুম্মার নামাজের পর তাবলিগের মাশওয়ারা করেছি। অনেক ভাই অংশগ্রহণ করেছে। আল্লাহ সবাইকে কবুল করুন।', 'PUBLIC', 0, CURRENT_TIMESTAMP - INTERVAL '2 days', 'seed', TRUE),
    
    ('user_002', 'আবদুল করিম', 'halka_001', 'আগামী শুক্রবার আমরা ৩ দিনের জন্য তাবলিগে যাবো ইনশাআল্লাহ। যারা আগ্রহী তারা আস-সালাম জামে মসজিদে ফজরের নামাজের পর যোগাযোগ করুন।', 'HALKA', 0, CURRENT_TIMESTAMP - INTERVAL '1 day', 'seed', TRUE),
    
    ('user_003', 'মোহাম্মদ হাসান', 'halka_002', 'মাশাআল্লাহ, চট্টগ্রাম বিশ্ববিদ্যালয়ে তাবলিগ সংগঠনের মাসিক সভা অনুষ্ঠিত হয়েছে। ১২০ জন সদস্য উপস্থিত ছিলেন। আল্লাহ আমাদের সবাইকে হেদায়েত দান করুন।', 'PUBLIC', 0, CURRENT_TIMESTAMP - INTERVAL '3 hours', 'seed', TRUE),
    
    ('user_001', 'মোহাম্মদ রহিম', 'halka_001', 'সিলেট জেলা তাবলিগ ইজতেমার প্রস্তুতি চলছে। আলেম, দায়ী এবং সকল ভাইদের অংশগ্রহণের জন্য অনুরোধ করা হচ্ছে। তারিখ: ১২ নভেম্বর ২০২৫', 'PUBLIC', 0, CURRENT_TIMESTAMP - INTERVAL '5 hours', 'seed', TRUE),
    
    ('user_004', 'আহমদ আলী', 'halka_003', 'রাজশাহী বিশ্ববিদ্যালয়ে নতুন তাবলিগ সদস্য যুক্ত হয়েছে। আলহামদুলিল্লাহ। আল্লাহ সবাইকে দ্বীনের পথে অটল রাখুন।', 'MASJID', 0, CURRENT_TIMESTAMP - INTERVAL '6 hours', 'seed', TRUE),
    
    ('user_005', 'খালিদ ইবনে ওয়ালিদ', 'halka_001', 'তাবলিগের মেহনতে অংশগ্রহণের জন্য সবাইকে আমন্ত্রণ জানাচ্ছি। প্রতি বৃহস্পতিবার রাত ৮টায় আমাদের মসজিদে তালিম হয়।', 'PUBLIC', 0, CURRENT_TIMESTAMP - INTERVAL '12 hours', 'seed', TRUE),
    
    ('user_002', 'আবদুল করিম', 'halka_001', 'আজকের বয়ান থেকে শিখলাম: "ঈমান আনার পর সবচেয়ে বড় কাজ হল দ্বীনের দাওয়াত দেওয়া।" আল্লাহ আমাদের সবাইকে দ্বীনের সঠিক বুঝ দান করুন।', 'PUBLIC', 0, CURRENT_TIMESTAMP - INTERVAL '1 day 3 hours', 'seed', TRUE),
    
    ('user_006', 'ইউসুফ আলী', 'halka_002', 'ঢাকা বিভাগীয় ইজতেমা ১ ডিসেম্বর ২০২৫ অনুষ্ঠিত হবে ইনশাআল্লাহ। সবার উপস্থিতি কামনা করছি।', 'PUBLIC', 0, CURRENT_TIMESTAMP - INTERVAL '1 day 8 hours', 'seed', TRUE);

-- Insert sample comments for posts
INSERT INTO comments (post_id, user_id, user_name, text, created_at, created_by, is_active)
VALUES 
    (1, 'user_007', 'সাইফুল ইসলাম', 'মাশাআল্লাহ, অনেক সুন্দর উদ্যোগ। আল্লাহ কবুল করুন।', CURRENT_TIMESTAMP - INTERVAL '1 day 20 hours', 'seed', TRUE),
    (1, 'user_008', 'রফিকুল ইসলাম', 'আলহামদুলিল্লাহ, আমিও উপস্থিত ছিলাম।', CURRENT_TIMESTAMP - INTERVAL '1 day 18 hours', 'seed', TRUE),
    (2, 'user_003', 'মোহাম্মদ হাসান', 'ইনশাআল্লাহ, আমি যাওয়ার চেষ্টা করবো।', CURRENT_TIMESTAMP - INTERVAL '23 hours', 'seed', TRUE),
    (3, 'user_001', 'মোহাম্মদ রহিম', 'মাশাআল্লাহ, আল্লাহ সবার ঈমান বৃদ্ধি করুন।', CURRENT_TIMESTAMP - INTERVAL '2 hours', 'seed', TRUE),
    (4, 'user_009', 'জাফর ইকবাল', 'কোন মসজিদে ইজতেমা হবে? ঠিকানা জানালে ভালো হয়।', CURRENT_TIMESTAMP - INTERVAL '4 hours', 'seed', TRUE),
    (4, 'user_001', 'মোহাম্মদ রহিম', 'সিলেট শাহী ঈদগাহ ময়দানে ইনশাআল্লাহ।', CURRENT_TIMESTAMP - INTERVAL '3 hours 30 minutes', 'seed', TRUE),
    (6, 'user_010', 'নাসির উদ্দিন', 'আলহামদুলিল্লাহ, প্রতি সপ্তাহে উপস্থিত হওয়ার চেষ্টা করি।', CURRENT_TIMESTAMP - INTERVAL '11 hours', 'seed', TRUE),
    (7, 'user_005', 'খালিদ ইবনে ওয়ালিদ', 'জাযাকাল্লাহ খায়ের, অনেক উপকারী বয়ান ছিল।', CURRENT_TIMESTAMP - INTERVAL '1 day 2 hours', 'seed', TRUE),
    (8, 'user_002', 'আবদুল করিম', 'ইনশাআল্লাহ, আমরা যাবো।', CURRENT_TIMESTAMP - INTERVAL '1 day 7 hours', 'seed', TRUE);

-- Update comment counts for posts
UPDATE posts SET comment_count = 2 WHERE id = 1;
UPDATE posts SET comment_count = 1 WHERE id = 2;
UPDATE posts SET comment_count = 1 WHERE id = 3;
UPDATE posts SET comment_count = 2 WHERE id = 4;
UPDATE posts SET comment_count = 1 WHERE id = 6;
UPDATE posts SET comment_count = 1 WHERE id = 7;
UPDATE posts SET comment_count = 1 WHERE id = 8;
