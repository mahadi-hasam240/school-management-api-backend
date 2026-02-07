package com.business.tabligbd.mosque.mapper;

import com.business.tabligbd.mosque.domain.dto.request.ContactPersonCreateRequest;
import com.business.tabligbd.mosque.domain.dto.request.ContactPersonUpdateRequest;
import com.business.tabligbd.mosque.domain.dto.response.ContactPersonResponse;
import com.business.tabligbd.mosque.domain.entity.Mosque;
import com.business.tabligbd.mosque.domain.entity.MosqueContactPerson;

public final class ContactPersonMapper {
    private ContactPersonMapper() {}

    public static MosqueContactPerson toEntity(Mosque mosque, ContactPersonCreateRequest req) {
        MosqueContactPerson cp = new MosqueContactPerson();
        cp.setMosque(mosque);
        cp.setName(req.name());
        cp.setPhone(req.phone());
        cp.setMaxPeriod(req.maxPeriod());
        return cp;
    }

    public static void applyUpdate(MosqueContactPerson cp, ContactPersonUpdateRequest req) {
        cp.setName(req.name());
        cp.setPhone(req.phone());
        cp.setMaxPeriod(req.maxPeriod());
    }

    public static ContactPersonResponse toResponse(MosqueContactPerson cp) {
        return new ContactPersonResponse(
                cp.getId(),
                cp.getMosque().getId(),
                cp.getName(),
                cp.getPhone(),
                cp.getMaxPeriod(),
                cp.getIsActive(),
                cp.getCreatedBy(),
                cp.getUpdatedBy(),
                cp.getCreatedAt(),
                cp.getUpdatedAt()
        );
    }
}

