package com.business.tabligbd.question.domain.entity;

import com.business.tabligbd.question.domain.enums.QuestionCategory;
import com.business.tabligbd.question.domain.enums.QuestionStatus;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "questions",
        indexes = {
                @Index(name = "idx_questions_created_at", columnList = "created_at"),
                @Index(name = "idx_questions_answered_at", columnList = "answered_at"),
                @Index(name = "idx_questions_user_id", columnList = "user_id"),
                @Index(name = "idx_questions_status", columnList = "status"),
                @Index(name = "idx_questions_category", columnList = "category"),
                @Index(name = "idx_questions_status_created_at", columnList = "status, created_at"),
                @Index(name = "idx_questions_status_category", columnList = "status, category"),
                @Index(name = "idx_questions_category_answered_at", columnList = "category, answered_at"),
                @Index(name = "idx_questions_user_id_status", columnList = "user_id, status")
        })
@Getter
@Setter
public class Question extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "user_id", nullable = false)
    private String userId;

    @Column(name = "user_name", nullable = false)
    private String userName;

    @Column(name = "question_text", nullable = false, columnDefinition = "TEXT")
    private String questionText;

    @Column(name = "answer_text", columnDefinition = "TEXT")
    private String answerText;

    @Column(name = "answered_by")
    private String answeredBy;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 50)
    private QuestionStatus status = QuestionStatus.PENDING;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 50)
    private QuestionCategory category = QuestionCategory.GENERAL;

    @Column(name = "answered_at")
    private LocalDateTime answeredAt;
}
