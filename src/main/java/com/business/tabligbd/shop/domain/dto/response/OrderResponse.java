package com.business.tabligbd.shop.domain.dto.response;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public record OrderResponse(
        Long id,
        String userId,
        String userName,
        String userPhone,
        String shippingAddress,
        BigDecimal totalAmount,
        String status,
        String statusBangla,
        String paymentMethod,
        String notes,
        List<OrderItemResponse> items,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {}
