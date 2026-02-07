package com.business.tabligbd.khuruj.mapper;

import com.business.tabligbd.khuruj.domain.dto.request.CreateKhurujRequest;
import com.business.tabligbd.khuruj.domain.dto.request.UpdateKhurujRequest;
import com.business.tabligbd.khuruj.domain.dto.response.KhurujResponse;
import com.business.tabligbd.khuruj.domain.entity.Khuruj;
import com.business.tabligbd.khuruj.domain.enums.KhurujType;

public final class KhurujMapper {
    private KhurujMapper() {}

    public static Khuruj toEntity(CreateKhurujRequest req) {
        Khuruj khuruj = new Khuruj();
        khuruj.setType(KhurujType.fromValue(req.type()));
        khuruj.setCreatedBy(req.createdBy());
        khuruj.setDate(req.date());
        khuruj.setDistrict(req.district());
        khuruj.setHalka(req.halka());
        khuruj.setMember(req.member());
        khuruj.setMosjidId(req.mosjidId());
        return khuruj;
    }

    public static void updateEntity(Khuruj khuruj, UpdateKhurujRequest req) {
        if (req.type() != null && !req.type().isEmpty()) {
            khuruj.setType(KhurujType.fromValue(req.type()));
        }
        if (req.date() != null) {
            khuruj.setDate(req.date());
        }
        if (req.district() != null && !req.district().isEmpty()) {
            khuruj.setDistrict(req.district());
        }
        if (req.halka() != null && !req.halka().isEmpty()) {
            khuruj.setHalka(req.halka());
        }
        if (req.member() != null) {
            khuruj.setMember(req.member());
        }
        if (req.mosjidId() != null && !req.mosjidId().isEmpty()) {
            khuruj.setMosjidId(req.mosjidId());
        }
    }

    public static KhurujResponse toResponse(Khuruj khuruj) {
        return new KhurujResponse(
                khuruj.getId(),
                khuruj.getType().getValue(),
                khuruj.getType().getDisplayTitleWithDistrict(khuruj.getDistrict()),
                khuruj.getCreatedBy(),
                khuruj.getDate(),
                khuruj.getDistrict(),
                khuruj.getHalka(),
                khuruj.getMember(),
                khuruj.getMosjidId(),
                khuruj.getCreatedAt(),
                khuruj.getUpdatedAt()
        );
    }
}
