package com.example.study1.entity;

public enum Priority {
    LOW,
    NORMAL,
    HIGH,
    ONE_IN_A_WEEK,
    SINGULAR;

    public static Priority getDefault() {
        return NORMAL;
    }

    public static Priority fromString(String value) {
        if (value == null) return NORMAL;
        try {
            return Priority.valueOf(value.toUpperCase());
        } catch (IllegalArgumentException e) {
            return NORMAL;
        }
    }
}
