package com.business.tabligbd.mosque.mapper;

import com.business.tabligbd.mosque.domain.dto.request.FacilityCreateRequest;
import com.business.tabligbd.mosque.domain.dto.request.FacilityUpdateRequest;
import com.business.tabligbd.mosque.domain.dto.response.FacilityResponse;
import com.business.tabligbd.mosque.domain.entity.Mosque;
import com.business.tabligbd.mosque.domain.entity.MosqueFacility;

public final class FacilityMapper {
    private FacilityMapper() {}

    public static MosqueFacility toEntity(Mosque mosque, FacilityCreateRequest req) {
        MosqueFacility f = new MosqueFacility();
        f.setMosque(mosque);
        f.setFacility(req.facilityName());
        return f;
    }

    public static void applyUpdate(MosqueFacility entity, FacilityUpdateRequest req) {
        entity.setFacility(req.facility());
    }

    public static FacilityResponse toResponse(MosqueFacility entity) {
        return new FacilityResponse(
                entity.getId(),
                entity.getMosque().getId(),
                entity.getFacility()
        );
    }
}

