package com.business.tabligbd.mosque.api;

import com.business.tabligbd.common.builder.ApiResponseBuilder;
import com.business.tabligbd.common.response.ApiResponse;
import com.business.tabligbd.mosque.domain.dto.request.PrayerTimesUpsertRequest;
import com.business.tabligbd.mosque.domain.dto.response.PrayerTimesResponse;
import com.business.tabligbd.mosque.service.MosquePrayerTimesService;
import com.business.tabligbd.mosque.utils.AppUtils;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping(AppUtils.BASE_URL + "/mosques/{mosqueId}/prayer-times")
public class MosquePrayerTimesResource {

    private final MosquePrayerTimesService service;

    @GetMapping
    public ResponseEntity<ApiResponse<PrayerTimesResponse>> get(@PathVariable Long mosqueId) {
        return ResponseEntity.ok(ApiResponseBuilder.success(service.get(mosqueId)));
    }

    @PutMapping
    public ResponseEntity<ApiResponse<PrayerTimesResponse>> upsert(
            @PathVariable Long mosqueId,
            @Valid @RequestBody PrayerTimesUpsertRequest request
    ) {
        return ResponseEntity.ok(ApiResponseBuilder.success(service.upsert(mosqueId, request)));
    }

    @DeleteMapping
    public ResponseEntity<ApiResponse<String>> delete(@PathVariable Long mosqueId) {
        service.delete(mosqueId);
        return ResponseEntity.ok(ApiResponseBuilder.success("Prayer times deleted successfully"));
    }
}

