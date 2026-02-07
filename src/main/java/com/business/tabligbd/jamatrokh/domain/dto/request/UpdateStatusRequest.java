package com.business.tabligbd.jamatrokh.domain.dto.request;

import jakarta.validation.constraints.NotBlank;

public record UpdateStatusRequest(
        @NotBlank(message = "Status is required")
        String status,

        String porchaNumber
) {}
