package com.business.tabligbd.bdGeoLocation.domain.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name="bd_city_corporations")
@Getter
@Setter
public class BdCityCorporation {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name="district_id", nullable = false)
    private BdDistrict district;

    @Column(unique = true, length = 20) private String code;
    @Column(name="name_en", nullable=false, length=180) private String nameEn;
    @Column(name="name_bn", nullable=false, length=180) private String nameBn;
}
