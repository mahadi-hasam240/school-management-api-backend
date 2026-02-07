package com.business.tabligbd.mosque.domain.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(
        name = "mosque_contact_persons",
        indexes = @Index(name = "idx_contact_mosque_id", columnList = "mosque_id")
)
@Getter
@Setter
public class MosqueContactPerson extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "mosque_id", nullable = false)
    private Mosque mosque;

    @Column(nullable = false, length = 180)
    private String name;

    @Column(nullable = false, length = 40)
    private String phone;

    @Column(name = "max_period", length = 120)
    private String maxPeriod;
}
