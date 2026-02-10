package com.business.tabligbd.question.domain.enums;

import lombok.Getter;

@Getter
public enum QuestionStatus {
    PENDING("PENDING"),
    ANSWERED("ANSWERED");

    private final String value;

    QuestionStatus(String value) {
        this.value = value;
    }

    public static QuestionStatus fromValue(String value) {
        for (QuestionStatus status : QuestionStatus.values()) {
            if (status.value.equalsIgnoreCase(value)) {
                return status;
            }
        }
        throw new IllegalArgumentException("Invalid question status: " + value);
    }
}
