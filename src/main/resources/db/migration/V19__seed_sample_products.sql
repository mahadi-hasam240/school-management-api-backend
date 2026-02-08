-- Seed sample products for the shop
INSERT INTO products (name, description, price, discount_price, image_url, category, stock_quantity, is_available, created_at, is_active)
VALUES
    -- BOOKS
    ('ফাযায়েলে আমল', 'তাবলিগ জামাতের প্রসিদ্ধ কিতাব। শাইখুল হাদিস মাওলানা মুহাম্মদ যাকারিয়া (রহ.) কর্তৃক রচিত।', 350.00, 299.00, NULL, 'BOOKS', 100, TRUE, CURRENT_TIMESTAMP, TRUE),
    ('ফাযায়েলে সাদাকাত', 'দান-সদকার ফযিলত সম্পর্কে বিস্তারিত আলোচনা। মাওলানা মুহাম্মদ যাকারিয়া (রহ.) রচিত।', 300.00, 250.00, NULL, 'BOOKS', 80, TRUE, CURRENT_TIMESTAMP, TRUE),
    ('মুন্তাখাব হাদিস', 'ছয় নম্বর (ছয় গুণ) এর উপর হাদিস সংকলন। মাওলানা ইউসুফ (রহ.) কর্তৃক সংকলিত।', 400.00, NULL, NULL, 'BOOKS', 60, TRUE, CURRENT_TIMESTAMP, TRUE),
    ('হায়াতুস সাহাবা', 'সাহাবায়ে কেরামের জীবন ও আমল সম্পর্কে বিস্তারিত। তিন খন্ড সেট।', 1200.00, 999.00, NULL, 'BOOKS', 30, TRUE, CURRENT_TIMESTAMP, TRUE),
    ('রিয়াদুস সালিহীন', 'ইমাম নববী (রহ.) রচিত প্রসিদ্ধ হাদিস গ্রন্থ। বাংলা অনুবাদ সহ।', 500.00, 450.00, NULL, 'BOOKS', 45, TRUE, CURRENT_TIMESTAMP, TRUE),

    -- CLOTHING
    ('সাদা পাঞ্জাবি (লং)', 'উন্নত মানের সুতি কাপড়ের সাদা পাঞ্জাবি। সাইজ: M, L, XL, XXL', 850.00, 750.00, NULL, 'CLOTHING', 50, TRUE, CURRENT_TIMESTAMP, TRUE),
    ('সাদা টুপি (কটন)', 'আরামদায়ক সুতি টুপি। সাদা রঙ। এক সাইজ।', 120.00, NULL, NULL, 'CLOTHING', 200, TRUE, CURRENT_TIMESTAMP, TRUE),
    ('জুব্বা (ক্রিম কালার)', 'প্রিমিয়াম মানের জুব্বা। আরব স্টাইল। সাইজ: 54, 56, 58, 60', 1500.00, 1299.00, NULL, 'CLOTHING', 25, TRUE, CURRENT_TIMESTAMP, TRUE),
    ('ইহরামের কাপড়', 'হজ্জ ও উমরার জন্য ইহরামের দুই টুকরো কাপড়। উন্নত মানের তোয়ালে কাপড়।', 600.00, 500.00, NULL, 'CLOTHING', 40, TRUE, CURRENT_TIMESTAMP, TRUE),

    -- PRAYER_ITEMS
    ('জায়নামাজ (তুর্কি)', 'তুর্কি ডিজাইনের নরম জায়নামাজ। সাইজ: ১২০ x ৭০ সেমি।', 450.00, 399.00, NULL, 'PRAYER_ITEMS', 70, TRUE, CURRENT_TIMESTAMP, TRUE),
    ('তাসবিহ (১০০ দানা)', 'কাঠের তৈরি ১০০ দানার তাসবিহ। উন্নত মানের।', 150.00, NULL, NULL, 'PRAYER_ITEMS', 150, TRUE, CURRENT_TIMESTAMP, TRUE),
    ('মিসওয়াক (৬ পিস)', 'তাজা পিলু গাছের মিসওয়াক। ৬ পিসের প্যাক।', 180.00, 150.00, NULL, 'PRAYER_ITEMS', 100, TRUE, CURRENT_TIMESTAMP, TRUE),
    ('ডিজিটাল তাসবিহ কাউন্টার', 'ডিজিটাল ফিঙ্গার তাসবিহ কাউন্টার। ব্যাটারি সহ।', 80.00, NULL, NULL, 'PRAYER_ITEMS', 200, TRUE, CURRENT_TIMESTAMP, TRUE),

    -- PERFUME
    ('আতর - মিশকে আম্বর', 'আরবীয় উন্নত মানের আতর। ৬ মিলি বোতল।', 250.00, NULL, NULL, 'PERFUME', 60, TRUE, CURRENT_TIMESTAMP, TRUE),
    ('আতর - উদ', 'প্রিমিয়াম উদ আতর। ৩ মিলি বোতল।', 500.00, 450.00, NULL, 'PERFUME', 35, TRUE, CURRENT_TIMESTAMP, TRUE),
    ('সুরমা (ইসফাহানী)', 'ইসফাহানী সুরমা। চোখের জন্য উপকারী। সুন্নতি আমল।', 200.00, 170.00, NULL, 'PERFUME', 80, TRUE, CURRENT_TIMESTAMP, TRUE),

    -- FOOD
    ('আজওয়া খেজুর (১ কেজি)', 'মদিনার আজওয়া খেজুর। প্রিমিয়াম কোয়ালিটি। ১ কেজি প্যাক।', 2500.00, 2200.00, NULL, 'FOOD', 20, TRUE, CURRENT_TIMESTAMP, TRUE),
    ('মদিনার খেজুর (১ কেজি)', 'মদিনার সাধারণ খেজুর। ১ কেজি প্যাক।', 800.00, 700.00, NULL, 'FOOD', 50, TRUE, CURRENT_TIMESTAMP, TRUE),
    ('কালোজিরা মধু (৫০০ গ্রাম)', 'খাঁটি কালোজিরা ফুলের মধু। সুন্দরবনের মধু।', 650.00, NULL, NULL, 'FOOD', 40, TRUE, CURRENT_TIMESTAMP, TRUE),
    ('জমজমের পানি (৫ লিটার)', 'মক্কা থেকে আনা জমজমের পবিত্র পানি। ৫ লিটার জার।', 1500.00, 1350.00, NULL, 'FOOD', 15, TRUE, CURRENT_TIMESTAMP, TRUE);
