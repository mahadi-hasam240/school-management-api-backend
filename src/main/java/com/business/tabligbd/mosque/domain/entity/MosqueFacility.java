package com.business.tabligbd.mosque.domain.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "mosque_facilities", indexes = {
        @Index(name = "idx_facilities_mosque_id", columnList = "mosque_id")
})
@Getter
@Setter
public class MosqueFacility {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "mosque_id", nullable = false)
    private Mosque mosque;

    @Column(nullable = false, length = 120)
    private String facility;
}
