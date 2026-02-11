package com.business.tabligbd.auth.config;

import com.business.tabligbd.auth.domain.entity.Role;
import com.business.tabligbd.auth.domain.entity.User;
import com.business.tabligbd.auth.repository.RoleRepository;
import com.business.tabligbd.auth.repository.UserRepository;
import com.business.tabligbd.auth.repository.UserRoleWriteRepository;
import com.business.tabligbd.common.enums.UserStatus;
import com.business.tabligbd.common.enums.UserType;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.*;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.transaction.annotation.Transactional;

@Configuration
public class DevSuperAdminSeeder {

    @Bean
    CommandLineRunner seedSuperAdmin(UserRepository users,
                                     RoleRepository roles,
                                     UserRoleWriteRepository userRoleWrite,
                                     PasswordEncoder encoder) {
        return args -> seed(users, roles, userRoleWrite, encoder);
    }

    @Transactional
    void seed(UserRepository users, RoleRepository roles, UserRoleWriteRepository userRoleWrite, PasswordEncoder encoder) {
        String email = "superadmin@tabligbd.com";
        String password = "ChangeMe123!";

        if (users.existsByEmailIgnoreCase(email)) return;

        User u = new User();
        u.setEmail(email);
        u.setPasswordHash(encoder.encode(password));
        u.setFirstName("Super");
        u.setLastName("Admin");
        u.setUserType(UserType.ADMIN);
        u.setStatus(UserStatus.ACTIVE);
        u.setEmailVerified(true);
        users.save(u);

        Role superRole = roles.findByName("ROLE_SUPER_ADMIN")
                .orElseThrow(() -> new IllegalStateException("ROLE_SUPER_ADMIN missing. Run Flyway seeds."));
        userRoleWrite.addRole(u.getId(), (superRole).getId());
    }
}

