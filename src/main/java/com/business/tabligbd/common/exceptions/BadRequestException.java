package com.business.tabligbd.common.exceptions;

import com.business.tabligbd.common.enums.ErrorCode;

public class BadRequestException extends BaseAppException {
    public BadRequestException(String message) {
        super(ErrorCode.VALIDATION_FAILED, message);
    }
}
