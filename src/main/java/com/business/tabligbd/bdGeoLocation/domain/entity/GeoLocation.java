package com.business.tabligbd.bdGeoLocation.domain.entity;

import com.business.tabligbd.common.enums.GeoLocationType;
import com.business.tabligbd.mosque.domain.entity.BaseEntity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "geo_locations",
        indexes = {
                @Index(name = "idx_geo_type", columnList = "type"),
                @Index(name = "idx_geo_parent", columnList = "parent_id"),
                @Index(name = "idx_geo_path", columnList = "path")
        })
@Getter
@Setter
public class GeoLocation extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 32)
    private String code;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 40)
    private GeoLocationType type;

    @Column(name = "name_en", nullable = false, length = 255)
    private String nameEn;

    @Column(name = "name_bn", length = 255)
    private String nameBn;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "parent_id")
    private GeoLocation parent;

    @Column(length = 512)
    private String path;

    @Column(name = "sort_order")
    private Integer sortOrder = 0;
}

