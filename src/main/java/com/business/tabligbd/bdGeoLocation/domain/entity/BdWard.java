package com.business.tabligbd.bdGeoLocation.domain.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name="bd_wards")
@Getter
@Setter
public class BdWard {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name="union_id")
    private BdUnion union;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name="city_corporation_id")
    private BdCityCorporation cityCorporation;

    @Column(name="ward_no")
    private Integer wardNo;

    @Column(name="name_en", length=180)
    private String nameEn;

    @Column(name="name_bn", length=180)
    private String nameBn;
}

