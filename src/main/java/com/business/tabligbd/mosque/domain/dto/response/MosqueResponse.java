package com.business.tabligbd.mosque.domain.dto.response;

import com.business.tabligbd.mosque.domain.dto.ContactPersonDto;
import com.business.tabligbd.mosque.domain.dto.PrayerTimesDto;
import com.business.tabligbd.mosque.domain.dto.TabligInfoDto;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public record MosqueResponse(
        Long id,
        String name,
        String address,
        String city,
        String district,
        String halka,
        String description,
        String imam,
        String phoneNumber,
        BigDecimal latitude,
        BigDecimal longitude,
        PrayerTimesDto prayerTimes,
        TabligInfoDto tablighInformationMosque,
        List<String> facilities,
        List<ContactPersonDto> contactPersons,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {}
