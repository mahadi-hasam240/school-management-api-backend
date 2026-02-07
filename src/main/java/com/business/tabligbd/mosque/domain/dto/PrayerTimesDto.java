package com.business.tabligbd.mosque.domain.dto;

import java.time.LocalTime;

public record PrayerTimesDto(
        LocalTime fajr,
        LocalTime dhuhr,
        LocalTime asr,
        LocalTime maghrib,
        LocalTime isha,
        LocalTime jummah
) {}

