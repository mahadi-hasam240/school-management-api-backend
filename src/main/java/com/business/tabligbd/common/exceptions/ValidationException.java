package com.business.tabligbd.common.exceptions;

import com.business.tabligbd.common.enums.ErrorCode;

public class ValidationException extends BaseAppException {
    public ValidationException(String message) {
        super(ErrorCode.VALIDATION_FAILED, message);
    }
}

