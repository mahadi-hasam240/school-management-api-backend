package com.business.tabligbd.auth.api;

import com.business.tabligbd.auth.domain.request.AppRegisterRequest;
import com.business.tabligbd.auth.domain.request.LoginRequest;
import com.business.tabligbd.auth.domain.request.RefreshRequest;
import com.business.tabligbd.auth.domain.response.AuthResponse;
import com.business.tabligbd.auth.service.AuthService;
import com.business.tabligbd.common.builder.ApiResponseBuilder;
import com.business.tabligbd.common.response.ApiResponse;
import com.business.tabligbd.mosque.utils.AppUtils;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping(AppUtils.BASE_URL + "/app/auth")
public class AppAuthResource {

    private final AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<ApiResponse<AuthResponse>> register(
            @Valid @RequestBody AppRegisterRequest request,
            @RequestHeader(value="X-Device-Id", required=false) String deviceId,
            @RequestHeader(value="User-Agent", required=false) String ua
    ) {
        return ResponseEntity.ok(ApiResponseBuilder.success(authService.registerApp(request, deviceId, null, ua)));
    }

    @PostMapping("/login")
    public ResponseEntity<ApiResponse<AuthResponse>> login(
            @Valid @RequestBody LoginRequest request,
            @RequestHeader(value="X-Device-Id", required=false) String deviceId,
            @RequestHeader(value="User-Agent", required=false) String ua
    ) {
        return ResponseEntity.ok(ApiResponseBuilder.success(authService.loginApp(request, deviceId, null, ua)));
    }

    @PostMapping("/refresh")
    public ResponseEntity<ApiResponse<AuthResponse>> refresh(@Valid @RequestBody RefreshRequest request) {
        return ResponseEntity.ok(ApiResponseBuilder.success(authService.refreshApp(request)));
    }

    @PostMapping("/logout")
    public ResponseEntity<ApiResponse<String>> logout(@Valid @RequestBody RefreshRequest request) {
        authService.logout(request);
        return ResponseEntity.ok(ApiResponseBuilder.success("Logged out"));
    }
}
