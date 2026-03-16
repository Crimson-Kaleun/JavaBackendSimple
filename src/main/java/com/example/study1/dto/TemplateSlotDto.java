package com.example.study1.dto;

import com.example.study1.entity.Priority;
import lombok.Data;

import java.time.LocalTime;
import java.time.OffsetDateTime;

@Data
public class TemplateSlotDto {
    private String id;
    private String scheduleTemplateId;
    private LocalTime beginTime;
    private LocalTime endTime;
    private Priority priority;
    private OffsetDateTime creationDate;
}
