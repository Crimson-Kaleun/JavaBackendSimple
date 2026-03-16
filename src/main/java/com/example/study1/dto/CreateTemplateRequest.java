package com.example.study1.dto;

import lombok.Data;

import java.util.List;

@Data
public class CreateTemplateRequest {
    private String templateType;
    private List<CreateTemplateSlotRequest> slots;
}
