package com.business.tabligbd.bdGeoLocation.domain.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name="bd_districts")
@Getter
@Setter
public class BdDistrict {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name="division_id", nullable = false)
    private BdDivision division;

    @Column(unique = true, length = 20)
    private String code;

    @Column(name="name_en", nullable = false, length = 120)
    private String nameEn;

    @Column(name="name_bn", nullable = false, length = 120)
    private String nameBn;
}

