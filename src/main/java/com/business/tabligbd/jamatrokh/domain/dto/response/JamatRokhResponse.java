package com.business.tabligbd.jamatrokh.domain.dto.response;

import java.time.LocalDateTime;

public record JamatRokhResponse(
        Long id,
        String fromMasjidId,
        String fromMasjidName,
        String fromHalka,
        String fromDistrict,
        String toMasjidId,
        String toMasjidName,
        String toHalka,
        String toDistrict,
        Integer numberOfPeople,
        String[] peopleNames,
        LocalDateTime requestDate,
        LocalDateTime departureDate,
        String status,
        String porchaNumber,
        String requestedBy,
        String requestedByName,
        String notes,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {}
