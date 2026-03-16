package com.example.study1.dto;

import com.example.study1.entity.SlotType;
import lombok.Data;

@Data
public class CreatePeriodRequest {
    private String slotId;
    private String scheduleId;
    private SlotType slotType;
    private String executorId;
}
