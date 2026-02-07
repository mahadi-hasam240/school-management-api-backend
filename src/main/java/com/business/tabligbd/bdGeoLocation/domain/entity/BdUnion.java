package com.business.tabligbd.bdGeoLocation.domain.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name="bd_unions")
@Getter
@Setter
public class BdUnion {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name="upazila_id", nullable = false)
    private BdUpazila upazila;

    @Column(unique = true, length = 20) private String code;
    @Column(name="name_en", nullable=false, length=150) private String nameEn;
    @Column(name="name_bn", nullable=false, length=150) private String nameBn;
}
