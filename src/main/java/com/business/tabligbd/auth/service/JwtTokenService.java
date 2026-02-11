package com.business.tabligbd.auth.service;

import com.business.tabligbd.auth.config.AppSecurityProperties;
import com.business.tabligbd.auth.domain.entity.User;
import org.springframework.security.oauth2.jose.jws.MacAlgorithm;
import org.springframework.security.oauth2.jwt.*;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.*;

@Service
public class JwtTokenService {

    private final JwtEncoder encoder;
    private final AppSecurityProperties props;

    public JwtTokenService(JwtEncoder encoder, AppSecurityProperties props) {
        this.encoder = encoder;
        this.props = props;
    }

    public String issueAccessToken(User user, String audience, List<String> roles, List<String> perms) {
        Instant now = Instant.now();
        Instant exp = now.plusSeconds(props.accessTtlSeconds());

        JwsHeader jwsHeader = JwsHeader.with(MacAlgorithm.HS256).build();

        var claims = JwtClaimsSet.builder()
                .issuer(props.issuer())
                .issuedAt(now)
                .expiresAt(exp)
                .subject(String.valueOf(user.getId()))
                .audience(List.of(audience))
                .claim("email", user.getEmail())
                .claim("roles", roles)
                .claim("perms", perms)
                .build();

        return encoder.encode(JwtEncoderParameters.from(jwsHeader, claims)).getTokenValue();
    }
}

