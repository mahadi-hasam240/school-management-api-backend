package com.business.tabligbd.mosque.domain.dto.response;

import java.time.LocalDateTime;

public record ContactPersonResponse(
        Long id,
        Long mosqueId,
        String name,
        String phone,
        String maxPeriod,
        Boolean isActive,
        String createdBy,
        String updatedBy,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {}

