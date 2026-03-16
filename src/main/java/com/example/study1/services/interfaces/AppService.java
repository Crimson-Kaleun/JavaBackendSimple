package com.example.study1.services.interfaces;

import com.example.study1.dto.CreateScheduleRequest;
import com.example.study1.dto.ScheduleDto;
import com.example.study1.entity.Schedule;

public interface AppService {
    ScheduleDto getScheduleById(String id);
    ScheduleDto createSchedule(CreateScheduleRequest request);
}
