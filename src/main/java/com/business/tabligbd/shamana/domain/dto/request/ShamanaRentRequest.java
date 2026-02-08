package com.business.tabligbd.shamana.domain.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

public record ShamanaRentRequest(
        @NotBlank String userId,
        @NotBlank @Size(max = 200) String userName,
        @NotBlank @Size(min = 11, max = 40) String userPhone,
        @NotBlank @Size(min = 10) String address,
        String notes,
        @NotNull Long shamanaId,
        @NotNull LocalDate startDate
) {}
