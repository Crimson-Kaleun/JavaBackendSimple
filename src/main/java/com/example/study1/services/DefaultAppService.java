package com.example.study1.services;

import com.example.study1.dto.CreateScheduleRequest;
import com.example.study1.dto.ScheduleDto;
import com.example.study1.entity.Schedule;
import com.example.study1.repositories.interfaces.ScheduleRepository;
import com.example.study1.services.interfaces.AppService;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.time.OffsetDateTime;
import java.util.Optional;

@Service
public class DefaultAppService implements AppService {
    private final ScheduleRepository scheduleRepository;

    public DefaultAppService(ScheduleRepository scheduleRepository) {
        this.scheduleRepository = scheduleRepository;
    }

    @Transactional
    public ScheduleDto createSchedule(CreateScheduleRequest request) {
        Schedule schedule = new Schedule();
        schedule.setId(schedule.getNewId());
        schedule.setScheduleName(request.getScheduleName());
        schedule.setTagsList(request.getScheduleTags());
        schedule.setCreationDate(OffsetDateTime.now());
        Schedule savedSchedule = scheduleRepository.save(schedule);
        return convertToDto(savedSchedule);
    }

    @Transactional
    public ScheduleDto getScheduleById(String id) {
        Schedule schedule = scheduleRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Schedule not found with id: " + id));
        return convertToDto(schedule);
    }

    private ScheduleDto convertToDto(Schedule schedule){
        ScheduleDto dto = new ScheduleDto();
        dto.setId(schedule.getId());
        dto.setScheduleName(schedule.getScheduleName());
        dto.setScheduleTags(schedule.getTagsList());
        dto.setCreationDate(schedule.getCreationDate());
        return dto;

    }

}
