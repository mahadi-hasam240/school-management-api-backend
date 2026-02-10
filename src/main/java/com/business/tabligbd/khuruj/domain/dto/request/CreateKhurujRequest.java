package com.business.tabligbd.khuruj.domain.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.time.LocalDateTime;

public record CreateKhurujRequest(
        @NotBlank(message = "Type is required")
        String type,

        @NotBlank(message = "Created by user ID is required")
        String createdBy,

        @NotNull(message = "Date is required")
        LocalDateTime date,

        @NotBlank(message = "District is required")
        String district,

        @NotBlank(message = "Halka is required")
        String halka,

        @NotNull(message = "Member count is required")
        @Positive(message = "Member count must be greater than 0")
        Integer member,

        @NotBlank(message = "Mosque ID is required")
        String mosjidId
) {}
