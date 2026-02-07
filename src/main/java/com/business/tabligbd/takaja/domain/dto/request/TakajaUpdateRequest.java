package com.business.tabligbd.takaja.domain.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.time.LocalDateTime;

public record TakajaUpdateRequest(
        @NotBlank @Size(max = 255) String title,
        String description,
        @Size(max = 100) String type,
        LocalDateTime date
) {}
