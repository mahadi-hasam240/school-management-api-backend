package com.business.tabligbd.auth.domain.request;

import jakarta.validation.constraints.*;

import java.util.Set;

public record AdminUserCreateRequest(
        @Email @NotBlank String email,
        @NotBlank @Size(min=8, max=72) String password,
        @NotBlank String firstName,
        @NotBlank String lastName,
        String mobileNo,
        String addressLine,
        Long geoLocationId,
        @NotNull Set<String> roleNames
) {}

