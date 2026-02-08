package com.business.tabligbd.madrasha.domain.dto.request;

import com.business.tabligbd.madrasha.domain.dto.MadrashaContactPersonDto;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.util.List;

public record MadrashaCreateRequest(
        @NotBlank @Size(max = 255) String name,
        @Size(max = 120) String location,
        @NotBlank String address,
        Integer tabligMemberCount,
        @Size(max = 50) String districtId,
        @Valid List<MadrashaContactPersonDto> contactPersons
) {}
