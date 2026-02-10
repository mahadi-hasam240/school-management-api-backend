package com.business.tabligbd.question.mapper;

import com.business.tabligbd.question.domain.dto.request.CreateQuestionRequest;
import com.business.tabligbd.question.domain.dto.request.UpdateQuestionRequest;
import com.business.tabligbd.question.domain.dto.response.QuestionResponse;
import com.business.tabligbd.question.domain.entity.Question;
import com.business.tabligbd.question.domain.enums.QuestionCategory;
import com.business.tabligbd.question.domain.enums.QuestionStatus;

public final class QuestionMapper {
    private QuestionMapper() {}

    public static Question toEntity(CreateQuestionRequest req) {
        Question question = new Question();
        question.setUserId(req.userId());
        question.setUserName(req.userName());
        question.setQuestionText(req.questionText());
        question.setStatus(QuestionStatus.PENDING);

        if (req.category() != null && !req.category().isEmpty()) {
            question.setCategory(QuestionCategory.fromValue(req.category()));
        } else {
            question.setCategory(QuestionCategory.GENERAL);
        }

        return question;
    }

    public static void updateEntity(Question question, UpdateQuestionRequest req) {
        if (req.questionText() != null && !req.questionText().isEmpty()) {
            question.setQuestionText(req.questionText());
        }
        if (req.category() != null && !req.category().isEmpty()) {
            question.setCategory(QuestionCategory.fromValue(req.category()));
        }
    }

    public static QuestionResponse toResponse(Question question) {
        return new QuestionResponse(
                question.getId(),
                question.getUserId(),
                question.getUserName(),
                question.getQuestionText(),
                question.getAnswerText(),
                question.getAnsweredBy(),
                question.getStatus().getValue(),
                question.getCategory().getValue(),
                question.getCategory().getBanglaName(),
                question.getAnsweredAt(),
                question.getCreatedAt(),
                question.getUpdatedAt()
        );
    }
}
