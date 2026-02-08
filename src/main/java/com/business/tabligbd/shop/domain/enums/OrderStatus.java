package com.business.tabligbd.shop.domain.enums;

import lombok.Getter;

@Getter
public enum OrderStatus {
    PENDING("অপেক্ষমান"),
    CONFIRMED("নিশ্চিত"),
    PROCESSING("প্রক্রিয়াধীন"),
    SHIPPED("প্রেরিত"),
    DELIVERED("ডেলিভারি সম্পন্ন"),
    CANCELLED("বাতিল");

    private final String banglaName;

    OrderStatus(String banglaName) {
        this.banglaName = banglaName;
    }
}
