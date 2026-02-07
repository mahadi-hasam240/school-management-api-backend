package com.business.tabligbd.takaja.mapper;

import com.business.tabligbd.takaja.domain.dto.request.TakajaCreateRequest;
import com.business.tabligbd.takaja.domain.dto.request.TakajaUpdateRequest;
import com.business.tabligbd.takaja.domain.dto.response.TakajaResponse;
import com.business.tabligbd.takaja.domain.entity.Takaja;

public final class TakajaMapper {
    private TakajaMapper() {}

    public static Takaja toEntity(TakajaCreateRequest req) {
        Takaja t = new Takaja();
        t.setTitle(req.title());
        t.setDescription(req.description());
        t.setType(req.type());
        t.setDate(req.date());
        return t;
    }

    public static void updateEntity(Takaja t, TakajaUpdateRequest req) {
        t.setTitle(req.title());
        t.setDescription(req.description());
        t.setType(req.type());
        t.setDate(req.date());
    }

    public static TakajaResponse toResponse(Takaja t) {
        return new TakajaResponse(
                t.getId(),
                t.getTitle(),
                t.getDescription(),
                t.getType(),
                t.getDate(),
                t.getCreatedAt(),
                t.getUpdatedAt()
        );
    }
}
