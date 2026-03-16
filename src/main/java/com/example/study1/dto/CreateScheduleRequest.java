package com.example.study1.dto;

import lombok.Data;

import java.util.List;

@Data
public class CreateScheduleRequest {
    private String scheduleName;
    private List<String> scheduleTags;
}
