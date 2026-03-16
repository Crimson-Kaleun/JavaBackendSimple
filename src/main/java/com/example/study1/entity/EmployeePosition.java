package com.example.study1.entity;

public enum EmployeePosition {
    MANAGER,
    EMPLOYEE,
    UNDEFINED,
    TECH;

    public static EmployeePosition getDefault() {
        return UNDEFINED;
    }

    public static EmployeePosition fromString(String value) {
        if (value == null) return UNDEFINED;
        try {
            return EmployeePosition.valueOf(value.toUpperCase());
        } catch (IllegalArgumentException e) {
            return UNDEFINED;
        }
    }
}
