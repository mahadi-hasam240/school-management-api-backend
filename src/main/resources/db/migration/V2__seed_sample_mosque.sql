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

  -- Insert second mosque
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
             'বাইতুল মুকাররম জাতীয় মসজিদ',
             'পল্টন, ঢাকা-১০০০',
             'ঢাকা',
             'ঢাকা',
             'বাংলাদেশের জাতীয় মসজিদ। তাবলিগ জামাত এর প্রধান কেন্দ্র।',
             'মাওলানা আব্দুল হাই',
             '01711223344',
             23.7337,
             90.4121,
             'seed',
             'seed',
             TRUE
         )
      RETURNING id INTO v_mosque_id;

  -- Prayer times for second mosque
  INSERT INTO mosque_prayer_times (
      mosque_id, fajr, dhuhr, asr, maghrib, isha, jummah
  )
  VALUES (
             v_mosque_id, '05:00:00', '13:00:00', '16:30:00', '18:15:00', '19:45:00', '13:30:00'
         );

  -- Tabligh info for second mosque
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
             '৫-কাজ সম্পন্ন',
             '১০০ জন',
             'পাকা',
             'হ্যাঁ',
             'আরবি, উর্দু, ইংরেজি',
             15,
             8,
             20,
             '৫ টি',
             'হ্যাঁ',
             '৫',
             50,
             30,
             80,
             'সক্রিয়',
             '১০ টি',
             'সার্বক্ষণিক',
             '৫ টি',
             '৮ টি',
             'আরবি, উর্দু'
         );

  -- Contact person for second mosque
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
             'মাওলানা সাইফুল ইসলাম',
             '01812334455',
             'সার্বক্ষণিক',
             'seed',
             'seed',
             TRUE
         );

  -- Facilities for second mosque
  INSERT INTO mosque_facilities (mosque_id, facility)
  VALUES (v_mosque_id, 'ওজুখানা'),
         (v_mosque_id, 'পার্কিং'),
         (v_mosque_id, 'এসি'),
         (v_mosque_id, 'লাইব্রেরী'),
         (v_mosque_id, 'মহিলা নামাজ কক্ষ');

  -- Insert third mosque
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
             'কাকরাইল মসজিদ',
             'কাকরাইল, ঢাকা',
             'ঢাকা',
             'ঢাকা',
             'তাবলিগ জামাত এর ঐতিহাসিক কেন্দ্র এবং প্রধান মসজিদ।',
             'মাওলানা যুবায়ের',
             '01912667788',
             23.7367,
             90.4101,
             'seed',
             'seed',
             TRUE
         )
      RETURNING id INTO v_mosque_id;

  -- Prayer times for third mosque
  INSERT INTO mosque_prayer_times (
      mosque_id, fajr, dhuhr, asr, maghrib, isha, jummah
  )
  VALUES (
             v_mosque_id, '05:00:00', '12:30:00', '16:00:00', '18:10:00', '19:30:00', '13:00:00'
         );

  -- Tabligh info for third mosque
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
             '৫-কাজ সম্পন্ন',
             '২০০ জন',
             'পাকা',
             'হ্যাঁ',
             'আরবি, উর্দু, ইংরেজি, ফার্সি',
             20,
             12,
             30,
             '৮ টি',
             'হ্যাঁ',
             '১০',
             100,
             60,
             150,
             'অত্যন্ত সক্রিয়',
             '২০ টি',
             'সার্বক্ষণিক',
             '১০ টি',
             '১৫ টি',
             'আরবি, উর্দু, ইংরেজি'
         );

  -- Contact persons for third mosque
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
             'হাফিজ আব্দুল্লাহ',
             '01712998877',
             'সার্বক্ষণিক',
             'seed',
             'seed',
             TRUE
         ),
         (
             v_mosque_id,
             'মাওলানা ইসমাইল',
             '01812445566',
             'সার্বক্ষণিক',
             'seed',
             'seed',
             TRUE
         );

  -- Facilities for third mosque
  INSERT INTO mosque_facilities (mosque_id, facility)
  VALUES (v_mosque_id, 'ওজুখানা'),
         (v_mosque_id, 'পার্কিং'),
         (v_mosque_id, 'এসি'),
         (v_mosque_id, 'লাইব্রেরী'),
         (v_mosque_id, 'মহিলা নামাজ কক্ষ'),
         (v_mosque_id, 'গেস্ট রুম'),
         (v_mosque_id, 'ক্যান্টিন');

END $$;
