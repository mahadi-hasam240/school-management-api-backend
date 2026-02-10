package com.business.tabligbd.jamatrokh.mapper;

import com.business.tabligbd.jamatrokh.domain.dto.request.CreateJamatRokhRequest;
import com.business.tabligbd.jamatrokh.domain.dto.request.UpdateJamatRokhRequest;
import com.business.tabligbd.jamatrokh.domain.dto.response.JamatRokhResponse;
import com.business.tabligbd.jamatrokh.domain.entity.JamatRokh;
import com.business.tabligbd.jamatrokh.domain.enums.JamatRokhStatus;

public final class JamatRokhMapper {
    private JamatRokhMapper() {}

    public static JamatRokh toEntity(CreateJamatRokhRequest req) {
        JamatRokh jamatRokh = new JamatRokh();
        jamatRokh.setFromMasjidId(req.fromMasjidId());
        jamatRokh.setFromMasjidName(req.fromMasjidName());
        jamatRokh.setFromHalka(req.fromHalka());
        jamatRokh.setFromDistrict(req.fromDistrict());
        jamatRokh.setToMasjidId(req.toMasjidId());
        jamatRokh.setToMasjidName(req.toMasjidName());
        jamatRokh.setToHalka(req.toHalka());
        jamatRokh.setToDistrict(req.toDistrict());
        jamatRokh.setNumberOfPeople(req.numberOfPeople());
        jamatRokh.setPeopleNames(req.peopleNames());
        jamatRokh.setRequestDate(req.requestDate());
        jamatRokh.setDepartureDate(req.departureDate());
        jamatRokh.setStatus(JamatRokhStatus.PENDING);
        jamatRokh.setPorchaNumber(req.porchaNumber());
        jamatRokh.setRequestedBy(req.requestedBy());
        jamatRokh.setRequestedByName(req.requestedByName());
        jamatRokh.setNotes(req.notes());
        return jamatRokh;
    }

    public static void updateEntity(JamatRokh jamatRokh, UpdateJamatRokhRequest req) {
        if (req.fromMasjidId() != null) {
            jamatRokh.setFromMasjidId(req.fromMasjidId());
        }
        if (req.fromMasjidName() != null) {
            jamatRokh.setFromMasjidName(req.fromMasjidName());
        }
        if (req.fromHalka() != null) {
            jamatRokh.setFromHalka(req.fromHalka());
        }
        if (req.fromDistrict() != null) {
            jamatRokh.setFromDistrict(req.fromDistrict());
        }
        if (req.toMasjidId() != null) {
            jamatRokh.setToMasjidId(req.toMasjidId());
        }
        if (req.toMasjidName() != null) {
            jamatRokh.setToMasjidName(req.toMasjidName());
        }
        if (req.toHalka() != null) {
            jamatRokh.setToHalka(req.toHalka());
        }
        if (req.toDistrict() != null) {
            jamatRokh.setToDistrict(req.toDistrict());
        }
        if (req.numberOfPeople() != null) {
            jamatRokh.setNumberOfPeople(req.numberOfPeople());
        }
        if (req.peopleNames() != null) {
            jamatRokh.setPeopleNames(req.peopleNames());
        }
        if (req.requestDate() != null) {
            jamatRokh.setRequestDate(req.requestDate());
        }
        if (req.departureDate() != null) {
            jamatRokh.setDepartureDate(req.departureDate());
        }
        if (req.status() != null && !req.status().isEmpty()) {
            jamatRokh.setStatus(JamatRokhStatus.fromValue(req.status()));
        }
        if (req.porchaNumber() != null) {
            jamatRokh.setPorchaNumber(req.porchaNumber());
        }
        if (req.notes() != null) {
            jamatRokh.setNotes(req.notes());
        }
    }

    public static JamatRokhResponse toResponse(JamatRokh jamatRokh) {
        return new JamatRokhResponse(
                jamatRokh.getId(),
                jamatRokh.getFromMasjidId(),
                jamatRokh.getFromMasjidName(),
                jamatRokh.getFromHalka(),
                jamatRokh.getFromDistrict(),
                jamatRokh.getToMasjidId(),
                jamatRokh.getToMasjidName(),
                jamatRokh.getToHalka(),
                jamatRokh.getToDistrict(),
                jamatRokh.getNumberOfPeople(),
                jamatRokh.getPeopleNames(),
                jamatRokh.getRequestDate(),
                jamatRokh.getDepartureDate(),
                jamatRokh.getStatus().getValue(),
                jamatRokh.getPorchaNumber(),
                jamatRokh.getRequestedBy(),
                jamatRokh.getRequestedByName(),
                jamatRokh.getNotes(),
                jamatRokh.getCreatedAt(),
                jamatRokh.getUpdatedAt()
        );
    }
}
