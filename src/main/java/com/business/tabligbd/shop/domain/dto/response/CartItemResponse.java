package com.business.tabligbd.shop.domain.dto.response;

import java.math.BigDecimal;

public record CartItemResponse(
        Long id,
        Long productId,
        String productName,
        String productImageUrl,
        BigDecimal productPrice,
        BigDecimal productEffectivePrice,
        Integer quantity,
        BigDecimal subtotal,
        Boolean productAvailable
) {}
