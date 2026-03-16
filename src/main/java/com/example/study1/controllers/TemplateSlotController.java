package com.example.study1.controllers;

import com.example.study1.dto.CreateTemplateSlotRequest;
import com.example.study1.dto.TemplateSlotDto;
import com.example.study1.services.TemplateSlotService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/template-slots")
@RequiredArgsConstructor
public class TemplateSlotController {

    private final TemplateSlotService slotService;

    @PostMapping("/template/{templateId}")
    public ResponseEntity<TemplateSlotDto> createSlot(
            @PathVariable String templateId,
            @Valid @RequestBody CreateTemplateSlotRequest request) {
        TemplateSlotDto created = slotService.createSlot(templateId, request);
        return new ResponseEntity<>(created, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<TemplateSlotDto> getSlotById(@PathVariable String id) {
        TemplateSlotDto slot = slotService.getSlotById(id);
        return ResponseEntity.ok(slot);
    }
}
