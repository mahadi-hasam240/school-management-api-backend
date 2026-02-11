package com.business.tabligbd.auth.domain.entity;

import com.business.tabligbd.common.enums.ClientType;
import jakarta.persistence.*;
import lombok.Getter; import lombok.Setter;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.time.LocalDateTime;

@Entity @Table(name="refresh_tokens")
@Getter @Setter
public class RefreshToken {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch=FetchType.LAZY, optional=false)
    @JoinColumn(name="user_id", nullable=false)
    private User user;

    @Enumerated(EnumType.STRING)
    @JdbcTypeCode(SqlTypes.NAMED_ENUM)
    @Column(name = "client_type", nullable = false, columnDefinition = "client_type")
    private ClientType clientType;

    @Column(name="token_hash", nullable=false, unique=true)
    private String tokenHash;

    @Column(name="expires_at", nullable=false)
    private LocalDateTime expiresAt;

    @Column(name="revoked_at")
    private LocalDateTime revokedAt;

    @Column(name="device_id")
    private String deviceId;

    @Column(name="ip")
    private String ip;

    @Column(name="user_agent")
    private String userAgent;
}

