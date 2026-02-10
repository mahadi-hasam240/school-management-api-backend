package com.business.tabligbd.question.repository;

import com.business.tabligbd.question.domain.entity.Question;
import com.business.tabligbd.question.domain.enums.QuestionCategory;
import com.business.tabligbd.question.domain.enums.QuestionStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface QuestionRepository extends JpaRepository<Question, Long> {

    // All questions ordered by creation date
    Page<Question> findByOrderByCreatedAtDesc(Pageable pageable);

    // All answered questions ordered by answered date
    Page<Question> findByStatusOrderByAnsweredAtDesc(QuestionStatus status, Pageable pageable);

    // Answered questions by category
    Page<Question> findByStatusAndCategoryOrderByAnsweredAtDesc(
            QuestionStatus status, QuestionCategory category, Pageable pageable);

    // Questions by user
    Page<Question> findByUserIdOrderByCreatedAtDesc(String userId, Pageable pageable);

    // Questions by user and status
    Page<Question> findByUserIdAndStatusOrderByCreatedAtDesc(
            String userId, QuestionStatus status, Pageable pageable);

    // Questions by category
    Page<Question> findByCategoryOrderByCreatedAtDesc(QuestionCategory category, Pageable pageable);

    // Questions by status
    Page<Question> findByStatusOrderByCreatedAtDesc(QuestionStatus status, Pageable pageable);

    // Search in question text, answer text, user name
    @Query("SELECT q FROM Question q WHERE " +
           "LOWER(q.questionText) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
           "LOWER(q.answerText) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
           "LOWER(q.userName) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
           "LOWER(q.answeredBy) LIKE LOWER(CONCAT('%', :keyword, '%')) " +
           "ORDER BY q.createdAt DESC")
    Page<Question> searchQuestions(@Param("keyword") String keyword, Pageable pageable);

    // Search answered questions only
    @Query("SELECT q FROM Question q WHERE " +
           "q.status = 'ANSWERED' AND (" +
           "LOWER(q.questionText) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
           "LOWER(q.answerText) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
           "LOWER(q.userName) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
           "LOWER(q.answeredBy) LIKE LOWER(CONCAT('%', :keyword, '%'))) " +
           "ORDER BY q.answeredAt DESC")
    Page<Question> searchAnsweredQuestions(@Param("keyword") String keyword, Pageable pageable);

    // Search by category
    @Query("SELECT q FROM Question q WHERE " +
           "q.category = :category AND (" +
           "LOWER(q.questionText) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
           "LOWER(q.answerText) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
           "LOWER(q.userName) LIKE LOWER(CONCAT('%', :keyword, '%'))) " +
           "ORDER BY q.createdAt DESC")
    Page<Question> searchByCategory(
            @Param("keyword") String keyword,
            @Param("category") QuestionCategory category,
            Pageable pageable);
}
