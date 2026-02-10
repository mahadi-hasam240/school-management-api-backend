package com.business.tabligbd.question.domain.dto.request;

import jakarta.validation.constraints.Size;

public record UpdateQuestionRequest(
        @Size(min = 10, max = 1000, message = "Question must be between 10 and 1000 characters")
        String questionText,

        String category
) {}
