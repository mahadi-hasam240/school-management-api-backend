package com.business.tabligbd.auth.service;

import com.business.tabligbd.auth.domain.entity.User;
import com.business.tabligbd.auth.domain.request.AdminUserCreateRequest;
import com.business.tabligbd.auth.repository.RoleRepository;
import com.business.tabligbd.auth.repository.UserRepository;
import com.business.tabligbd.common.enums.UserStatus;
import com.business.tabligbd.common.enums.UserType;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AdminUserService {
    private final UserRepository users;
    private final RoleRepository roles;
    private final PasswordEncoder encoder;

    public AdminUserService(UserRepository users, RoleRepository roles, PasswordEncoder encoder) {
        this.users = users;
        this.roles = roles;
        this.encoder = encoder;
    }

    @Transactional
    public User create(AdminUserCreateRequest req) {
        if (users.existsByEmailIgnoreCase(req.email())) throw new IllegalArgumentException("Email already exists");

        User u = new User();
        u.setEmail(req.email().toLowerCase());
        u.setPasswordHash(encoder.encode(req.password()));
        u.setFirstName(req.firstName());
        u.setLastName(req.lastName());
        u.setMobileNo(req.mobileNo());
        u.setAddressLine(req.addressLine());
        u.setGeoLocationId(req.geoLocationId());
        u.setUserType(UserType.ADMIN);
        u.setStatus(UserStatus.ACTIVE);
        u.setEmailVerified(true);

        users.save(u);

        // attach roles (via native inserts or entity mapping)
        // simplest: execute insert into user_roles
        // (I can give exact repository method for that)
        return u;
    }
}

