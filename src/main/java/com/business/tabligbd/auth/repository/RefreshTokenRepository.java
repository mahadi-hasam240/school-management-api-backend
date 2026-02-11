package com.business.tabligbd.auth.repository;

import com.business.tabligbd.auth.domain.entity.RefreshToken;
import com.business.tabligbd.common.enums.ClientType;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface RefreshTokenRepository extends JpaRepository<RefreshToken, Long> {
    Optional<RefreshToken> findByTokenHash(String tokenHash);
    List<RefreshToken> findByUserIdAndClientType(Long userId, ClientType clientType);
}