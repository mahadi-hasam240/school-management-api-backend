package com.business.tabligbd.takaja.domain.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "takajas",
        indexes = {
                @Index(name = "idx_takajas_title", columnList = "title"),
                @Index(name = "idx_takajas_type", columnList = "type"),
                @Index(name = "idx_takajas_date", columnList = "date")
        })
@Getter
@Setter
public class Takaja extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 255)
    private String title;

    @Column(columnDefinition = "text")
    private String description;

    @Column(length = 100)
    private String type;

    @Column(name = "date")
    private LocalDateTime date;
}
