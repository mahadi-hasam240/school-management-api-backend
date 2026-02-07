package com.business.tabligbd.post.domain.entity;

import com.business.tabligbd.post.domain.enums.Privacy;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "posts",
        indexes = {
                @Index(name = "idx_posts_user_id", columnList = "user_id"),
                @Index(name = "idx_posts_user_halka_id", columnList = "user_halka_id"),
                @Index(name = "idx_posts_privacy", columnList = "privacy"),
                @Index(name = "idx_posts_created_at", columnList = "created_at")
        })
@Getter
@Setter
public class Post extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "user_id", nullable = false)
    private String userId;

    @Column(name = "user_name", nullable = false)
    private String userName;

    @Column(name = "user_halka_id")
    private String userHalkaId;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String text;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 50)
    private Privacy privacy = Privacy.PUBLIC;

    @Column(name = "comment_count", nullable = false)
    private Integer commentCount = 0;
}
