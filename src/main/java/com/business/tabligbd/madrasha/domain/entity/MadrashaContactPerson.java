package com.business.tabligbd.madrasha.domain.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "madrasha_contact_persons",
        indexes = {
                @Index(name = "idx_madrasha_contact_persons_madrasha_id", columnList = "madrasha_id")
        })
@Getter
@Setter
public class MadrashaContactPerson {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "madrasha_id", nullable = false)
    private Madrasha madrasha;

    @Column(nullable = false, length = 180)
    private String name;

    @Column(nullable = false, length = 40)
    private String phone;

    @Column(length = 100)
    private String email;

    @Column(length = 200)
    private String designation;
}
