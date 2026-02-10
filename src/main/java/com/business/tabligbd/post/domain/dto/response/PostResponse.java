package com.business.tabligbd.post.domain.dto.response;

import java.time.LocalDateTime;

public record PostResponse(
        Long id,
        String userId,
        String userName,
        String userHalkaId,
        String text,
        String privacy,
        Integer commentCount,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {}
