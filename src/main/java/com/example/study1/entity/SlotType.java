package com.example.study1.entity;

public enum SlotType {
    LOCAL,
    FROM_HOME,
    UNDEFINED;

    public static SlotType getDefault() {
        return UNDEFINED;
    }

    public static SlotType fromString(String value) {
        if (value == null) return UNDEFINED;
        try {
            return SlotType.valueOf(value.toUpperCase());
        } catch (IllegalArgumentException e) {
            return UNDEFINED;
        }
    }
}