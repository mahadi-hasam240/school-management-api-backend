package com.business.tabligbd.takaja.domain.dto.response;

import java.time.LocalDateTime;

public record TakajaResponse(
        Long id,
        String title,
        String description,
        String type,
        LocalDateTime date,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {}
