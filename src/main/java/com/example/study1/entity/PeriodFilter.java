package com.example.study1.entity;

import lombok.Data;

@Data
public class PeriodFilter {
    private String id;
    private String slotId;
    private String scheduleId;
    private SlotType slotType;
    private String administratorId;
    private String executorId;
}