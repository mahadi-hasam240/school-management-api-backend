package com.business.tabligbd.shamana.domain.enums;

import lombok.Getter;

@Getter
public enum ShamanaRequestStatus {
    PENDING("অপেক্ষমান"),
    APPROVED("অনুমোদিত"),
    REJECTED("প্রত্যাখ্যাত"),
    COMPLETED("সম্পন্ন"),
    CANCELLED("বাতিল");

    private final String banglaName;

    ShamanaRequestStatus(String banglaName) {
        this.banglaName = banglaName;
    }
}
