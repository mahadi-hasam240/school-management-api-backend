package com.business.tabligbd.auth.domain.entity;

import com.business.tabligbd.common.enums.UserStatus;
import com.business.tabligbd.common.enums.UserType;
import com.business.tabligbd.mosque.domain.entity.BaseEntity;
import jakarta.persistence.*;
import lombok.Getter; import lombok.Setter;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

@Entity @Table(name="users")
@Getter @Setter
public class User extends BaseEntity {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable=false, unique=true, length=190)
    private String email;

    @Column(name="password_hash", nullable=false)
    private String passwordHash;

    @Column(name="first_name", nullable=false, length=120)
    private String firstName;

    @Column(name="last_name", nullable=false, length=120)
    private String lastName;

    @Column(name="mobile_no", length=40)
    private String mobileNo;

    @Column(name="address_line", columnDefinition="text")
    private String addressLine;

    @Column(name="geo_location_id")
    private Long geoLocationId;

    @Enumerated(EnumType.STRING)
    @JdbcTypeCode(SqlTypes.NAMED_ENUM)
    @Column(name = "user_type", nullable = false, columnDefinition = "user_type")
    private UserType userType;

    @Enumerated(EnumType.STRING)
    @JdbcTypeCode(SqlTypes.NAMED_ENUM)
    @Column(name = "status", nullable = false, columnDefinition = "user_status")
    private UserStatus status = UserStatus.ACTIVE;

    @Column(name="email_verified", nullable=false)
    private boolean emailVerified = false;
}

