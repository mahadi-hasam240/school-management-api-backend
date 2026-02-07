package com.business.tabligbd.mosque.domain.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;

public record MosqueUpdateRequest(

        @NotBlank
        @Size(max = 255)
        String name,

        @NotBlank
        String address,

        @Size(max = 120)
        String city,

        @Size(max = 120)
        String district,

        String description,

        @Size(max = 180)
        String imam,

        @Size(max = 40)
        String phoneNumber,

        BigDecimal latitude,
        BigDecimal longitude
) {}


