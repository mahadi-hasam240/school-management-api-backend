package com.business.tabligbd.shop.mapper;

import com.business.tabligbd.shop.domain.dto.response.OrderItemResponse;
import com.business.tabligbd.shop.domain.dto.response.OrderResponse;
import com.business.tabligbd.shop.domain.entity.Order;
import com.business.tabligbd.shop.domain.entity.OrderItem;
import com.business.tabligbd.shop.domain.enums.OrderStatus;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public final class OrderMapper {

    private OrderMapper() {}

    public static OrderResponse toResponse(Order order) {
        List<OrderItemResponse> itemResponses = order.getItems() != null
                ? order.getItems().stream()
                    .map(OrderMapper::toItemResponse)
                    .collect(Collectors.toList())
                : Collections.emptyList();

        String statusBangla = getStatusBangla(order.getStatus());

        return new OrderResponse(
                order.getId(),
                order.getUserId(),
                order.getUserName(),
                order.getUserPhone(),
                order.getShippingAddress(),
                order.getTotalAmount(),
                order.getStatus(),
                statusBangla,
                order.getPaymentMethod(),
                order.getNotes(),
                itemResponses,
                order.getCreatedAt(),
                order.getUpdatedAt()
        );
    }

    public static OrderItemResponse toItemResponse(OrderItem item) {
        return new OrderItemResponse(
                item.getId(),
                item.getProductId(),
                item.getProductName(),
                item.getProductPrice(),
                item.getQuantity(),
                item.getSubtotal()
        );
    }

    private static String getStatusBangla(String status) {
        if (status == null) return null;
        try {
            return OrderStatus.valueOf(status).getBanglaName();
        } catch (IllegalArgumentException e) {
            return status;
        }
    }
}
