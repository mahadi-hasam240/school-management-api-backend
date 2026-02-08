package com.business.tabligbd.takaja.api;

import com.business.tabligbd.common.builder.ApiResponseBuilder;
import com.business.tabligbd.common.response.ApiResponse;
import com.business.tabligbd.common.response.PaginatedResponse;
import com.business.tabligbd.takaja.domain.dto.request.TakajaCreateRequest;
import com.business.tabligbd.takaja.domain.dto.request.TakajaUpdateRequest;
import com.business.tabligbd.takaja.domain.dto.response.TakajaResponse;
import com.business.tabligbd.takaja.service.TakajaService;
import com.business.tabligbd.takaja.utils.AppUtils;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.tags.Tag;

import java.time.LocalDateTime;

@RestController
@RequiredArgsConstructor
@RequestMapping(AppUtils.BASE_URL + "/takajas")
@Tag(name = "Takaja", description = "তাকাজা ব্যবস্থাপনা APIs")
public class TakajaResource {

    private final TakajaService takajaService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ResponseEntity<ApiResponse<TakajaResponse>> create(@Valid @RequestBody TakajaCreateRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponseBuilder.success(takajaService.create(request)));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<TakajaResponse>> get(@PathVariable Long id) {
        return ResponseEntity.ok(ApiResponseBuilder.success(takajaService.getById(id)));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<PaginatedResponse<TakajaResponse>>> search(
            @RequestParam(required = false) String q,
            @RequestParam(required = false) String type,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime dateFrom,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime dateTo,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size,
            @RequestParam(defaultValue = "id,desc") String sort
    ) {
        Sort s = Sort.by(sort.split(",")[0]);
        if (sort.endsWith(",asc")) s = s.ascending(); else s = s.descending();

        Pageable pageable = PageRequest.of(page, size, s);
        return ResponseEntity.ok(ApiResponseBuilder.successPaginated(takajaService.search(q, type, dateFrom, dateTo, pageable)));
    }

    @GetMapping("/search")
    public ResponseEntity<ApiResponse<PaginatedResponse<TakajaResponse>>> searchTakajas(
            @RequestParam(required = false) String q,
            @RequestParam(required = false) String type,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime dateFrom,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime dateTo,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size,
            @RequestParam(defaultValue = "id,desc") String sort
    ) {
        Sort s = Sort.by(sort.split(",")[0]);
        if (sort.endsWith(",asc")) s = s.ascending(); else s = s.descending();

        Pageable pageable = PageRequest.of(page, size, s);
        return ResponseEntity.ok(ApiResponseBuilder.successPaginated(takajaService.search(q, type, dateFrom, dateTo, pageable)));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<TakajaResponse>> update(
            @PathVariable Long id,
            @Valid @RequestBody TakajaUpdateRequest request
    ) {
        return ResponseEntity.ok(ApiResponseBuilder.success(takajaService.update(id, request)));
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        takajaService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
