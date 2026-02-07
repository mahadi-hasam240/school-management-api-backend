package com.business.tabligbd.mosque.domain.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record FacilityUpdateRequest(
        @NotBlank @Size(max = 120) String facility
) {
}
