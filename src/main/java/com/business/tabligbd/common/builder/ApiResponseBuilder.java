package com.business.tabligbd.common.builder;

import com.business.tabligbd.common.response.ApiResponse;
import com.business.tabligbd.common.response.PaginatedResponse;
import com.business.tabligbd.common.response.PaginationMeta;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;

public final class ApiResponseBuilder {

    private ApiResponseBuilder() {} // prevent instantiation

    public static <T> ApiResponse<T> success(T data) {
        return ApiResponse.<T>builder()
                .status("success")
                .code(HttpStatus.OK.value())
                .data(data)
                .build();
    }

    public static <T> ApiResponse<T> success(T data, String message) {
        return ApiResponse.<T>builder()
                .status("success")
                .code(HttpStatus.OK.value())
                .data(data)
                .message(message)
                .build();
    }

    public static <T> ApiResponse<PaginatedResponse<T>> successPaginated(Page<T> page) {
        PaginationMeta meta = new PaginationMeta(
                page.getNumber(),
                page.getSize(),
                page.getTotalElements(),
                page.getTotalPages(),
                page.isFirst(),
                page.isLast(),
                page.hasNext(),
                page.hasPrevious()
        );

        PaginatedResponse<T> paginatedResponse = new PaginatedResponse<>(
                page.getContent(),
                meta
        );

        return ApiResponse.<PaginatedResponse<T>>builder()
                .status("success")
                .code(HttpStatus.OK.value())
                .data(paginatedResponse)
                .build();
    }
}

