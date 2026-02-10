package com.business.tabligbd.post.domain.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record CreateCommentRequest(
        @NotNull(message = "Post ID is required")
        Long postId,

        @NotBlank(message = "User ID is required")
        String userId,

        @NotBlank(message = "User name is required")
        String userName,

        @NotBlank(message = "Text is required")
        String text
) {}
