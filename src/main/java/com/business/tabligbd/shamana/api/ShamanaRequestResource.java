package com.business.tabligbd.shamana.api;

import com.business.tabligbd.common.builder.ApiResponseBuilder;
import com.business.tabligbd.common.response.ApiResponse;
import com.business.tabligbd.common.response.PaginatedResponse;
import com.business.tabligbd.shamana.domain.dto.request.RejectRequest;
import com.business.tabligbd.shamana.domain.dto.request.ShamanaRentRequest;
import com.business.tabligbd.shamana.domain.dto.response.ShamanaRentResponse;
import com.business.tabligbd.shamana.service.ShamanaRequestService;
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
@RequestMapping(AppUtils.BASE_URL + "/shamana-requests")
@Tag(name = "Shamana - Rental Request", description = "সামানা ভাড়ার আবেদন ও অনুমোদন APIs")
public class ShamanaRequestResource {

    private final ShamanaRequestService requestService;

    @PostMapping
    public ResponseEntity<ApiResponse<ShamanaRentResponse>> submitRequest(
            @Valid @RequestBody ShamanaRentRequest request
    ) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponseBuilder.success(requestService.submitRequest(request)));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<ShamanaRentResponse>> getRequest(@PathVariable Long id) {
        return ResponseEntity.ok(ApiResponseBuilder.success(requestService.getById(id)));
    }

    /**
     * Get requests for a specific user.
     */
    @GetMapping
    public ResponseEntity<ApiResponse<PaginatedResponse<ShamanaRentResponse>>> getUserRequests(
            @RequestParam String userId,
            @RequestParam(required = false) String status,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size,
            @RequestParam(defaultValue = "id,desc") String sort
    ) {
        Sort s = Sort.by(sort.split(",")[0]);
        if (sort.endsWith(",asc")) s = s.ascending(); else s = s.descending();

        Pageable pageable = PageRequest.of(page, size, s);
        return ResponseEntity.ok(ApiResponseBuilder.successPaginated(
                requestService.getUserRequests(userId, status, pageable)));
    }

    /**
     * Admin: Get all requests (optionally filter by status).
     */
    @GetMapping("/all")
    public ResponseEntity<ApiResponse<PaginatedResponse<ShamanaRentResponse>>> getAllRequests(
            @RequestParam(required = false) String status,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size,
            @RequestParam(defaultValue = "id,desc") String sort
    ) {
        Sort s = Sort.by(sort.split(",")[0]);
        if (sort.endsWith(",asc")) s = s.ascending(); else s = s.descending();

        Pageable pageable = PageRequest.of(page, size, s);
        return ResponseEntity.ok(ApiResponseBuilder.successPaginated(
                requestService.getAllRequests(status, pageable)));
    }

    /**
     * Admin: Approve a pending request.
     */
    @PatchMapping("/{id}/approve")
    public ResponseEntity<ApiResponse<ShamanaRentResponse>> approveRequest(@PathVariable Long id) {
        return ResponseEntity.ok(ApiResponseBuilder.success(requestService.approveRequest(id)));
    }

    /**
     * Admin: Reject a pending request (requires reason).
     */
    @PatchMapping("/{id}/reject")
    public ResponseEntity<ApiResponse<ShamanaRentResponse>> rejectRequest(
            @PathVariable Long id,
            @Valid @RequestBody RejectRequest request
    ) {
        return ResponseEntity.ok(ApiResponseBuilder.success(requestService.rejectRequest(id, request)));
    }

    /**
     * Admin: Mark an approved request as completed.
     */
    @PatchMapping("/{id}/complete")
    public ResponseEntity<ApiResponse<ShamanaRentResponse>> completeRequest(@PathVariable Long id) {
        return ResponseEntity.ok(ApiResponseBuilder.success(requestService.completeRequest(id)));
    }

    /**
     * User: Cancel own pending request.
     */
    @PatchMapping("/{id}/cancel")
    public ResponseEntity<ApiResponse<ShamanaRentResponse>> cancelRequest(
            @PathVariable Long id,
            @RequestParam String userId
    ) {
        return ResponseEntity.ok(ApiResponseBuilder.success(requestService.cancelRequest(id, userId)));
    }
}
