package com.business.tabligbd.shop.mapper;

import com.business.tabligbd.shop.domain.dto.response.CartItemResponse;
import com.business.tabligbd.shop.domain.dto.response.CartResponse;
import com.business.tabligbd.shop.domain.entity.CartItem;

import java.math.BigDecimal;
import java.util.List;

public final class CartMapper {

    private CartMapper() {}

    public static CartItemResponse toResponse(CartItem item) {
        BigDecimal effectivePrice = item.getProduct().getEffectivePrice();
        BigDecimal subtotal = effectivePrice.multiply(BigDecimal.valueOf(item.getQuantity()));

        return new CartItemResponse(
                item.getId(),
                item.getProduct().getId(),
                item.getProduct().getName(),
                item.getProduct().getImageUrl(),
                item.getProduct().getPrice(),
                effectivePrice,
                item.getQuantity(),
                subtotal,
                item.getProduct().getIsAvailable()
        );
    }

    public static CartResponse toCartResponse(String userId, List<CartItem> items) {
        List<CartItemResponse> itemResponses = items.stream()
                .map(CartMapper::toResponse)
                .toList();

        int totalItems = items.stream()
                .mapToInt(CartItem::getQuantity)
                .sum();

        BigDecimal totalAmount = itemResponses.stream()
                .map(CartItemResponse::subtotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        return new CartResponse(userId, itemResponses, totalItems, totalAmount);
    }
}
