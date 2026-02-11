package com.business.tabligbd.auth.domain.response;

public record AuthResponse(
        String accessToken,
        long expiresInSeconds,
        String refreshToken,
        String tokenType
) {}
