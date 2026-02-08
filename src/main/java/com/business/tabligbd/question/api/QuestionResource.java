package com.business.tabligbd.question.api;

import com.business.tabligbd.common.builder.ApiResponseBuilder;
import com.business.tabligbd.common.response.ApiResponse;
import com.business.tabligbd.common.response.PaginatedResponse;
import com.business.tabligbd.question.domain.dto.request.AnswerQuestionRequest;
import com.business.tabligbd.question.domain.dto.request.CreateQuestionRequest;
import com.business.tabligbd.question.domain.dto.request.UpdateQuestionRequest;
import com.business.tabligbd.question.domain.dto.response.QuestionResponse;
import com.business.tabligbd.question.service.QuestionService;
import com.business.tabligbd.question.utils.AppUtils;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequiredArgsConstructor
@RequestMapping(AppUtils.BASE_URL + "/questions")
@Tag(name = "Question / Masala", description = "প্রশ্ন ও মাসআলা জিজ্ঞাসা APIs")
public class QuestionResource {

    private final QuestionService questionService;

    /**
     * Submit a new question.
     * আপনার প্রশ্নের উত্তর পাওয়ার পর আপনাকে জানানো হবে ইনশাআল্লাহ
     */
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ResponseEntity<ApiResponse<QuestionResponse>> create(
            @Valid @RequestBody CreateQuestionRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponseBuilder.success(questionService.create(request)));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<QuestionResponse>> getById(@PathVariable Long id) {
        return ResponseEntity.ok(ApiResponseBuilder.success(questionService.getById(id)));
    }

    /**
     * List questions with optional filters.
     * Supports: userId, status, category, answeredOnly
     */
    @GetMapping
    public ResponseEntity<ApiResponse<PaginatedResponse<QuestionResponse>>> getAll(
            @RequestParam(required = false) String userId,
            @RequestParam(required = false) String status,
            @RequestParam(required = false) String category,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        Pageable pageable = PageRequest.of(page, size);
        Page<QuestionResponse> result;

        if (userId != null && !userId.isEmpty() && status != null && !status.isEmpty()) {
            result = questionService.getByUserAndStatus(userId, status, pageable);
        } else if (userId != null && !userId.isEmpty()) {
            result = questionService.getByUser(userId, pageable);
        } else if (status != null && !status.isEmpty() && category != null && !category.isEmpty()) {
            // answered + category filter
            if ("ANSWERED".equalsIgnoreCase(status)) {
                result = questionService.getAnsweredByCategory(category, pageable);
            } else {
                result = questionService.getByCategory(category, pageable);
            }
        } else if (status != null && !status.isEmpty()) {
            if ("ANSWERED".equalsIgnoreCase(status)) {
                result = questionService.getAnswered(pageable);
            } else {
                result = questionService.getPending(pageable);
            }
        } else if (category != null && !category.isEmpty()) {
            result = questionService.getByCategory(category, pageable);
        } else {
            result = questionService.getAll(pageable);
        }

        return ResponseEntity.ok(ApiResponseBuilder.successPaginated(result));
    }

    /**
     * Get all answered questions, optionally by category.
     */
    @GetMapping("/answered")
    public ResponseEntity<ApiResponse<PaginatedResponse<QuestionResponse>>> getAnswered(
            @RequestParam(required = false) String category,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        Pageable pageable = PageRequest.of(page, size);
        Page<QuestionResponse> result;

        if (category != null && !category.isEmpty() && !"all".equalsIgnoreCase(category)) {
            result = questionService.getAnsweredByCategory(category, pageable);
        } else {
            result = questionService.getAnswered(pageable);
        }

        return ResponseEntity.ok(ApiResponseBuilder.successPaginated(result));
    }

    /**
     * Get all pending questions (for admin/scholar view).
     */
    @GetMapping("/pending")
    public ResponseEntity<ApiResponse<PaginatedResponse<QuestionResponse>>> getPending(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        Pageable pageable = PageRequest.of(page, size);
        return ResponseEntity.ok(ApiResponseBuilder.successPaginated(questionService.getPending(pageable)));
    }

    /**
     * Search questions by keyword, optionally filter by category or answered-only.
     */
    @GetMapping("/search")
    public ResponseEntity<ApiResponse<PaginatedResponse<QuestionResponse>>> search(
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) String category,
            @RequestParam(defaultValue = "false") boolean answeredOnly,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        Pageable pageable = PageRequest.of(page, size);
        return ResponseEntity.ok(ApiResponseBuilder.successPaginated(
                questionService.search(keyword, category, answeredOnly, pageable)));
    }

    /**
     * Answer a question (admin/scholar only).
     */
    @PatchMapping("/{id}/answer")
    public ResponseEntity<ApiResponse<QuestionResponse>> answer(
            @PathVariable Long id,
            @Valid @RequestBody AnswerQuestionRequest request
    ) {
        return ResponseEntity.ok(ApiResponseBuilder.success(questionService.answer(id, request)));
    }

    /**
     * Update a pending question (user can edit before it's answered).
     */
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<QuestionResponse>> update(
            @PathVariable Long id,
            @Valid @RequestBody UpdateQuestionRequest request
    ) {
        return ResponseEntity.ok(ApiResponseBuilder.success(questionService.update(id, request)));
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        questionService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
