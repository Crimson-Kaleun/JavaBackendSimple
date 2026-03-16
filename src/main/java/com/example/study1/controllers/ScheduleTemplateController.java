package com.example.study1.controllers;

import com.example.study1.dto.CreateTemplateRequest;
import com.example.study1.dto.ScheduleTemplateDto;
import com.example.study1.services.ScheduleTemplateService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/templates")
@RequiredArgsConstructor
public class ScheduleTemplateController {

    private final ScheduleTemplateService templateService;

    @PostMapping
    public ResponseEntity<ScheduleTemplateDto> createTemplate(
            @Valid @RequestBody CreateTemplateRequest request) {
        ScheduleTemplateDto created = templateService.createTemplate(request);
        return new ResponseEntity<>(created, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ScheduleTemplateDto> getTemplateById(@PathVariable String id) {
        ScheduleTemplateDto template = templateService.getTemplateById(id);
        return ResponseEntity.ok(template);
    }

    @GetMapping("/by-type/{templateType}")
    public ResponseEntity<List<ScheduleTemplateDto>> getTemplatesByType(
            @PathVariable String templateType) {
        List<ScheduleTemplateDto> templates = templateService.getTemplatesByType(templateType);
        return ResponseEntity.ok(templates);
    }
}
