package com.example.study1.dto;

import com.example.study1.entity.EmployeePosition;
import com.example.study1.entity.EmployeeStatus;
import lombok.Data;

import java.time.OffsetDateTime;

@Data
public class EmployeeDto {
    private String id;
    private String employeeName;
    private EmployeeStatus status;
    private EmployeePosition position;
    private OffsetDateTime creationDate;
}
