package com.business.tabligbd.auth.repository;

import com.business.tabligbd.auth.domain.entity.User;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import java.util.List;

public interface AdminClaimsRepository extends JpaRepository<User, Long> {

    @Query(value = """
      SELECT r.name
      FROM user_roles ur
      JOIN roles r ON r.id = ur.role_id
      WHERE ur.user_id = :userId
    """, nativeQuery = true)
    List<String> findRoleNames(@Param("userId") Long userId);

    @Query(value = """
      SELECT DISTINCT p.code
      FROM user_roles ur
      JOIN role_permissions rp ON rp.role_id = ur.role_id
      JOIN permissions p ON p.id = rp.permission_id
      WHERE ur.user_id = :userId
    """, nativeQuery = true)
    List<String> findPermissionCodes(@Param("userId") Long userId);
}

