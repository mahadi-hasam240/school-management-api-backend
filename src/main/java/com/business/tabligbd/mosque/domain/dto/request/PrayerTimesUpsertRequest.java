package com.business.tabligbd.mosque.domain.dto.request;

import java.time.LocalTime;

public record PrayerTimesUpsertRequest(
        LocalTime fajr,
        LocalTime dhuhr,
        LocalTime asr,
        LocalTime maghrib,
        LocalTime isha,
        LocalTime jummah
) {}

