package com.business.tabligbd.common.exceptions;


import com.business.tabligbd.common.enums.ErrorCode;

public abstract class BaseAppException extends RuntimeException {
    private final ErrorCode errorCode;

    BaseAppException(ErrorCode errorCode, String message) {
        super(message);
        this.errorCode = errorCode;
    }

    BaseAppException(ErrorCode errorCode, String message, Throwable cause) {
        super(message, cause);
        this.errorCode = errorCode;
    }

    public ErrorCode getErrorCode() { return errorCode; }
}

