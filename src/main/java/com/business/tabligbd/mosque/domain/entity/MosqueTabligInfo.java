package com.business.tabligbd.mosque.domain.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "mosque_tabligh_info")
@Getter
@Setter
public class MosqueTabligInfo {

    @Id
    @Column(name = "mosque_id")
    private Long mosqueId;

    @MapsId
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "mosque_id")
    private Mosque mosque;

    @Column(name = "five_kaj")
    private String fiveKaj;

    @Column(name = "max_man_stay")
    private String maxManStay;

    @Column(name = "is_building_concrete")
    private String isBuildingConcrete;

    @Column(name = "is_foreign_tablig_jatamat_can_stay")
    private String isForeignTabligJatamatCanStay;

    @Column(name = "language_translator")
    private String languageTranslator;

    @Column(name = "pie_room")
    private Integer pieRoom;

    @Column(name = "bath_room")
    private Integer bathRoom;

    @Column(name = "toilet_count")
    private Integer toiletCount;

    @Column(name = "high_commode_toilet")
    private String highCommodeToilet;

    @Column(name = "is_ac")
    private String isAc;

    @Column(name = "female_stay_houses")
    private String femaleStayHouses;

    @Column(name = "three_chilla_member")
    private Integer threeChillaMember;

    @Column(name = "one_chilla_member")
    private Integer oneChillaMember;

    @Column(name = "mosque_tablig_member")
    private String mosqueTabligMember;

    @Column(name = "status")
    private String status;

    @Column(name = "monthly_max_jamat_take_willingly")
    private String monthlyMaxJamatTakeWillingly;

    @Column(name = "help_by_tablig_member")
    private String helpByTabligMember;

    @Column(name = "ekram")
    private String ekram;

    @Column(name = "max_three_jamat_khuruj")
    private String maxThreeJamatKhuruj;

    @Column(name = "different_language_can_speak_female")
    private String differentLanguageCanSpeakFemale;
}
