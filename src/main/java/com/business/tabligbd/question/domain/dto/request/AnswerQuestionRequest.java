package com.business.tabligbd.question.domain.dto.request;

import jakarta.validation.constraints.NotBlank;

public record AnswerQuestionRequest(
        @NotBlank(message = "Answer text is required")
        String answerText,

        @NotBlank(message = "Answered by (scholar/admin name) is required")
        String answeredBy
) {}
