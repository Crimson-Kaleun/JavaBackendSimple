package com.example.study1.dto;

import com.example.study1.entity.Priority;
import lombok.Data;

import java.time.LocalTime;

@Data
public class CreateTemplateSlotRequest {
    private LocalTime beginTime;
    private LocalTime endTime;
    private Priority priority;
}
