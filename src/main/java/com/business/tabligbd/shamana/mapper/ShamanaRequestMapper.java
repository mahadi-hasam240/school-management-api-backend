package com.business.tabligbd.shamana.mapper;

import com.business.tabligbd.shamana.domain.dto.response.ShamanaRentResponse;
import com.business.tabligbd.shamana.domain.entity.ShamanaRequest;
import com.business.tabligbd.shamana.domain.enums.ShamanaRequestStatus;

public final class ShamanaRequestMapper {

    private ShamanaRequestMapper() {}

    public static ShamanaRentResponse toResponse(ShamanaRequest r) {
        String statusBangla = getStatusBangla(r.getStatus());

        return new ShamanaRentResponse(
                r.getId(),
                r.getUserId(),
                r.getUserName(),
                r.getUserPhone(),
                r.getAddress(),
                r.getNotes(),
                r.getShamana() != null ? r.getShamana().getId() : null,
                r.getShamanaName(),
                r.getRentalPrice(),
                r.getRentalDays(),
                r.getStartDate(),
                r.getEndDate(),
                r.getStatus(),
                statusBangla,
                r.getRejectionReason(),
                r.getCreatedAt(),
                r.getApprovedAt(),
                r.getUpdatedAt()
        );
    }

    private static String getStatusBangla(String status) {
        if (status == null) return null;
        try {
            return ShamanaRequestStatus.valueOf(status).getBanglaName();
        } catch (IllegalArgumentException e) {
            return status;
        }
    }
}
