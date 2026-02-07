package com.business.tabligbd.post.domain.dto.response;

import java.time.LocalDateTime;

public record CommentResponse(
        Long id,
        Long postId,
        String userId,
        String userName,
        String text,
        LocalDateTime createdAt
) {}
