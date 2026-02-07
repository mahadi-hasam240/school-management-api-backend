package com.business.tabligbd.post.domain.enums;

public enum Privacy {
    PUBLIC("public"),
    HALKA("halka"),
    MASJID("masjid");

    private final String value;

    Privacy(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    public static Privacy fromValue(String value) {
        for (Privacy privacy : Privacy.values()) {
            if (privacy.value.equalsIgnoreCase(value)) {
                return privacy;
            }
        }
        throw new IllegalArgumentException("Invalid privacy value: " + value);
    }
}
