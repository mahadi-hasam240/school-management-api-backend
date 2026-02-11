package com.business.tabligbd.auth.service;

import com.business.tabligbd.auth.config.AppSecurityProperties;
import com.business.tabligbd.auth.domain.entity.User;
import com.business.tabligbd.auth.domain.request.AppRegisterRequest;
import com.business.tabligbd.auth.domain.request.LoginRequest;
import com.business.tabligbd.auth.domain.request.RefreshRequest;
import com.business.tabligbd.auth.domain.response.AuthResponse;
import com.business.tabligbd.auth.repository.UserRepository;
import com.business.tabligbd.common.enums.ClientType;
import com.business.tabligbd.common.enums.UserStatus;
import com.business.tabligbd.common.enums.UserType;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class AuthService {

    private final UserRepository users;
    private final PasswordEncoder encoder;
    private final JwtTokenService jwt;
    private final RefreshTokenService refresh;
    private final AdminAuthorizationService adminAuthz;
    private final AppSecurityProperties props;

    public AuthService(UserRepository users,
                       PasswordEncoder encoder,
                       JwtTokenService jwt,
                       RefreshTokenService refresh,
                       AdminAuthorizationService adminAuthz,
                       AppSecurityProperties props) {
        this.users = users;
        this.encoder = encoder;
        this.jwt = jwt;
        this.refresh = refresh;
        this.adminAuthz = adminAuthz;
        this.props = props;
    }

    @Transactional
    public AuthResponse registerApp(AppRegisterRequest req, String deviceId, String ip, String ua) {
        if (users.existsByEmailIgnoreCase(req.email())) {
            throw new IllegalArgumentException("Email already exists");
        }

        User u = new User();
        u.setEmail(req.email().toLowerCase());
        u.setPasswordHash(encoder.encode(req.password()));
        u.setFirstName(req.firstName());
        u.setLastName(req.lastName());
        u.setMobileNo(req.mobileNo());
        u.setAddressLine(req.addressLine());
        u.setGeoLocationId(req.geoLocationId());
        u.setUserType(UserType.APP);
        u.setStatus(UserStatus.ACTIVE);
        u.setEmailVerified(false); // allow-before-verify
        users.save(u);

        String access = jwt.issueAccessToken(u, "app", List.of("ROLE_APP_USER"), List.of());
        var issued = refresh.issue(u, ClientType.APP, deviceId, ip, ua);

        return new AuthResponse(access, props.accessTtlSeconds(), issued.token(), "Bearer");
    }

    public AuthResponse loginApp(LoginRequest req, String deviceId, String ip, String ua) {
        User u = users.findByEmailIgnoreCase(req.email())
                .orElseThrow(() -> new IllegalArgumentException("Invalid credentials"));

        if (u.getUserType() != UserType.APP) throw new IllegalArgumentException("Invalid credentials");
        if (u.getStatus() != UserStatus.ACTIVE) throw new IllegalArgumentException("User not active");
        if (!encoder.matches(req.password(), u.getPasswordHash())) throw new IllegalArgumentException("Invalid credentials");

        String access = jwt.issueAccessToken(u, "app", List.of("ROLE_APP_USER"), List.of());
        var issued = refresh.issue(u, ClientType.APP, deviceId, ip, ua);

        return new AuthResponse(access, props.accessTtlSeconds(), issued.token(), "Bearer");
    }

    public AuthResponse loginAdmin(LoginRequest req, String deviceId, String ip, String ua) {
        User u = users.findByEmailIgnoreCase(req.email())
                .orElseThrow(() -> new IllegalArgumentException("Invalid credentials"));

        if (u.getUserType() != UserType.ADMIN) throw new IllegalArgumentException("Invalid credentials");
        if (u.getStatus() != UserStatus.ACTIVE) throw new IllegalArgumentException("User not active");
        if (!encoder.matches(req.password(), u.getPasswordHash())) throw new IllegalArgumentException("Invalid credentials");

        var claims = adminAuthz.buildClaims(u.getId());
        String access = jwt.issueAccessToken(u, "admin", claims.roles(), claims.perms());
        var issued = refresh.issue(u, ClientType.ADMIN, deviceId, ip, ua);

        return new AuthResponse(access, props.accessTtlSeconds(), issued.token(), "Bearer");
    }

    public AuthResponse refreshApp(RefreshRequest req) {
        var issued = refresh.rotate(req.refreshToken(), ClientType.APP);
        String access = jwt.issueAccessToken(issued.user(), "app", List.of("ROLE_APP_USER"), List.of());
        return new AuthResponse(access, props.accessTtlSeconds(), issued.token(), "Bearer");
    }

    public AuthResponse refreshAdmin(RefreshRequest req) {
        var issued = refresh.rotate(req.refreshToken(), ClientType.ADMIN);
        var claims = adminAuthz.buildClaims(issued.user().getId());
        String access = jwt.issueAccessToken(issued.user(), "admin", claims.roles(), claims.perms());
        return new AuthResponse(access, props.accessTtlSeconds(), issued.token(), "Bearer");
    }

    public void logout(RefreshRequest req) {
        refresh.revoke(req.refreshToken());
    }
}
