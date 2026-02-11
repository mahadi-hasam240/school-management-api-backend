package com.business.tabligbd.auth.domain.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record AppRegisterRequest(
        @Email @NotBlank String email,
        @NotBlank @Size(min=8, max=72) String password,
        @NotBlank String firstName,
        @NotBlank String lastName,
        String mobileNo,
        String addressLine,
        Long geoLocationId
) {}

