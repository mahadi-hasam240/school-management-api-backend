package com.business.tabligbd.mosque.domain.dto.response;

import java.math.BigDecimal;

public record MosqueResponse(
        Long id,
        String name,
        String address,
        String city,
        String district,
        String halka,
        String description,
        String imam,
        String phoneNumber,
        BigDecimal latitude,
        BigDecimal longitude
) {}
