package com.business.tabligbd.khuruj.domain.dto.request;

import jakarta.validation.constraints.Positive;

import java.time.LocalDateTime;

public record UpdateKhurujRequest(
        String type,

        LocalDateTime date,

        String district,

        String halka,

        @Positive(message = "Member count must be greater than 0")
        Integer member,

        String mosjidId
) {}
