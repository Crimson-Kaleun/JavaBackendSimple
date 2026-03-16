package com.example.study1.controllers;

import com.example.study1.dto.CreatePeriodRequest;
import com.example.study1.dto.PeriodDto;
import com.example.study1.services.PeriodService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/periods")
@RequiredArgsConstructor
public class PeriodController {

    private final PeriodService periodService;

    @PostMapping
    public ResponseEntity<PeriodDto> createPeriod(
            @Valid @RequestBody CreatePeriodRequest request,
            @RequestHeader("x-current-user") String currentUserId) {

        PeriodDto createdPeriod = periodService.createPeriod(request, currentUserId);
        return new ResponseEntity<>(createdPeriod, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<PeriodDto> getPeriodById(@PathVariable String id) {
        PeriodDto period = periodService.getPeriodById(id);
        return ResponseEntity.ok(period);
    }

    @GetMapping("/by-schedule/{scheduleId}")
    public ResponseEntity<List<PeriodDto>> getPeriodsByScheduleId(@PathVariable String scheduleId) {
        List<PeriodDto> periods = periodService.getPeriodsByScheduleId(scheduleId);
        return ResponseEntity.ok(periods);
    }
}
