package com.business.tabligbd.question.domain.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CreateQuestionRequest(
        @NotBlank(message = "User ID is required")
        String userId,

        @NotBlank(message = "User name is required")
        String userName,

        @NotBlank(message = "Question text is required")
        @Size(min = 10, max = 1000, message = "Question must be between 10 and 1000 characters")
        String questionText,

        String category  // defaults to GENERAL if null
) {}
