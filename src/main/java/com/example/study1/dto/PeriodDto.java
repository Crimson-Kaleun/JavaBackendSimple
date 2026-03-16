package com.example.study1.dto;

import com.example.study1.entity.SlotType;
import lombok.Data;

import java.time.OffsetDateTime;

@Data
public class PeriodDto {
    private String id;
    private String slotId;
    private String scheduleId;
    private SlotType slotType;
    private String administratorId;
    private String executorId;
    private OffsetDateTime creationDate;
}
