package com.business.tabligbd.common.handler;

import com.business.tabligbd.common.enums.ErrorCode;
import com.business.tabligbd.common.exceptions.BaseAppException;
import com.business.tabligbd.common.exceptions.NotFoundException;
import com.business.tabligbd.common.exceptions.ValidationException;
import com.business.tabligbd.common.response.ApiResponse;
import jakarta.validation.ConstraintViolationException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.AuthenticationException;
import org.springframework.validation.BindException;
import org.springframework.validation.FieldError;
import org.springframework.web.HttpMediaTypeNotSupportedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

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

    /**
     * ✅ Handles @Valid request body validation errors (your exact case)
     */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiResponse<Map<String, List<String>>>> handleMethodArgNotValid(MethodArgumentNotValidException ex) {
        ErrorCode code = ErrorCode.VALIDATION_FAILED;

        Map<String, List<String>> errors = ex.getBindingResult().getFieldErrors()
                .stream()
                .collect(Collectors.groupingBy(
                        FieldError::getField,
                        LinkedHashMap::new,
                        Collectors.mapping(FieldError::getDefaultMessage, Collectors.toList())
                ));

        log.warn("MethodArgumentNotValidException: {}", errors);
        return buildError(code, "Validation failed", errors);
    }

    /**
     * ✅ Handles @Validated on query/path params (Constraint violations)
     */
    @ExceptionHandler(ConstraintViolationException.class)
    public ResponseEntity<ApiResponse<Map<String, List<String>>>> handleConstraintViolation(ConstraintViolationException ex) {
        ErrorCode code = ErrorCode.VALIDATION_FAILED;

        Map<String, List<String>> errors = ex.getConstraintViolations()
                .stream()
                .collect(Collectors.groupingBy(
                        v -> v.getPropertyPath().toString(),
                        LinkedHashMap::new,
                        Collectors.mapping(v -> v.getMessage(), Collectors.toList())
                ));

        log.warn("ConstraintViolationException: {}", errors);
        return buildError(code, "Validation failed", errors);
    }

    /**
     * ✅ Handles form-data / model attribute binding validation (rare but useful)
     */
    @ExceptionHandler(BindException.class)
    public ResponseEntity<ApiResponse<Map<String, List<String>>>> handleBindException(BindException ex) {
        ErrorCode code = ErrorCode.VALIDATION_FAILED;

        Map<String, List<String>> errors = ex.getBindingResult().getFieldErrors()
                .stream()
                .collect(Collectors.groupingBy(
                        FieldError::getField,
                        LinkedHashMap::new,
                        Collectors.mapping(FieldError::getDefaultMessage, Collectors.toList())
                ));

        log.warn("BindException: {}", errors);
        return buildError(code, "Validation failed", errors);
    }

    /**
     * ✅ Handles bad JSON / malformed request body
     */
    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ApiResponse<Void>> handleNotReadable(HttpMessageNotReadableException ex) {
        ErrorCode code = ErrorCode.VALIDATION_FAILED;
        log.warn("HttpMessageNotReadableException: {}", ex.getMessage());
        return buildError(code, "Invalid request body", null);
    }

    /**
     * ✅ Handles invalid path/query types. Example: /users/abc where id must be Long
     */
    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity<ApiResponse<Void>> handleTypeMismatch(MethodArgumentTypeMismatchException ex) {
        ErrorCode code = ErrorCode.VALIDATION_FAILED;
        String msg = "Invalid parameter '" + ex.getName() + "': " + ex.getValue();
        log.warn("MethodArgumentTypeMismatchException: {}", msg);
        return buildError(code, msg, null);
    }

    /**
     * ✅ Security: Unauthorized (bad token, not logged in, etc.)
     */
    @ExceptionHandler(AuthenticationException.class)
    public ResponseEntity<ApiResponse<Void>> handleAuthentication(AuthenticationException ex) {
        ErrorCode code = ErrorCode.UNAUTHORIZED; // ensure exists in your enum
        log.warn("AuthenticationException: {}", ex.getMessage());
        return buildError(code, "Unauthorized", null);
    }

    /**
     * ✅ Security: Forbidden (logged in but no permission)
     */
    @ExceptionHandler(AccessDeniedException.class)
    public ResponseEntity<ApiResponse<Void>> handleAccessDenied(AccessDeniedException ex) {
        ErrorCode code = ErrorCode.FORBIDDEN; // ensure exists in your enum
        log.warn("AccessDeniedException: {}", ex.getMessage());
        return buildError(code, "Forbidden", null);
    }

    @ExceptionHandler(HttpMediaTypeNotSupportedException.class)
    public ResponseEntity<ApiResponse<Void>> handleMediaType(HttpMediaTypeNotSupportedException ex) {
        ErrorCode code = ErrorCode.VALIDATION_FAILED;
        log.warn("HttpMediaTypeNotSupportedException: {}", ex.getMessage());
        return buildError(code, "Unsupported media type", null);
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

