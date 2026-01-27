package com.business.tabligbd.common.exceptions;

import com.business.tabligbd.common.enums.ErrorCode;

public class NotFoundException extends BaseAppException {
    public NotFoundException(String message) {
        super(ErrorCode.RESOURCE_NOT_FOUND, message);
    }
}
