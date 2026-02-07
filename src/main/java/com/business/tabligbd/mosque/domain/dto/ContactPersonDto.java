package com.business.tabligbd.mosque.domain.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record ContactPersonDto(
        @NotBlank @Size(max = 180) String name,
        @NotBlank @Size(max = 40) String phone,
        @Size(max = 120) String maxPeriod
) {}

