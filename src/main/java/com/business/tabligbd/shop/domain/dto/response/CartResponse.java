package com.business.tabligbd.shop.domain.dto.response;

import java.math.BigDecimal;
import java.util.List;

public record CartResponse(
        String userId,
        List<CartItemResponse> items,
        int totalItems,
        BigDecimal totalAmount
) {}
