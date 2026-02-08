package com.business.tabligbd.madrasha.domain.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "madrashas",
        indexes = {
                @Index(name = "idx_madrashas_name", columnList = "name"),
                @Index(name = "idx_madrashas_district_id", columnList = "district_id")
        })
@Getter
@Setter
public class Madrasha extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 255)
    private String name;

    @Column(length = 120)
    private String location;

    @Column(nullable = false, columnDefinition = "text")
    private String address;

    @Column(name = "tablig_member_count")
    private Integer tabligMemberCount;

    @Column(name = "district_id", length = 50)
    private String districtId;

    @OneToMany(mappedBy = "madrasha", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<MadrashaContactPerson> contactPersons = new ArrayList<>();

    public void addContactPerson(MadrashaContactPerson cp) {
        contactPersons.add(cp);
        cp.setMadrasha(this);
    }

    public void clearContactPersons() {
        contactPersons.clear();
    }
}
