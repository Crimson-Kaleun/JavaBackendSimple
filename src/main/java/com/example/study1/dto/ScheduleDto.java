package com.example.study1.dto;

import lombok.Data;

import java.time.OffsetDateTime;
import java.util.List;

@Data
public class ScheduleDto {
    private String id;
    private  String scheduleName;
    private List<String> scheduleTags;
    private OffsetDateTime creationDate;
}

