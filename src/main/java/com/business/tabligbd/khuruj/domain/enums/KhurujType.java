package com.business.tabligbd.khuruj.domain.enums;

import lombok.Getter;

@Getter
public enum KhurujType {
    MALE3("MALE3", "তিন দিনের জামাত"),
    MALE40("MALE40", "চল্লিশ দিনের জামাত"),
    MALE360("MALE360", "এক বছরের জামাত"),
    MASTURAT3("MASTURAT3", "মাশ্তুরাত জামাত (৩ দিন)"),
    MASTURAT10("MASTURAT10", "মাশ্তুরাত জামাত (১০ দিন)"),
    MASTURAT40("MASTURAT40", "মাশ্তুরাত জামাত (৪০ দিন)"),
    BIDESHI("BIDESHI", "বিদেশী জামাত");

    private final String value;
    private final String displayTitle;

    KhurujType(String value, String displayTitle) {
        this.value = value;
        this.displayTitle = displayTitle;
    }

    public String getDisplayTitleWithDistrict(String district) {
        return switch (this) {
            case MALE3 -> "তিন দিনের জামাত - " + district;
            case MALE40 -> "চল্লিশ দিনের জামাত - " + district;
            case MALE360 -> "এক বছরের জামাত - " + district;
            case MASTURAT3 -> "মাশ্তুরাত জামাত (৩ দিন) - " + district;
            case MASTURAT10 -> "মাশ্তুরাত জামাত (১০ দিন) - " + district;
            case MASTURAT40 -> "মাশ্তুরাত জামাত (৪০ দিন) - " + district;
            case BIDESHI -> "বিদেশী জামাত - " + district;
        };
    }

    public static KhurujType fromValue(String value) {
        for (KhurujType type : KhurujType.values()) {
            if (type.value.equalsIgnoreCase(value)) {
                return type;
            }
        }
        throw new IllegalArgumentException("Invalid Khuruj type: " + value);
    }
}
