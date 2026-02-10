package com.business.tabligbd.jamatrokh.domain.enums;

import lombok.Getter;

@Getter
public enum JamatRokhStatus {
    PENDING("PENDING"),
    COMPLETED("COMPLETED"),
    CANCELLED("CANCELLED");

    private final String value;

    JamatRokhStatus(String value) {
        this.value = value;
    }

    public static JamatRokhStatus fromValue(String value) {
        for (JamatRokhStatus status : JamatRokhStatus.values()) {
            if (status.value.equalsIgnoreCase(value)) {
                return status;
            }
        }
        throw new IllegalArgumentException("Invalid JamatRokh status: " + value);
    }
}
