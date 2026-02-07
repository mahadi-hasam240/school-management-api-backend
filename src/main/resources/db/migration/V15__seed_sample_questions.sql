-- Seed sample questions data
INSERT INTO questions (user_id, user_name, question_text, answer_text, answered_by, status, category, answered_at, created_at, is_active)
VALUES
    -- Answered: Salat question
    (
        'user_001', 'মোহাম্মদ রহিম',
        'ফজরের নামাজে সূরা ফাতিহার পর কোন সূরা পড়া উত্তম? দীর্ঘ সূরা পড়ার কি বিশেষ ফজিলত আছে?',
        'ফজরের নামাজে দীর্ঘ সূরা পড়া সুন্নত। রাসূলুল্লাহ (সা.) ফজরের নামাজে সূরা ওয়াকিয়া, সূরা তূর, সূরা ক্বাফ ইত্যাদি দীর্ঘ সূরা পড়তেন। তবে ইমাম হলে মুসল্লিদের অবস্থা বিবেচনা করা উচিত।',
        'মুফতি আব্দুল্লাহ',
        'ANSWERED', 'SALAT',
        CURRENT_TIMESTAMP - INTERVAL '1 day',
        CURRENT_TIMESTAMP - INTERVAL '3 days', TRUE
    ),
    -- Answered: Fasting question
    (
        'user_002', 'আবদুল করিম',
        'রমজানে ইফতারের আগে কি দোয়া পড়তে হয়? এবং ইফতারের সময় কোন আমল করা উত্তম?',
        'ইফতারের সময় এই দোয়া পড়া সুন্নত: "اللهم لك صمت وعلى رزقك أفطرت" অর্থাৎ "হে আল্লাহ, আপনারই জন্য রোজা রেখেছি এবং আপনারই রিযিক দিয়ে ইফতার করছি।" খেজুর দিয়ে ইফতার করা সুন্নত।',
        'শায়খ তারিকুল ইসলাম',
        'ANSWERED', 'FASTING',
        CURRENT_TIMESTAMP - INTERVAL '2 days',
        CURRENT_TIMESTAMP - INTERVAL '5 days', TRUE
    ),
    -- Answered: Zakat question
    (
        'user_003', 'মোহাম্মদ হাসান',
        'সোনার জাকাতের নিসাব কত? এবং কিভাবে হিসাব করতে হয়?',
        'সোনার জাকাতের নিসাব হল সাড়ে সাত (৭.৫) তোলা বা ৮৭.৪৮ গ্রাম। যদি কারো কাছে এই পরিমাণ বা তার বেশি সোনা এক বছর থাকে, তাহলে তার বাজার মূল্যের ২.৫% জাকাত দিতে হবে।',
        'মুফতি আব্দুল্লাহ',
        'ANSWERED', 'ZAKAT',
        CURRENT_TIMESTAMP - INTERVAL '12 hours',
        CURRENT_TIMESTAMP - INTERVAL '2 days', TRUE
    ),
    -- Answered: Hadith question
    (
        'user_005', 'খালিদ ইবনে ওয়ালিদ',
        'তাবলিগে যাওয়ার ফজিলত সম্পর্কে কোন হাদিস আছে কি?',
        'আল্লাহর রাস্তায় দাওয়াতের জন্য বের হওয়ার ফজিলত অনেক। রাসূলুল্লাহ (সা.) বলেছেন: "তোমাদের মধ্যে সর্বোত্তম সেই ব্যক্তি যে কুরআন শিখে এবং শেখায়।" (বুখারী) এছাড়া "আল্লাহর পথে এক সকাল বা এক সন্ধ্যা ব্যয় করা দুনিয়া ও তার মধ্যে যা আছে তার চেয়ে উত্তম।" (বুখারী)',
        'শায়খ তারিকুল ইসলাম',
        'ANSWERED', 'HADITH',
        CURRENT_TIMESTAMP - INTERVAL '6 hours',
        CURRENT_TIMESTAMP - INTERVAL '1 day', TRUE
    ),
    -- Pending: Hajj question
    (
        'user_004', 'আহমদ আলী',
        'হজের সময় মিনায় কত দিন থাকতে হয়? এবং মিনায় থাকাকালীন কোন আমলগুলো গুরুত্বপূর্ণ?',
        NULL, NULL,
        'PENDING', 'HAJJ',
        NULL,
        CURRENT_TIMESTAMP - INTERVAL '6 hours', TRUE
    ),
    -- Pending: Aqeedah question
    (
        'user_006', 'ইউসুফ আলী',
        'তাকদীরে বিশ্বাস করা কি ফরজ? তাকদীর সম্পর্কে সঠিক আকীদা কি?',
        NULL, NULL,
        'PENDING', 'AQEEDAH',
        NULL,
        CURRENT_TIMESTAMP - INTERVAL '3 hours', TRUE
    ),
    -- Pending: Fiqh question
    (
        'user_007', 'সাইফুল ইসলাম',
        'মাসবুক ব্যক্তি (যে নামাজে দেরিতে শামিল হয়েছে) ইমামের সাথে সালাম ফেরানোর পর কিভাবে বাকি নামাজ আদায় করবে?',
        NULL, NULL,
        'PENDING', 'FIQH',
        NULL,
        CURRENT_TIMESTAMP - INTERVAL '1 hour', TRUE
    ),
    -- Answered: Quran question
    (
        'user_010', 'নাসির উদ্দিন',
        'কুরআন তিলাওয়াতের আদব কি কি? এবং কুরআন পড়ার সময় কোন দিকে মুখ করে বসতে হয়?',
        'কুরআন তিলাওয়াতের আদবসমূহ: ১) ওযু করে পড়া ২) কিবলামুখী হয়ে বসা মুস্তাহাব ৩) আউযুবিল্লাহ পড়া ৪) বিসমিল্লাহ পড়া ৫) ধীরে ধীরে তারতীলের সাথে পড়া ৬) অর্থ বুঝে পড়ার চেষ্টা করা ৭) সিজদার আয়াত আসলে সিজদা করা। কিবলামুখী হওয়া মুস্তাহাব, তবে অন্য দিকে মুখ করে পড়লেও তিলাওয়াত হবে।',
        'মুফতি আব্দুল্লাহ',
        'ANSWERED', 'QURAN',
        CURRENT_TIMESTAMP - INTERVAL '4 hours',
        CURRENT_TIMESTAMP - INTERVAL '8 hours', TRUE
    ),
    -- Pending: General question
    (
        'user_001', 'মোহাম্মদ রহিম',
        'তাবলিগের ছয় উসূল কি কি? এবং এগুলোর গুরুত্ব সম্পর্কে জানতে চাই।',
        NULL, NULL,
        'PENDING', 'GENERAL',
        NULL,
        CURRENT_TIMESTAMP - INTERVAL '30 minutes', TRUE
    ),
    -- Answered: General question
    (
        'user_009', 'জাফর ইকবাল',
        'ইসলামে পর্দার বিধান কি? পুরুষ এবং নারী উভয়ের জন্য পর্দার নিয়ম কি?',
        'ইসলামে পর্দা ফরজ। পুরুষদের জন্য: নাভি থেকে হাঁটু পর্যন্ত ঢাকা ফরজ এবং দৃষ্টি অবনত রাখা। নারীদের জন্য: মুখ ও হাতের কব্জি ছাড়া সমস্ত শরীর ঢাকা ফরজ (হানাফী মাযহাব অনুযায়ী)। আল্লাহ তায়ালা সূরা নূরে (আয়াত ৩০-৩১) পুরুষ ও নারী উভয়কে পর্দা রক্ষার নির্দেশ দিয়েছেন।',
        'শায়খ তারিকুল ইসলাম',
        'ANSWERED', 'GENERAL',
        CURRENT_TIMESTAMP - INTERVAL '1 day 6 hours',
        CURRENT_TIMESTAMP - INTERVAL '4 days', TRUE
    );
