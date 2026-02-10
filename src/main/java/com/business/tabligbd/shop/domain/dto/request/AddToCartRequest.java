package com.business.tabligbd.shop.domain.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record AddToCartRequest(
        @NotBlank String userId,
        @NotNull Long productId,
        @Positive int quantity
) {}
