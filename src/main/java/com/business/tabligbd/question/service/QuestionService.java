package com.business.tabligbd.question.service;

import com.business.tabligbd.common.exceptions.BadRequestException;
import com.business.tabligbd.common.exceptions.NotFoundException;
import com.business.tabligbd.question.domain.dto.request.AnswerQuestionRequest;
import com.business.tabligbd.question.domain.dto.request.CreateQuestionRequest;
import com.business.tabligbd.question.domain.dto.request.UpdateQuestionRequest;
import com.business.tabligbd.question.domain.dto.response.QuestionResponse;
import com.business.tabligbd.question.domain.entity.Question;
import com.business.tabligbd.question.domain.enums.QuestionCategory;
import com.business.tabligbd.question.domain.enums.QuestionStatus;
import com.business.tabligbd.question.mapper.QuestionMapper;
import com.business.tabligbd.question.repository.QuestionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class QuestionService {

    private final QuestionRepository questionRepository;

    @Transactional
    public QuestionResponse create(CreateQuestionRequest request) {
        Question question = QuestionMapper.toEntity(request);
        Question saved = questionRepository.save(question);
        return QuestionMapper.toResponse(saved);
    }

    @Transactional(readOnly = true)
    public QuestionResponse getById(Long id) {
        Question question = questionRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Question not found: " + id));
        return QuestionMapper.toResponse(question);
    }

    @Transactional(readOnly = true)
    public Page<QuestionResponse> getAll(Pageable pageable) {
        return questionRepository.findByOrderByCreatedAtDesc(pageable)
                .map(QuestionMapper::toResponse);
    }

    @Transactional(readOnly = true)
    public Page<QuestionResponse> getAnswered(Pageable pageable) {
        return questionRepository.findByStatusOrderByAnsweredAtDesc(QuestionStatus.ANSWERED, pageable)
                .map(QuestionMapper::toResponse);
    }

    @Transactional(readOnly = true)
    public Page<QuestionResponse> getAnsweredByCategory(String categoryValue, Pageable pageable) {
        QuestionCategory category = QuestionCategory.fromValue(categoryValue);
        return questionRepository.findByStatusAndCategoryOrderByAnsweredAtDesc(
                QuestionStatus.ANSWERED, category, pageable)
                .map(QuestionMapper::toResponse);
    }

    @Transactional(readOnly = true)
    public Page<QuestionResponse> getPending(Pageable pageable) {
        return questionRepository.findByStatusOrderByCreatedAtDesc(QuestionStatus.PENDING, pageable)
                .map(QuestionMapper::toResponse);
    }

    @Transactional(readOnly = true)
    public Page<QuestionResponse> getByUser(String userId, Pageable pageable) {
        return questionRepository.findByUserIdOrderByCreatedAtDesc(userId, pageable)
                .map(QuestionMapper::toResponse);
    }

    @Transactional(readOnly = true)
    public Page<QuestionResponse> getByUserAndStatus(String userId, String statusValue, Pageable pageable) {
        QuestionStatus status = QuestionStatus.fromValue(statusValue);
        return questionRepository.findByUserIdAndStatusOrderByCreatedAtDesc(userId, status, pageable)
                .map(QuestionMapper::toResponse);
    }

    @Transactional(readOnly = true)
    public Page<QuestionResponse> getByCategory(String categoryValue, Pageable pageable) {
        QuestionCategory category = QuestionCategory.fromValue(categoryValue);
        return questionRepository.findByCategoryOrderByCreatedAtDesc(category, pageable)
                .map(QuestionMapper::toResponse);
    }

    @Transactional(readOnly = true)
    public Page<QuestionResponse> search(String keyword, String categoryValue, boolean answeredOnly, Pageable pageable) {
        if (keyword == null || keyword.trim().isEmpty()) {
            if (answeredOnly) {
                if (categoryValue != null && !categoryValue.isEmpty()) {
                    return getAnsweredByCategory(categoryValue, pageable);
                }
                return getAnswered(pageable);
            }
            if (categoryValue != null && !categoryValue.isEmpty()) {
                return getByCategory(categoryValue, pageable);
            }
            return getAll(pageable);
        }

        String trimmed = keyword.trim();

        if (answeredOnly) {
            return questionRepository.searchAnsweredQuestions(trimmed, pageable)
                    .map(QuestionMapper::toResponse);
        }

        if (categoryValue != null && !categoryValue.isEmpty()) {
            QuestionCategory category = QuestionCategory.fromValue(categoryValue);
            return questionRepository.searchByCategory(trimmed, category, pageable)
                    .map(QuestionMapper::toResponse);
        }

        return questionRepository.searchQuestions(trimmed, pageable)
                .map(QuestionMapper::toResponse);
    }

    @Transactional
    public QuestionResponse answer(Long id, AnswerQuestionRequest request) {
        Question question = questionRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Question not found: " + id));

        if (question.getStatus() == QuestionStatus.ANSWERED) {
            throw new BadRequestException("Question is already answered");
        }

        question.setAnswerText(request.answerText());
        question.setAnsweredBy(request.answeredBy());
        question.setStatus(QuestionStatus.ANSWERED);
        question.setAnsweredAt(LocalDateTime.now());

        Question saved = questionRepository.save(question);
        return QuestionMapper.toResponse(saved);
    }

    @Transactional
    public QuestionResponse update(Long id, UpdateQuestionRequest request) {
        Question question = questionRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Question not found: " + id));

        if (question.getStatus() == QuestionStatus.ANSWERED) {
            throw new BadRequestException("Cannot update an already answered question");
        }

        QuestionMapper.updateEntity(question, request);
        Question saved = questionRepository.save(question);
        return QuestionMapper.toResponse(saved);
    }

    @Transactional
    public void delete(Long id) {
        if (!questionRepository.existsById(id)) {
            throw new NotFoundException("Question not found: " + id);
        }
        questionRepository.deleteById(id);
    }
}
