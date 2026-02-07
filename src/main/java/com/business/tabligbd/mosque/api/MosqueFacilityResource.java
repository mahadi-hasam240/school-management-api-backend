package com.business.tabligbd.mosque.api;

import com.business.tabligbd.common.builder.ApiResponseBuilder;
import com.business.tabligbd.common.response.ApiResponse;
import com.business.tabligbd.mosque.domain.dto.request.FacilityCreateRequest;
import com.business.tabligbd.mosque.domain.dto.request.FacilityUpdateRequest;
import com.business.tabligbd.mosque.domain.dto.response.FacilityResponse;
import com.business.tabligbd.mosque.service.MosqueFacilityService;
import com.business.tabligbd.mosque.utils.AppUtils;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping(AppUtils.BASE_URL + "/mosques/{mosqueId}/facilities")
public class MosqueFacilityResource {

    private final MosqueFacilityService service;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ResponseEntity<ApiResponse<FacilityResponse>> create(
            @PathVariable Long mosqueId,
            @Valid @RequestBody FacilityCreateRequest request
    ) {
        return ResponseEntity.ok(ApiResponseBuilder.success(service.create(mosqueId, request)));
    }

    @PutMapping("/{facilityId}")
    public ResponseEntity<ApiResponse<FacilityResponse>> update(
            @PathVariable Long mosqueId,
            @PathVariable Long facilityId,
            @Valid @RequestBody FacilityUpdateRequest request
    ) {
        return ResponseEntity.ok(ApiResponseBuilder.success(service.update(mosqueId, facilityId, request)));
    }

    @GetMapping("/{facilityId}")
    public ResponseEntity<ApiResponse<FacilityResponse>> get(
            @PathVariable Long mosqueId,
            @PathVariable Long facilityId
    ) {
        return ResponseEntity.ok(ApiResponseBuilder.success(service.getById(mosqueId, facilityId)));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<Page<FacilityResponse>>> list(
            @PathVariable Long mosqueId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size,
            @RequestParam(defaultValue = "id,desc") String sort
    ) {
        Sort s = Sort.by(sort.split(",")[0]);
        if (sort.endsWith(",asc")) s = s.ascending(); else s = s.descending();

        Pageable pageable = PageRequest.of(page, size, s);
        return ResponseEntity.ok(ApiResponseBuilder.success(service.list(mosqueId, pageable)));
    }

    @DeleteMapping("/{facilityId}")
    public ResponseEntity<ApiResponse<String>> delete(
            @PathVariable Long mosqueId,
            @PathVariable Long facilityId
    ) {
        service.delete(mosqueId, facilityId);
        return ResponseEntity.ok(ApiResponseBuilder.success("Facility deleted successfully"));
    }
}

