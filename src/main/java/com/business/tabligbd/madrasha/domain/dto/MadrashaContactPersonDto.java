package com.business.tabligbd.madrasha.domain.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record MadrashaContactPersonDto(
        @NotBlank @Size(max = 180) String name,
        @NotBlank @Size(max = 40) String phone,
        @Size(max = 100) String email,
        @Size(max = 200) String designation
) {}
