package com.business.tabligbd.common.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ApiResponse<T> {
    private String status;        // "success" or "error"
    private int code;             // HTTP status
    private T data;               // Generic payload
    private String message;
}
