package com.example.study1.controllers;

import com.example.study1.dto.CreateScheduleRequest;
import com.example.study1.dto.ScheduleDto;
import com.example.study1.services.interfaces.AppService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/test")
public class MainController {

    private final AppService appService;

    @GetMapping
    public ResponseEntity<String> getTest(){
        return ResponseEntity.ok("test");
    }

    @GetMapping("/hello")
    public String greet(@RequestParam("name") String name) {
        return "Hello, " + name;
    }
    @PostMapping
    public ResponseEntity<ScheduleDto> createSchedule (@Valid @RequestBody CreateScheduleRequest request){
        ScheduleDto created = appService.createSchedule(request);
        return ResponseEntity.ok(created);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ScheduleDto> getScheduleById(String id){
        ScheduleDto schedule = appService.getScheduleById(id);
        return ResponseEntity.ok(schedule);
    }

}
