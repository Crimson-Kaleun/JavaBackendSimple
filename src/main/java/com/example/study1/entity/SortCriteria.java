package com.example.study1.entity;

import lombok.Data;

@Data
public class SortCriteria {
    private String field;
    private Direction direction = Direction.ASC;

    public enum Direction {
        ASC, DESC
    }

    public String getDatabaseField() {
        if (field == null) return null;

        return switch (field) {
            case "slotId" -> "slot_id";
            case "scheduleId" -> "schedule_id";
            case "slotType" -> "slot_type";
            case "administratorId" -> "administrator_id";
            case "executorId" -> "executor_id";
            case "creationDate" -> "creation_date";
            default -> field;
        };
    }
}

