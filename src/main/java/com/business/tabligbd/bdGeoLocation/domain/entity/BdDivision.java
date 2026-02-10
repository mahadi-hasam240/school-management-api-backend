package com.business.tabligbd.bdGeoLocation.domain.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "bd_divisions")
@Getter
@Setter
public class BdDivision {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, length = 20)
    private String code;

    @Column(name="name_en", nullable = false, length = 120)
    private String nameEn;

    @Column(name="name_bn", nullable = false, length = 120)
    private String nameBn;
}

