package com.feedback.feedback.enums;

import com.fasterxml.jackson.annotation.JsonCreator;

public enum SortDirection {

    ASC,
    DESC;

    @JsonCreator
    public static SortDirection fromString(String value) {
        return value == null ? null : valueOf(value.toUpperCase());
    }
}
