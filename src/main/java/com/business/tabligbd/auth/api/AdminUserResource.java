package com.business.tabligbd.auth.api;

import com.business.tabligbd.auth.domain.entity.User;
import com.business.tabligbd.auth.domain.request.AdminUserCreateRequest;
import com.business.tabligbd.auth.service.AdminUserService;
import com.business.tabligbd.common.builder.ApiResponseBuilder;
import com.business.tabligbd.common.response.ApiResponse;
import com.business.tabligbd.mosque.utils.AppUtils;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping(AppUtils.BASE_URL + "/admin/users")
public class AdminUserResource {

    private final AdminUserService adminUserService;

    @PostMapping
    @PreAuthorize("hasRole('SUPER_ADMIN') or hasAuthority('USER_MANAGE')")
    public ResponseEntity<ApiResponse<User>> create(@Valid @RequestBody AdminUserCreateRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponseBuilder.success(adminUserService.create(request)));
    }
}
