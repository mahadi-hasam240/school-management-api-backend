package com.business.tabligbd.mosque.api;

import com.business.tabligbd.common.builder.ApiResponseBuilder;
import com.business.tabligbd.common.response.ApiResponse;
import com.business.tabligbd.mosque.domain.dto.request.TablighInfoUpsertRequest;
import com.business.tabligbd.mosque.domain.dto.response.TablighInfoResponse;
import com.business.tabligbd.mosque.service.MosqueTablighInfoService;
import com.business.tabligbd.mosque.utils.AppUtils;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping(AppUtils.BASE_URL + "/mosques/{mosqueId}/tabligh-info")
public class MosqueTablighInfoResource {

    private final MosqueTablighInfoService service;

    @GetMapping
    public ResponseEntity<ApiResponse<TablighInfoResponse>> get(@PathVariable Long mosqueId) {
        return ResponseEntity.ok(ApiResponseBuilder.success(service.get(mosqueId)));
    }

    @PutMapping
    public ResponseEntity<ApiResponse<TablighInfoResponse>> upsert(
            @PathVariable Long mosqueId,
            @Valid @RequestBody TablighInfoUpsertRequest request
    ) {
        return ResponseEntity.ok(ApiResponseBuilder.success(service.upsert(mosqueId, request)));
    }

    @DeleteMapping
    public ResponseEntity<ApiResponse<String>> delete(@PathVariable Long mosqueId) {
        service.delete(mosqueId);
        return ResponseEntity.ok(ApiResponseBuilder.success("Tabligh info deleted successfully"));
    }
}

