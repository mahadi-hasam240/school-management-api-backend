package com.business.tabligbd.shamana.domain.dto.response;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record ShamanaResponse(
        Long id,
        String name,
        String description,
        BigDecimal rentalPrice,
        Integer rentalDays,
        Boolean isAvailable,
        String imageUrl,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {}
