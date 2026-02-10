package com.business.tabligbd.shamana.domain.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Entity
@Table(name = "shamanas",
        indexes = {
                @Index(name = "idx_shamanas_name", columnList = "name"),
                @Index(name = "idx_shamanas_is_available", columnList = "is_available"),
                @Index(name = "idx_shamanas_is_active", columnList = "is_active"),
                @Index(name = "idx_shamanas_rental_price", columnList = "rental_price")
        })
@Getter
@Setter
public class Shamana extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 255)
    private String name;

    @Column(nullable = false, columnDefinition = "text")
    private String description;

    @Column(name = "rental_price", nullable = false, precision = 12, scale = 2)
    private BigDecimal rentalPrice;

    @Column(name = "rental_days", nullable = false)
    private Integer rentalDays = 40;

    @Column(name = "is_available", nullable = false)
    private Boolean isAvailable = true;

    @Column(name = "image_url", length = 500)
    private String imageUrl;
}
