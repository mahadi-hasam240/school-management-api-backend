package com.business.tabligbd.jamatrokh.domain.entity;

import com.business.tabligbd.jamatrokh.domain.enums.JamatRokhStatus;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "jamat_rokh",
        indexes = {
                @Index(name = "idx_jamat_rokh_created_at", columnList = "created_at"),
                @Index(name = "idx_jamat_rokh_requested_by", columnList = "requested_by"),
                @Index(name = "idx_jamat_rokh_status", columnList = "status"),
                @Index(name = "idx_jamat_rokh_from_masjid_id", columnList = "from_masjid_id"),
                @Index(name = "idx_jamat_rokh_to_masjid_id", columnList = "to_masjid_id"),
                @Index(name = "idx_jamat_rokh_requested_by_created_at", columnList = "requested_by, created_at"),
                @Index(name = "idx_jamat_rokh_status_created_at", columnList = "status, created_at")
        })
@Getter
@Setter
public class JamatRokh extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "from_masjid_id", nullable = false)
    private String fromMasjidId;

    @Column(name = "from_masjid_name", nullable = false)
    private String fromMasjidName;

    @Column(name = "from_halka")
    private String fromHalka;

    @Column(name = "from_district", length = 100)
    private String fromDistrict;

    @Column(name = "to_masjid_id", nullable = false)
    private String toMasjidId;

    @Column(name = "to_masjid_name", nullable = false)
    private String toMasjidName;

    @Column(name = "to_halka")
    private String toHalka;

    @Column(name = "to_district", length = 100)
    private String toDistrict;

    @Column(name = "number_of_people", nullable = false)
    private Integer numberOfPeople;

    @Column(name = "people_names", nullable = false, columnDefinition = "TEXT[]")
    private String[] peopleNames;

    @Column(name = "request_date", nullable = false)
    private LocalDateTime requestDate;

    @Column(name = "departure_date")
    private LocalDateTime departureDate;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 50)
    private JamatRokhStatus status = JamatRokhStatus.PENDING;

    @Column(name = "porcha_number", length = 100)
    private String porchaNumber;

    @Column(name = "requested_by", nullable = false)
    private String requestedBy;

    @Column(name = "requested_by_name")
    private String requestedByName;

    @Column(columnDefinition = "TEXT")
    private String notes;
}
