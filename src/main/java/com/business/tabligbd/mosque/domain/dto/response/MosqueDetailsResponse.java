package com.business.tabligbd.mosque.domain.dto.response;

import java.math.BigDecimal;
import java.time.LocalTime;
import java.util.List;

public record MosqueDetailsResponse(
        Long id,
        String name,
        String address,
        String city,
        String district,
        String description,
        String imam,
        String phoneNumber,
        BigDecimal latitude,
        BigDecimal longitude,

        PrayerTimesDto prayerTimes,
        TablighInfoDto tablighInfo,
        List<ContactPersonDto> contactPersons,
        List<FacilityDto> facilities
) {

    public record PrayerTimesDto(
            LocalTime fajr,
            LocalTime dhuhr,
            LocalTime asr,
            LocalTime maghrib,
            LocalTime isha,
            LocalTime jummah
    ) {}

    public record TablighInfoDto(
            String fiveKaj,
            String maxManStay,
            String isBuildingConcrete,
            String isForeignTabligJatamatCanStay,
            String languageTranslator,
            Integer pieRoom,
            Integer bathRoom,
            Integer toiletCount,
            String highCommodeToilet,
            String isAc,
            String femaleStayHouses,
            Integer threeChillaMember,
            Integer oneChillaMember,
            String mosqueTabligMember,
            String status,
            String monthlyMaxJamatTakeWillingly,
            String helpByTabligMember,
            String ekram,
            String maxThreeJamatKhuruj,
            String differentLanguageCanSpeakFemale
    ) {}

    public record ContactPersonDto(
            Long id,
            String name,
            String phone,
            String maxPeriod
    ) {}

    public record FacilityDto(
            Long id,
            String facility
    ) {}
}

