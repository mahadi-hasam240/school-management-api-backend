package com.business.tabligbd.shop.domain.dto.request;

import jakarta.validation.constraints.Positive;

public record UpdateCartRequest(
        @Positive int quantity
) {}
