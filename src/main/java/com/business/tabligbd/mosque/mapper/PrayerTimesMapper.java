package com.business.tabligbd.mosque.mapper;

import com.business.tabligbd.mosque.domain.dto.request.PrayerTimesUpsertRequest;
import com.business.tabligbd.mosque.domain.dto.response.PrayerTimesResponse;
import com.business.tabligbd.mosque.domain.entity.MosquePrayerTimes;

public final class PrayerTimesMapper {
    private PrayerTimesMapper() {}

    public static void apply(MosquePrayerTimes entity, PrayerTimesUpsertRequest req) {
        entity.setFajr(req.fajr());
        entity.setDhuhr(req.dhuhr());
        entity.setAsr(req.asr());
        entity.setMaghrib(req.maghrib());
        entity.setIsha(req.isha());
        entity.setJummah(req.jummah());
    }

    public static PrayerTimesResponse toResponse(MosquePrayerTimes entity) {
        return new PrayerTimesResponse(
                entity.getMosqueId(),
                entity.getFajr(),
                entity.getDhuhr(),
                entity.getAsr(),
                entity.getMaghrib(),
                entity.getIsha(),
                entity.getJummah()
        );
    }
}

