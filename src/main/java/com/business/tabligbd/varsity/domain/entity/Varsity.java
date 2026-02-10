package com.business.tabligbd.varsity.domain.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "varsities",
        indexes = {
                @Index(name = "idx_varsities_name", columnList = "name"),
                @Index(name = "idx_varsities_district_id", columnList = "district_id")
        })
@Getter
@Setter
public class Varsity extends BaseEntity {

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

    @OneToMany(mappedBy = "varsity", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<VarsityContactPerson> contactPersons = new ArrayList<>();

    public void addContactPerson(VarsityContactPerson cp) {
        contactPersons.add(cp);
        cp.setVarsity(this);
    }

    public void clearContactPersons() {
        contactPersons.clear();
    }
}
