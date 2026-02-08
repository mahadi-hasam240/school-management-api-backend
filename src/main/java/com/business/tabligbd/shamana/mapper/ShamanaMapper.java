package com.business.tabligbd.shamana.mapper;

import com.business.tabligbd.shamana.domain.dto.request.ShamanaCreateRequest;
import com.business.tabligbd.shamana.domain.dto.request.ShamanaUpdateRequest;
import com.business.tabligbd.shamana.domain.dto.response.ShamanaResponse;
import com.business.tabligbd.shamana.domain.entity.Shamana;

public final class ShamanaMapper {

    private ShamanaMapper() {}

    public static Shamana toEntity(ShamanaCreateRequest req) {
        Shamana s = new Shamana();
        s.setName(req.name());
        s.setDescription(req.description());
        s.setRentalPrice(req.rentalPrice());
        s.setRentalDays(40);
        s.setIsAvailable(true);
        s.setImageUrl(req.imageUrl());
        return s;
    }

    public static void updateEntity(Shamana s, ShamanaUpdateRequest req) {
        s.setName(req.name());
        s.setDescription(req.description());
        s.setRentalPrice(req.rentalPrice());
        if (req.isAvailable() != null) {
            s.setIsAvailable(req.isAvailable());
        }
        s.setImageUrl(req.imageUrl());
    }

    public static ShamanaResponse toResponse(Shamana s) {
        return new ShamanaResponse(
                s.getId(),
                s.getName(),
                s.getDescription(),
                s.getRentalPrice(),
                s.getRentalDays(),
                s.getIsAvailable(),
                s.getImageUrl(),
                s.getCreatedAt(),
                s.getUpdatedAt()
        );
    }
}
