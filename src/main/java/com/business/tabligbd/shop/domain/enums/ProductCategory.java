package com.business.tabligbd.shop.domain.enums;

import lombok.Getter;

@Getter
public enum ProductCategory {
    BOOKS("বই"),
    CLOTHING("পোশাক"),
    PRAYER_ITEMS("নামাজের সামগ্রী"),
    PERFUME("আতর/সুগন্ধি"),
    FOOD("খাবার"),
    OTHER("অন্যান্য");

    private final String banglaName;

    ProductCategory(String banglaName) {
        this.banglaName = banglaName;
    }
}
