package com.business.tabligbd.auth.service;

import com.business.tabligbd.auth.config.AppSecurityProperties;
import com.business.tabligbd.auth.domain.entity.RefreshToken;
import com.business.tabligbd.auth.domain.entity.User;
import com.business.tabligbd.auth.repository.RefreshTokenRepository;
import com.business.tabligbd.common.enums.ClientType;
import org.springframework.stereotype.Service;

import java.security.MessageDigest;
import java.security.SecureRandom;
import java.time.LocalDateTime;
import java.util.Base64;

@Service
public class RefreshTokenService {

    private final RefreshTokenRepository repo;
    private final AppSecurityProperties props;
    private final SecureRandom random = new SecureRandom();

    public RefreshTokenService(RefreshTokenRepository repo, AppSecurityProperties props) {
        this.repo = repo;
        this.props = props;
    }

    public IssuedRefresh issue(User user, ClientType clientType, String deviceId, String ip, String ua) {
        String raw = generateRawToken();
        String hash = sha256Base64(raw);

        RefreshToken rt = new RefreshToken();
        rt.setUser(user);
        rt.setClientType(clientType);
        rt.setTokenHash(hash);
        rt.setExpiresAt(LocalDateTime.now().plusSeconds(props.refreshTtlSeconds()));
        rt.setDeviceId(deviceId);
        rt.setIp(ip);
        rt.setUserAgent(ua);

        repo.save(rt);
        return new IssuedRefresh(user, raw, rt.getExpiresAt());
    }

    public IssuedRefresh rotate(String rawToken, ClientType clientType) {
        String hash = sha256Base64(rawToken);
        RefreshToken rt = repo.findByTokenHash(hash)
                .orElseThrow(() -> new IllegalArgumentException("Invalid refresh token"));

        if (rt.getRevokedAt() != null) throw new IllegalArgumentException("Refresh token revoked");
        if (rt.getClientType() != clientType) throw new IllegalArgumentException("Wrong client type");
        if (rt.getExpiresAt().isBefore(LocalDateTime.now())) throw new IllegalArgumentException("Refresh token expired");

        rt.setRevokedAt(LocalDateTime.now());
        repo.save(rt);

        return issue(rt.getUser(), clientType, rt.getDeviceId(), rt.getIp(), rt.getUserAgent());
    }

    public void revoke(String rawToken) {
        String hash = sha256Base64(rawToken);
        repo.findByTokenHash(hash).ifPresent(rt -> {
            if (rt.getRevokedAt() == null) {
                rt.setRevokedAt(LocalDateTime.now());
                repo.save(rt);
            }
        });
    }

    private String generateRawToken() {
        byte[] bytes = new byte[64];
        random.nextBytes(bytes);
        return Base64.getUrlEncoder().withoutPadding().encodeToString(bytes);
    }

    private static String sha256Base64(String raw) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] digest = md.digest(raw.getBytes(java.nio.charset.StandardCharsets.UTF_8));
            return Base64.getEncoder().encodeToString(digest);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public record IssuedRefresh(User user, String token, LocalDateTime expiresAt) {}
}
