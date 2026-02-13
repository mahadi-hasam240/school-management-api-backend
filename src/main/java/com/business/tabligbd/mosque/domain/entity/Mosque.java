package com.business.tabligbd.mosque.domain.entity;

import com.business.tabligbd.bdGeoLocation.domain.entity.GeoLocation;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.Fetch;
import org.hibernate.annotations.FetchMode;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "mosques",
        indexes = {
                @Index(name = "idx_mosques_name", columnList = "name"),
                @Index(name = "idx_mosques_district_city", columnList = "district,city")
        })
@Getter
@Setter
public class Mosque extends BaseEntity{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 255)
    private String name;

    @Column(nullable = false, columnDefinition = "text")
    private String address;

    @Column(length = 120)
    private String city;

    @Column(length = 120)
    private String district;

    @Column(length = 120)
    private String halka;

    @Column(columnDefinition = "text")
    private String description;

    @Column(length = 180)
    private String imam;

    @Column(name = "phone_number", length = 40)
    private String phoneNumber;

    @Column(precision = 10, scale = 7)
    private BigDecimal latitude;

    @Column(precision = 10, scale = 7)
    private BigDecimal longitude;

    @OneToOne(mappedBy = "mosque", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private MosquePrayerTimes prayerTimes;

    @OneToOne(mappedBy = "mosque", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private MosqueTabligInfo tabligInfo;

    @OneToMany(mappedBy = "mosque", cascade = CascadeType.ALL, orphanRemoval = true)
    @Fetch(FetchMode.SUBSELECT)
    private List<MosqueContactPerson> contactPersons = new ArrayList<>();

    @OneToMany(mappedBy = "mosque", cascade = CascadeType.ALL, orphanRemoval = true)
    @Fetch(FetchMode.SUBSELECT)
    private List<MosqueFacility> facilities = new ArrayList<>();

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "geo_location_id")
    private GeoLocation geoLocation;

    // ----- convenience setters to keep both sides in sync -----
    public void setPrayerTimes(MosquePrayerTimes pt) {
        this.prayerTimes = pt;
        if (pt != null) pt.setMosque(this);
    }

    public void setTabligInfo(MosqueTabligInfo ti) {
        this.tabligInfo = ti;
        if (ti != null) ti.setMosque(this);
    }

    public void addContactPerson(MosqueContactPerson cp) {
        contactPersons.add(cp);
        cp.setMosque(this);
    }

    public void addFacility(MosqueFacility f) {
        facilities.add(f);
        f.setMosque(this);
    }

    // getters/setters omitted for brevity (use Lombok if you want)
}

