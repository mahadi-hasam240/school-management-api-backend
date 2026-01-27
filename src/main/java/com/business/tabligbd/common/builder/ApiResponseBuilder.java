package com.business.tabligbd.common.builder;

import com.business.tabligbd.common.response.ApiResponse;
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

    public static <T> ApiResponse<T> success(T data, String replayInterrupted) {
        return ApiResponse.<T>builder()
                .code(HttpStatus.OK.value())
                .data(data)
                .message(replayInterrupted)
                .build();
    }
}

