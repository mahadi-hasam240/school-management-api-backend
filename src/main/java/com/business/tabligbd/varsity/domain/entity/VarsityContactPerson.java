package com.business.tabligbd.varsity.domain.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "varsity_contact_persons",
        indexes = {
                @Index(name = "idx_varsity_contact_persons_varsity_id", columnList = "varsity_id")
        })
@Getter
@Setter
public class VarsityContactPerson {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "varsity_id", nullable = false)
    private Varsity varsity;

    @Column(nullable = false, length = 180)
    private String name;

    @Column(nullable = false, length = 40)
    private String phone;

    @Column(length = 100)
    private String email;

    @Column(length = 200)
    private String designation;
}
