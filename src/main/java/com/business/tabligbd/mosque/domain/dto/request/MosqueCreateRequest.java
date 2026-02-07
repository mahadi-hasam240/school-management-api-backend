package com.business.tabligbd.mosque.domain.dto.request;


import com.business.tabligbd.mosque.domain.dto.ContactPersonDto;
import com.business.tabligbd.mosque.domain.dto.PrayerTimesDto;
import com.business.tabligbd.mosque.domain.dto.TabligInfoDto;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;
import java.util.List;

public record MosqueCreateRequest(
        @NotBlank @Size(max = 255) String name,
        @NotBlank String address,
        @Size(max = 120) String city,
        @Size(max = 120) String district,
        @Size(max = 120) String halka,
        String description,
        @Size(max = 180) String imam,
        @Size(max = 40) String phoneNumber,

        BigDecimal latitude,
        BigDecimal longitude,

        @Valid PrayerTimesDto prayerTimes,
        @Valid TabligInfoDto tablighInformationMoshjid,

        List<@Size(max = 120) String> facilities,
        @Valid List<ContactPersonDto> contactPersons
) {}

