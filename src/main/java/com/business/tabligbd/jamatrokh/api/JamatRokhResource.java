package com.business.tabligbd.jamatrokh.api;

import com.business.tabligbd.common.builder.ApiResponseBuilder;
import com.business.tabligbd.common.response.ApiResponse;
import com.business.tabligbd.common.response.PaginatedResponse;
import com.business.tabligbd.jamatrokh.domain.dto.request.CreateJamatRokhRequest;
import com.business.tabligbd.jamatrokh.domain.dto.request.UpdateJamatRokhRequest;
import com.business.tabligbd.jamatrokh.domain.dto.request.UpdateStatusRequest;
import com.business.tabligbd.jamatrokh.domain.dto.response.JamatRokhResponse;
import com.business.tabligbd.jamatrokh.service.JamatRokhService;
import com.business.tabligbd.jamatrokh.utils.AppUtils;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequiredArgsConstructor
@RequestMapping(AppUtils.BASE_URL + "/jamat-rokh")
@Tag(name = "Jamat Rokh", description = "জামাত রোখ (গতিবিধি) ব্যবস্থাপনা APIs")
public class JamatRokhResource {

    private final JamatRokhService jamatRokhService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ResponseEntity<ApiResponse<JamatRokhResponse>> create(
            @Valid @RequestBody CreateJamatRokhRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponseBuilder.success(jamatRokhService.create(request)));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<JamatRokhResponse>> getById(@PathVariable Long id) {
        return ResponseEntity.ok(ApiResponseBuilder.success(jamatRokhService.getById(id)));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<PaginatedResponse<JamatRokhResponse>>> getAll(
            @RequestParam(required = false) String requestedBy,
            @RequestParam(required = false) String status,
            @RequestParam(required = false) String fromMasjidId,
            @RequestParam(required = false) String toMasjidId,
            @RequestParam(required = false) String district,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        Pageable pageable = PageRequest.of(page, size);
        Page<JamatRokhResponse> result;

        if (requestedBy != null && !requestedBy.isEmpty() && status != null && !status.isEmpty()) {
            // Filter by both user and status
            result = jamatRokhService.getByStatusAndUser(status, requestedBy, pageable);
        } else if (requestedBy != null && !requestedBy.isEmpty()) {
            // Filter by user
            result = jamatRokhService.getByUser(requestedBy, pageable);
        } else if (status != null && !status.isEmpty()) {
            // Filter by status
            result = jamatRokhService.getByStatus(status, pageable);
        } else if (fromMasjidId != null && !fromMasjidId.isEmpty()) {
            // Filter by source mosque
            result = jamatRokhService.getByFromMosque(fromMasjidId, pageable);
        } else if (toMasjidId != null && !toMasjidId.isEmpty()) {
            // Filter by destination mosque
            result = jamatRokhService.getByToMosque(toMasjidId, pageable);
        } else if (district != null && !district.isEmpty()) {
            // Filter by district
            result = jamatRokhService.getByDistrict(district, pageable);
        } else {
            // Return all
            result = jamatRokhService.getAll(pageable);
        }

        return ResponseEntity.ok(ApiResponseBuilder.successPaginated(result));
    }

    @GetMapping("/search")
    public ResponseEntity<ApiResponse<PaginatedResponse<JamatRokhResponse>>> search(
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) String status,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        Pageable pageable = PageRequest.of(page, size);
        return ResponseEntity.ok(ApiResponseBuilder.successPaginated(
                jamatRokhService.search(keyword, status, pageable)));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<JamatRokhResponse>> update(
            @PathVariable Long id,
            @Valid @RequestBody UpdateJamatRokhRequest request
    ) {
        return ResponseEntity.ok(ApiResponseBuilder.success(jamatRokhService.update(id, request)));
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<ApiResponse<JamatRokhResponse>> updateStatus(
            @PathVariable Long id,
            @Valid @RequestBody UpdateStatusRequest request
    ) {
        return ResponseEntity.ok(ApiResponseBuilder.success(
                jamatRokhService.updateStatus(id, request.status(), request.porchaNumber())));
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        jamatRokhService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
