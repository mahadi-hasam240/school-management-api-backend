package com.business.tabligbd.shamana.domain.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "shamana_requests",
        indexes = {
                @Index(name = "idx_shamana_requests_user_id", columnList = "user_id"),
                @Index(name = "idx_shamana_requests_shamana_id", columnList = "shamana_id"),
                @Index(name = "idx_shamana_requests_status", columnList = "status"),
                @Index(name = "idx_shamana_requests_start_date", columnList = "start_date"),
                @Index(name = "idx_shamana_requests_created_at", columnList = "created_at"),
                @Index(name = "idx_shamana_requests_user_status", columnList = "user_id, status")
        })
@Getter
@Setter
public class ShamanaRequest {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "user_id", nullable = false, length = 100)
    private String userId;

    @Column(name = "user_name", nullable = false, length = 200)
    private String userName;

    @Column(name = "user_phone", nullable = false, length = 40)
    private String userPhone;

    @Column(nullable = false, columnDefinition = "text")
    private String address;

    @Column(columnDefinition = "text")
    private String notes;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "shamana_id", nullable = false)
    private Shamana shamana;

    @Column(name = "shamana_name", nullable = false, length = 255)
    private String shamanaName;

    @Column(name = "rental_price", nullable = false, precision = 12, scale = 2)
    private BigDecimal rentalPrice;

    @Column(name = "rental_days", nullable = false)
    private Integer rentalDays = 40;

    @Column(name = "start_date", nullable = false)
    private LocalDate startDate;

    @Column(name = "end_date", nullable = false)
    private LocalDate endDate;

    @Column(nullable = false, length = 30)
    private String status = "PENDING";

    @Column(name = "rejection_reason", columnDefinition = "text")
    private String rejectionReason;

    @Column(name = "is_active", nullable = false)
    private Boolean isActive = true;

    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "approved_at")
    private LocalDateTime approvedAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @PrePersist
    public void prePersist() {
        LocalDateTime now = LocalDateTime.now();
        this.createdAt = now;
        this.updatedAt = now;
    }

    @PreUpdate
    public void preUpdate() {
        this.updatedAt = LocalDateTime.now();
    }
}
