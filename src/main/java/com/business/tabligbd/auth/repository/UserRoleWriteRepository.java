package com.business.tabligbd.auth.repository;

import com.business.tabligbd.auth.domain.entity.User;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

public interface UserRoleWriteRepository extends JpaRepository<User, Long> {

    @Modifying
    @Transactional
    @Query(value = "INSERT INTO user_roles(user_id, role_id) VALUES (:userId, :roleId) ON CONFLICT DO NOTHING",
            nativeQuery = true)
    void addRole(@Param("userId") Long userId, @Param("roleId") Long roleId);

    @Modifying
    @Transactional
    @Query(value = "DELETE FROM user_roles WHERE user_id = :userId", nativeQuery = true)
    void clearRoles(@Param("userId") Long userId);
}

