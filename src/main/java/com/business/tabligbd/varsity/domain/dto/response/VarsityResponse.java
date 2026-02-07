package com.business.tabligbd.varsity.domain.dto.response;

import com.business.tabligbd.varsity.domain.dto.VarsityContactPersonDto;

import java.time.LocalDateTime;
import java.util.List;

public record VarsityResponse(
        Long id,
        String name,
        String location,
        String address,
        Integer tabligMemberCount,
        String districtId,
        List<VarsityContactPersonDto> contactPersons,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {}
