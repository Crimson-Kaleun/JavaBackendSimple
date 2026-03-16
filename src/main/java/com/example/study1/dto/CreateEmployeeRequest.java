package com.example.study1.dto;

import com.example.study1.entity.EmployeePosition;
import com.example.study1.entity.EmployeeStatus;
import lombok.Data;

@Data
public class CreateEmployeeRequest {
    private String employeeName;
    private EmployeeStatus status;
    private EmployeePosition position;
}
