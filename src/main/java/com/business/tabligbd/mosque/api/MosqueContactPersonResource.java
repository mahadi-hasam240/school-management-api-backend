package com.business.tabligbd.mosque.api;

import com.business.tabligbd.common.builder.ApiResponseBuilder;
import com.business.tabligbd.common.response.ApiResponse;
import com.business.tabligbd.mosque.domain.dto.request.ContactPersonCreateRequest;
import com.business.tabligbd.mosque.domain.dto.request.ContactPersonUpdateRequest;
import com.business.tabligbd.mosque.domain.dto.response.ContactPersonResponse;
import com.business.tabligbd.mosque.service.MosqueContactPersonService;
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
@RequestMapping(AppUtils.BASE_URL + "/mosques/{mosqueId}/contact-persons")
public class MosqueContactPersonResource {

    private final MosqueContactPersonService service;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ResponseEntity<ApiResponse<ContactPersonResponse>> create(
            @PathVariable Long mosqueId,
            @Valid @RequestBody ContactPersonCreateRequest request
    ) {
        return ResponseEntity.ok(ApiResponseBuilder.success(service.create(mosqueId, request)));
    }

    @PutMapping("/{contactId}")
    public ResponseEntity<ApiResponse<ContactPersonResponse>> update(
            @PathVariable Long mosqueId,
            @PathVariable Long contactId,
            @Valid @RequestBody ContactPersonUpdateRequest request
    ) {
        return ResponseEntity.ok(ApiResponseBuilder.success(service.update(mosqueId, contactId, request)));
    }

    @GetMapping("/{contactId}")
    public ResponseEntity<ApiResponse<ContactPersonResponse>> get(
            @PathVariable Long mosqueId,
            @PathVariable Long contactId
    ) {
        return ResponseEntity.ok(ApiResponseBuilder.success(service.getById(mosqueId, contactId)));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<Page<ContactPersonResponse>>> list(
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

    @DeleteMapping("/{contactId}")
    public ResponseEntity<ApiResponse<String>> delete(
            @PathVariable Long mosqueId,
            @PathVariable Long contactId
    ) {
        service.delete(mosqueId, contactId);
        return ResponseEntity.ok(ApiResponseBuilder.success("Contact person deleted successfully"));
    }
}

