package com.business.tabligbd.bdGeoLocation.domain.response;

import com.business.tabligbd.bdGeoLocation.domain.entity.GeoLocation;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class GeoLocationResponse {
    private String code;
    private String type;
    private String nameEn;
    private String nameBn;
    private String parentCode;

    public static GeoLocationResponse from(GeoLocation g) {
        return new GeoLocationResponse(
                g.getCode(),
                g.getType().name(),
                g.getNameEn(),
                g.getNameBn(),
                g.getParent() != null ? g.getParent().getCode() : null
        );
    }
}

