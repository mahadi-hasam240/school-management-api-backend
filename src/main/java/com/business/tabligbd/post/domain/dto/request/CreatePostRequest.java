package com.business.tabligbd.post.domain.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CreatePostRequest(
        @NotBlank(message = "User ID is required")
        String userId,

        @NotBlank(message = "User name is required")
        String userName,

        String userHalkaId,

        @NotBlank(message = "Text is required")
        String text,

        @Size(max = 50)
        String privacy  // public, halka, masjid
) {}
