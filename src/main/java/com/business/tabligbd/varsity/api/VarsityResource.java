package com.business.tabligbd.varsity.api;

import com.business.tabligbd.common.builder.ApiResponseBuilder;
import com.business.tabligbd.common.response.ApiResponse;
import com.business.tabligbd.common.response.PaginatedResponse;
import com.business.tabligbd.varsity.domain.dto.request.VarsityCreateRequest;
import com.business.tabligbd.varsity.domain.dto.request.VarsityUpdateRequest;
import com.business.tabligbd.varsity.domain.dto.response.VarsityResponse;
import com.business.tabligbd.varsity.service.VarsityService;
import com.business.tabligbd.varsity.utils.AppUtils;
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
@RequestMapping(AppUtils.BASE_URL + "/varsities")
@Tag(name = "Varsity", description = "বিশ্ববিদ্যালয় ব্যবস্থাপনা APIs")
public class VarsityResource {

    private final VarsityService varsityService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ResponseEntity<ApiResponse<VarsityResponse>> create(@Valid @RequestBody VarsityCreateRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponseBuilder.success(varsityService.create(request)));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<VarsityResponse>> get(@PathVariable Long id) {
        return ResponseEntity.ok(ApiResponseBuilder.success(varsityService.getById(id)));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<PaginatedResponse<VarsityResponse>>> search(
            @RequestParam(required = false) String q,
            @RequestParam(required = false) String districtId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size,
            @RequestParam(defaultValue = "id,desc") String sort
    ) {
        Sort s = Sort.by(sort.split(",")[0]);
        if (sort.endsWith(",asc")) s = s.ascending(); else s = s.descending();

        Pageable pageable = PageRequest.of(page, size, s);
        return ResponseEntity.ok(ApiResponseBuilder.successPaginated(varsityService.search(q, districtId, pageable)));
    }

    @GetMapping("/search")
    public ResponseEntity<ApiResponse<PaginatedResponse<VarsityResponse>>> searchVarsities(
            @RequestParam(required = false) String q,
            @RequestParam(required = false) String districtId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size,
            @RequestParam(defaultValue = "id,desc") String sort
    ) {
        Sort s = Sort.by(sort.split(",")[0]);
        if (sort.endsWith(",asc")) s = s.ascending(); else s = s.descending();

        Pageable pageable = PageRequest.of(page, size, s);
        return ResponseEntity.ok(ApiResponseBuilder.successPaginated(varsityService.search(q, districtId, pageable)));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<VarsityResponse>> update(
            @PathVariable Long id,
            @Valid @RequestBody VarsityUpdateRequest request
    ) {
        return ResponseEntity.ok(ApiResponseBuilder.success(varsityService.update(id, request)));
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        varsityService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
