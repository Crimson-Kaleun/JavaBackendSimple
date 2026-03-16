package com.example.study1.dto;

import lombok.Data;

import java.time.OffsetDateTime;
import java.util.List;

@Data
public class ScheduleTemplateDto {
    private String id;
    private String templateType;
    private OffsetDateTime creationDate;
    private List<TemplateSlotDto> slots;
}
