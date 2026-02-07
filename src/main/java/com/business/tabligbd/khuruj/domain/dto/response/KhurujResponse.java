package com.business.tabligbd.khuruj.domain.dto.response;

import java.time.LocalDateTime;

public record KhurujResponse(
        Long id,
        String type,
        String displayTitle,
        String createdBy,
        LocalDateTime date,
        String district,
        String halka,
        Integer member,
        String mosjidId,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {}
