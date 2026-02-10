package com.business.tabligbd.jamatrokh.domain.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.time.LocalDateTime;

public record CreateJamatRokhRequest(
        @NotBlank(message = "Source mosque ID is required")
        String fromMasjidId,

        @NotBlank(message = "Source mosque name is required")
        String fromMasjidName,

        String fromHalka,

        String fromDistrict,

        @NotBlank(message = "Destination mosque ID is required")
        String toMasjidId,

        @NotBlank(message = "Destination mosque name is required")
        String toMasjidName,

        String toHalka,

        String toDistrict,

        @NotNull(message = "Number of people is required")
        @Positive(message = "Number of people must be positive")
        Integer numberOfPeople,

        @NotEmpty(message = "At least one person name is required")
        String[] peopleNames,

        @NotNull(message = "Request date is required")
        LocalDateTime requestDate,

        LocalDateTime departureDate,

        String porchaNumber,

        @NotBlank(message = "Requested by user ID is required")
        String requestedBy,

        String requestedByName,

        String notes
) {}
