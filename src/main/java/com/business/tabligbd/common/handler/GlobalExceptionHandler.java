package com.business.tabligbd.common.handler;

import com.business.tabligbd.common.enums.ErrorCode;
import com.business.tabligbd.common.exceptions.BaseAppException;
import com.business.tabligbd.common.exceptions.NotFoundException;
import com.business.tabligbd.common.exceptions.ValidationException;
import com.business.tabligbd.common.response.ApiResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {

    @ExceptionHandler(BaseAppException.class)
    public ResponseEntity<ApiResponse<Void>> handleAppException(BaseAppException ex) {
        ErrorCode code = ex.getErrorCode();
        log.warn("Handled AppException: code={} msg={}", code.getCode(), ex.getMessage(), ex);
        return buildError(code, ex.getMessage(), null);
    }


    @ExceptionHandler(NotFoundException.class)
    public ResponseEntity<ApiResponse<Void>> handleNotFoundException(NotFoundException ex) {
        ErrorCode code = ErrorCode.RESOURCE_NOT_FOUND;
        log.warn("NotFoundException: {}", ex.getMessage(), ex);
        return buildError(code, ex.getMessage(), null);
    }

    @ExceptionHandler(ValidationException.class)
    public ResponseEntity<ApiResponse<Void>> handleValidationException(ValidationException ex) {
        ErrorCode code = ErrorCode.VALIDATION_FAILED;
        log.warn("ValidationException: {}", ex.getMessage(), ex);
        return buildError(code, ex.getMessage(), null);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiResponse<Void>> handleGeneric(Exception ex) {
        log.error("Unhandled exception", ex);
        ErrorCode code = ErrorCode.INTERNAL_ERROR;
        return ResponseEntity.status(code.getHttpStatus())
                .body(ApiResponse.<Void>builder()
                        .status("error")
                        .code(code.getHttpStatus())
                        .build());
    }

    // --- helper to avoid repeating code ---
    private <T> ResponseEntity<ApiResponse<T>> buildError(ErrorCode code, String message, T errors) {
        ApiResponse<T> body = ApiResponse.<T>builder()
                .status("error")
                .code(code.getHttpStatus())
                .message(message)
                .data(errors) // or .errors(errors) if your ApiResponse has a separate field
                .build();

        return ResponseEntity.status(code.getHttpStatus()).body(body);
    }
}

