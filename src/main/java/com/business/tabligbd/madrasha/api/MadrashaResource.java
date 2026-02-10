package com.business.tabligbd.madrasha.api;

import com.business.tabligbd.common.builder.ApiResponseBuilder;
import com.business.tabligbd.common.response.ApiResponse;
import com.business.tabligbd.common.response.PaginatedResponse;
import com.business.tabligbd.madrasha.domain.dto.request.MadrashaCreateRequest;
import com.business.tabligbd.madrasha.domain.dto.request.MadrashaUpdateRequest;
import com.business.tabligbd.madrasha.domain.dto.response.MadrashaResponse;
import com.business.tabligbd.madrasha.service.MadrashaService;
import com.business.tabligbd.madrasha.utils.AppUtils;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequiredArgsConstructor
@RequestMapping(AppUtils.BASE_URL + "/madrashas")
@Tag(name = "Madrasha", description = "মাদ্রাসা ব্যবস্থাপনা APIs")
public class MadrashaResource {

    private final MadrashaService madrashaService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ResponseEntity<ApiResponse<MadrashaResponse>> create(@Valid @RequestBody MadrashaCreateRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponseBuilder.success(madrashaService.create(request)));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<MadrashaResponse>> get(@PathVariable Long id) {
        return ResponseEntity.ok(ApiResponseBuilder.success(madrashaService.getById(id)));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<PaginatedResponse<MadrashaResponse>>> search(
            @RequestParam(required = false) String q,
            @RequestParam(required = false) String districtId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size,
            @RequestParam(defaultValue = "id,desc") String sort
    ) {
        Sort s = Sort.by(sort.split(",")[0]);
        if (sort.endsWith(",asc")) s = s.ascending(); else s = s.descending();

        Pageable pageable = PageRequest.of(page, size, s);
        return ResponseEntity.ok(ApiResponseBuilder.successPaginated(madrashaService.search(q, districtId, pageable)));
    }

    @GetMapping("/search")
    public ResponseEntity<ApiResponse<PaginatedResponse<MadrashaResponse>>> searchMadrashas(
            @RequestParam(required = false) String q,
            @RequestParam(required = false) String districtId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size,
            @RequestParam(defaultValue = "id,desc") String sort
    ) {
        Sort s = Sort.by(sort.split(",")[0]);
        if (sort.endsWith(",asc")) s = s.ascending(); else s = s.descending();

        Pageable pageable = PageRequest.of(page, size, s);
        return ResponseEntity.ok(ApiResponseBuilder.successPaginated(madrashaService.search(q, districtId, pageable)));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<MadrashaResponse>> update(
            @PathVariable Long id,
            @Valid @RequestBody MadrashaUpdateRequest request
    ) {
        return ResponseEntity.ok(ApiResponseBuilder.success(madrashaService.update(id, request)));
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        madrashaService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
