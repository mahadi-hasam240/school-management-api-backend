package com.business.tabligbd.mosque.api;

import com.business.tabligbd.common.builder.ApiResponseBuilder;
import com.business.tabligbd.common.response.ApiResponse;
import com.business.tabligbd.mosque.domain.dto.request.MosqueCreateRequest;
import com.business.tabligbd.mosque.domain.dto.request.MosqueUpdateRequest;
import com.business.tabligbd.mosque.domain.dto.response.MosqueDetailsResponse;
import com.business.tabligbd.mosque.domain.dto.response.MosqueResponse;
import com.business.tabligbd.mosque.service.MosqueService;
import com.business.tabligbd.mosque.utils.AppUtils;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping(AppUtils.BASE_URL + "/mosques")
public class MosqueResource {

    private final MosqueService mosqueService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ResponseEntity<ApiResponse<MosqueResponse>> create(@Valid @RequestBody MosqueCreateRequest request) {
        return ResponseEntity.ok(ApiResponseBuilder.success(mosqueService.create(request)));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<MosqueResponse>> update(
            @PathVariable Long id,
            @Valid @RequestBody MosqueUpdateRequest request
    ) {
        return ResponseEntity.ok(ApiResponseBuilder.success(mosqueService.update(id, request)));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<Page<MosqueResponse>>> list(
            @RequestParam(required = false) String q,
            @RequestParam(required = false) String district,
            @RequestParam(required = false) String city,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size,
            @RequestParam(defaultValue = "id,desc") String sort
    ) {
        Sort s = Sort.by(sort.split(",")[0]);
        if (sort.endsWith(",asc")) s = s.ascending(); else s = s.descending();

        Pageable pageable = PageRequest.of(page, size, s);
        return ResponseEntity.ok(ApiResponseBuilder.success(mosqueService.list(q, district, city, pageable)));
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        mosqueService.delete(id);
        ResponseEntity.ok(ApiResponseBuilder.success("Mosque deleted successfully"));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<MosqueDetailsResponse>> get(@PathVariable Long id) {
        return ResponseEntity.ok(ApiResponseBuilder.success(mosqueService.getDetailsById(id)));
    }

}
