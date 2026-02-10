package com.business.tabligbd.shamana.domain.dto.request;

import jakarta.validation.constraints.NotBlank;

public record RejectRequest(
        @NotBlank String rejectionReason
) {}
