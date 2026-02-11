package com.business.tabligbd.auth.filter;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

public class JwtAudienceFilter extends OncePerRequestFilter {
    private final String required;

    public JwtAudienceFilter(String required) { this.required = required; }

    @Override
    protected void doFilterInternal(HttpServletRequest req, HttpServletResponse res, FilterChain chain)
            throws ServletException, IOException {

        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth instanceof JwtAuthenticationToken jwtAuth) {
            var aud = jwtAuth.getToken().getAudience();
            if (aud == null || !aud.contains(required)) {
                res.setStatus(HttpServletResponse.SC_FORBIDDEN);
                res.getWriter().write("Invalid token audience");
                return;
            }
        }
        chain.doFilter(req, res);
    }
}

