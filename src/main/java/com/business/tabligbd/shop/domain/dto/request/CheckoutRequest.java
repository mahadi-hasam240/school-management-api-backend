package com.business.tabligbd.shop.domain.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CheckoutRequest(
        @NotBlank String userId,
        @NotBlank @Size(max = 200) String userName,
        @NotBlank @Size(max = 40) String userPhone,
        @NotBlank String shippingAddress,
        String notes
) {}
