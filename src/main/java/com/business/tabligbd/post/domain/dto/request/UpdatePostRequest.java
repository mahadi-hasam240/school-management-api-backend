package com.business.tabligbd.post.domain.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record UpdatePostRequest(
        @NotBlank(message = "Text is required")
        String text,

        @Size(max = 50)
        String privacy  // public, halka, masjid
) {}
