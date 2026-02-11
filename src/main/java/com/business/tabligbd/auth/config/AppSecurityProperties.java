package com.business.tabligbd.auth.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "app.security")
public record AppSecurityProperties(
        String jwtSecret,
        String issuer,
        long accessTtlSeconds,
        long refreshTtlSeconds
) {}

