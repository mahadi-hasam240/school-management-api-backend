package com.business.tabligbd.mosque.domain.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalTime;

@Entity
@Table(name = "mosque_prayer_times")
@Getter
@Setter
public class MosquePrayerTimes {

    @Id
    @Column(name = "mosque_id")
    private Long mosqueId;

    @MapsId
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "mosque_id")
    private Mosque mosque;

    private LocalTime fajr;
    private LocalTime dhuhr;
    private LocalTime asr;
    private LocalTime maghrib;
    private LocalTime isha;
    private LocalTime jummah;
}
