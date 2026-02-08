package com.business.tabligbd.shamana.domain.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;

public record ShamanaUpdateRequest(
        @NotBlank @Size(max = 255) String name,
        @NotBlank String description,
        @NotNull @Positive BigDecimal rentalPrice,
        Boolean isAvailable,
        String imageUrl
) {}
