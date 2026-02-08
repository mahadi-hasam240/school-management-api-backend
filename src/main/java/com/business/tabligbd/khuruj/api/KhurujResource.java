package com.business.tabligbd.khuruj.api;

import com.business.tabligbd.common.builder.ApiResponseBuilder;
import com.business.tabligbd.common.response.ApiResponse;
import com.business.tabligbd.common.response.PaginatedResponse;
import com.business.tabligbd.khuruj.domain.dto.request.CreateKhurujRequest;
import com.business.tabligbd.khuruj.domain.dto.request.UpdateKhurujRequest;
import com.business.tabligbd.khuruj.domain.dto.response.KhurujResponse;
import com.business.tabligbd.khuruj.service.KhurujService;
import com.business.tabligbd.khuruj.utils.AppUtils;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.tags.Tag;

import java.time.LocalDateTime;

@RestController
@RequiredArgsConstructor
@RequestMapping(AppUtils.BASE_URL + "/khuruj")
@Tag(name = "Khuruj", description = "খুরুজ (বের হওয়া) ব্যবস্থাপনা APIs")
public class KhurujResource {

    private final KhurujService khurujService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ResponseEntity<ApiResponse<KhurujResponse>> create(
            @Valid @RequestBody CreateKhurujRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponseBuilder.success(khurujService.create(request)));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<KhurujResponse>> getById(@PathVariable Long id) {
        return ResponseEntity.ok(ApiResponseBuilder.success(khurujService.getById(id)));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<PaginatedResponse<KhurujResponse>>> getAll(
            @RequestParam(required = false) String type,
            @RequestParam(required = false) String district,
            @RequestParam(required = false) String halka,
            @RequestParam(required = false) String mosjidId,
            @RequestParam(required = false) String createdBy,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime dateFrom,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime dateTo,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        Pageable pageable = PageRequest.of(page, size);
        Page<KhurujResponse> result;

        // Composite filters first
        if (type != null && !type.isEmpty() && district != null && !district.isEmpty()) {
            result = khurujService.getByTypeAndDistrict(type, district, pageable);
        } else if (type != null && !type.isEmpty() && halka != null && !halka.isEmpty()) {
            result = khurujService.getByTypeAndHalka(type, halka, pageable);
        } else if (type != null && !type.isEmpty() && dateFrom != null && dateTo != null) {
            result = khurujService.getByTypeAndDateRange(type, dateFrom, dateTo, pageable);
        }
        // Single filters
        else if (type != null && !type.isEmpty()) {
            result = khurujService.getByType(type, pageable);
        } else if (district != null && !district.isEmpty()) {
            result = khurujService.getByDistrict(district, pageable);
        } else if (halka != null && !halka.isEmpty()) {
            result = khurujService.getByHalka(halka, pageable);
        } else if (mosjidId != null && !mosjidId.isEmpty()) {
            result = khurujService.getByMosque(mosjidId, pageable);
        } else if (createdBy != null && !createdBy.isEmpty()) {
            result = khurujService.getByUser(createdBy, pageable);
        } else if (dateFrom != null && dateTo != null) {
            result = khurujService.getByDateRange(dateFrom, dateTo, pageable);
        } else {
            result = khurujService.getAll(pageable);
        }

        return ResponseEntity.ok(ApiResponseBuilder.successPaginated(result));
    }

    @GetMapping("/search")
    public ResponseEntity<ApiResponse<PaginatedResponse<KhurujResponse>>> search(
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) String type,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        Pageable pageable = PageRequest.of(page, size);
        return ResponseEntity.ok(ApiResponseBuilder.successPaginated(
                khurujService.search(keyword, type, pageable)));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<KhurujResponse>> update(
            @PathVariable Long id,
            @Valid @RequestBody UpdateKhurujRequest request
    ) {
        return ResponseEntity.ok(ApiResponseBuilder.success(khurujService.update(id, request)));
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        khurujService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
