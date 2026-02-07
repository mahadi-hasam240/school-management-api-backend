package com.business.tabligbd.question.domain.dto.response;

import java.time.LocalDateTime;

public record QuestionResponse(
        Long id,
        String userId,
        String userName,
        String questionText,
        String answerText,
        String answeredBy,
        String status,
        String category,
        String categoryBangla,
        LocalDateTime answeredAt,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {}
