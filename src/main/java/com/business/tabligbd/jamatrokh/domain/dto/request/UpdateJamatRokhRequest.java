package com.business.tabligbd.jamatrokh.domain.dto.request;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Positive;

import java.time.LocalDateTime;

public record UpdateJamatRokhRequest(
        String fromMasjidId,

        String fromMasjidName,

        String fromHalka,

        String fromDistrict,

        String toMasjidId,

        String toMasjidName,

        String toHalka,

        String toDistrict,

        @Positive(message = "Number of people must be positive")
        Integer numberOfPeople,

        @NotEmpty(message = "At least one person name is required")
        String[] peopleNames,

        LocalDateTime requestDate,

        LocalDateTime departureDate,

        String status,

        String porchaNumber,

        String notes
) {}
