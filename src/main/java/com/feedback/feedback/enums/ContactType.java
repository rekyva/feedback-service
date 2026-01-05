package com.feedback.feedback.enums;

import com.fasterxml.jackson.annotation.JsonCreator;

public enum ContactType {
    GENERAL,
    MARKETING,
    SUPPORT;

    @JsonCreator
    public static ContactType fromString(String value) {
        return value == null ? null : valueOf(value.toUpperCase());
    }
}
