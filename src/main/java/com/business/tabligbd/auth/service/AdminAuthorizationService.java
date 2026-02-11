package com.business.tabligbd.auth.service;

import com.business.tabligbd.auth.repository.AdminClaimsRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class AdminAuthorizationService {
    private final AdminClaimsRepository claimsRepo;

    public AdminAuthorizationService(AdminClaimsRepository claimsRepo) {
        this.claimsRepo = claimsRepo;
    }

    public Claims buildClaims(Long userId) {
        List<String> roles = claimsRepo.findRoleNames(userId);
        List<String> perms = claimsRepo.findPermissionCodes(userId);
        return new Claims(roles, perms);
    }

    public record Claims(List<String> roles, List<String> perms) {}
}

