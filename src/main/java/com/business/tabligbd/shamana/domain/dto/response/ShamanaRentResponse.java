package com.business.tabligbd.shamana.domain.dto.response;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

public record ShamanaRentResponse(
        Long id,
        String userId,
        String userName,
        String userPhone,
        String address,
        String notes,
        Long shamanaId,
        String shamanaName,
        BigDecimal rentalPrice,
        Integer rentalDays,
        LocalDate startDate,
        LocalDate endDate,
        String status,
        String statusBangla,
        String rejectionReason,
        LocalDateTime createdAt,
        LocalDateTime approvedAt,
        LocalDateTime updatedAt
) {}
