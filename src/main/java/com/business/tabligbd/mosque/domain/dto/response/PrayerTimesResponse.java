package com.business.tabligbd.mosque.domain.dto.response;

import java.time.LocalTime;

public record PrayerTimesResponse(
        Long mosqueId,
        LocalTime fajr,
        LocalTime dhuhr,
        LocalTime asr,
        LocalTime maghrib,
        LocalTime isha,
        LocalTime jummah
) {}

