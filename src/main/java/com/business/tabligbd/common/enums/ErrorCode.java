package com.business.tabligbd.common.enums;

public enum ErrorCode {
    VALIDATION_FAILED(400, "VALIDATION_FAILED", "Validation error"),
    RESOURCE_NOT_FOUND(404, "RESOURCE_NOT_FOUND", "Resource not found"),
    INTERNAL_ERROR(500, "INTERNAL_ERROR", "Internal server error"),
    FORBIDDEN(4001, "FORBIDDEN", "Forbidden"),
    UNAUTHORIZED(4002, "UNAUTHORIZED", "Unauthorized");

    private final int httpStatus;
    private final String code;
    private final String defaultMessage;

    ErrorCode(int httpStatus, String code, String defaultMessage) {
        this.httpStatus = httpStatus;
        this.code = code;
        this.defaultMessage = defaultMessage;
    }

    public int getHttpStatus() { return httpStatus; }
    public String getCode() { return code; }
    public String getDefaultMessage() { return defaultMessage; }
}

