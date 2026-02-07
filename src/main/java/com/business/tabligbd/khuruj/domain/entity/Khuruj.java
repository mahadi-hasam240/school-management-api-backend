package com.business.tabligbd.khuruj.domain.entity;

import com.business.tabligbd.khuruj.domain.enums.KhurujType;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "khuruj",
        indexes = {
                @Index(name = "idx_khuruj_created_at", columnList = "created_at"),
                @Index(name = "idx_khuruj_date", columnList = "date"),
                @Index(name = "idx_khuruj_type", columnList = "type"),
                @Index(name = "idx_khuruj_district", columnList = "district"),
                @Index(name = "idx_khuruj_halka", columnList = "halka"),
                @Index(name = "idx_khuruj_mosjid_id", columnList = "mosjid_id"),
                @Index(name = "idx_khuruj_created_by", columnList = "created_by"),
                @Index(name = "idx_khuruj_type_date", columnList = "type, date"),
                @Index(name = "idx_khuruj_district_date", columnList = "district, date"),
                @Index(name = "idx_khuruj_halka_date", columnList = "halka, date"),
                @Index(name = "idx_khuruj_type_district_date", columnList = "type, district, date"),
                @Index(name = "idx_khuruj_type_halka_date", columnList = "type, halka, date")
        })
@Getter
@Setter
public class Khuruj extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 50)
    private KhurujType type;

    @Column(name = "created_by", nullable = false)
    private String createdBy;

    @Column(nullable = false)
    private LocalDateTime date;

    @Column(nullable = false, length = 100)
    private String district;

    @Column(nullable = false)
    private String halka;

    @Column(nullable = false)
    private Integer member;

    @Column(name = "mosjid_id", nullable = false)
    private String mosjidId;
}
