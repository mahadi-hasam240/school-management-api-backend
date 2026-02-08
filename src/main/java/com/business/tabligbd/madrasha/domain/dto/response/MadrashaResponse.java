package com.business.tabligbd.madrasha.domain.dto.response;

import com.business.tabligbd.madrasha.domain.dto.MadrashaContactPersonDto;

import java.time.LocalDateTime;
import java.util.List;

public record MadrashaResponse(
        Long id,
        String name,
        String location,
        String address,
        Integer tabligMemberCount,
        String districtId,
        List<MadrashaContactPersonDto> contactPersons,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {}
