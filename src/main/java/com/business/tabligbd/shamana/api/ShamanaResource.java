package com.business.tabligbd.shamana.api;

import com.business.tabligbd.common.builder.ApiResponseBuilder;
import com.business.tabligbd.common.response.ApiResponse;
import com.business.tabligbd.common.response.PaginatedResponse;
import com.business.tabligbd.shamana.domain.dto.request.ShamanaCreateRequest;
import com.business.tabligbd.shamana.domain.dto.request.ShamanaUpdateRequest;
import com.business.tabligbd.shamana.domain.dto.response.ShamanaResponse;
import com.business.tabligbd.shamana.service.ShamanaService;
import com.business.tabligbd.shamana.utils.AppUtils;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequiredArgsConstructor
@RequestMapping(AppUtils.BASE_URL + "/shamanas")
@Tag(name = "Shamana - Equipment", description = "সামানা (ভাড়ার সরঞ্জাম) ব্যবস্থাপনা APIs")
public class ShamanaResource {

    private final ShamanaService shamanaService;

    @PostMapping
    public ResponseEntity<ApiResponse<ShamanaResponse>> create(@Valid @RequestBody ShamanaCreateRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponseBuilder.success(shamanaService.create(request)));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<ShamanaResponse>> get(@PathVariable Long id) {
        return ResponseEntity.ok(ApiResponseBuilder.success(shamanaService.getById(id)));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<PaginatedResponse<ShamanaResponse>>> search(
            @RequestParam(required = false) String q,
            @RequestParam(required = false) Boolean available,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size,
            @RequestParam(defaultValue = "id,desc") String sort
    ) {
        Sort s = Sort.by(sort.split(",")[0]);
        if (sort.endsWith(",asc")) s = s.ascending(); else s = s.descending();

        Pageable pageable = PageRequest.of(page, size, s);
        return ResponseEntity.ok(ApiResponseBuilder.successPaginated(
                shamanaService.search(q, available, pageable)));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<ShamanaResponse>> update(
            @PathVariable Long id,
            @Valid @RequestBody ShamanaUpdateRequest request
    ) {
        return ResponseEntity.ok(ApiResponseBuilder.success(shamanaService.update(id, request)));
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        shamanaService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
