package com.business.tabligbd.question.domain.enums;

import lombok.Getter;

@Getter
public enum QuestionCategory {
    SALAT("SALAT", "নামাজ"),
    FASTING("FASTING", "রোজা"),
    ZAKAT("ZAKAT", "যাকাত"),
    HAJJ("HAJJ", "হজ"),
    AQEEDAH("AQEEDAH", "আকীদা"),
    QURAN("QURAN", "কুরআন"),
    HADITH("HADITH", "হাদিস"),
    FIQH("FIQH", "ফিকহ"),
    GENERAL("GENERAL", "সাধারণ");

    private final String value;
    private final String banglaName;

    QuestionCategory(String value, String banglaName) {
        this.value = value;
        this.banglaName = banglaName;
    }

    public static QuestionCategory fromValue(String value) {
        for (QuestionCategory category : QuestionCategory.values()) {
            if (category.value.equalsIgnoreCase(value)) {
                return category;
            }
        }
        throw new IllegalArgumentException("Invalid question category: " + value);
    }
}
