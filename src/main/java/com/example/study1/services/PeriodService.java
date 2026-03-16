package com.example.study1.services;

import com.example.study1.dto.CreatePeriodRequest;
import com.example.study1.dto.PeriodDto;
import com.example.study1.entity.Period;
import com.example.study1.entity.Schedule;
import com.example.study1.entity.SlotType;
import com.example.study1.repositories.interfaces.PeriodRepository;
import com.example.study1.repositories.interfaces.ScheduleRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PeriodService {

    private final PeriodRepository periodRepository;
    private final ScheduleRepository scheduleRepository;

    @Transactional
    public PeriodDto createPeriod(CreatePeriodRequest request, String currentUserId) {
        Schedule schedule = scheduleRepository.findById(request.getScheduleId())
                .orElseThrow(() -> new RuntimeException("Schedule not found with id: " + request.getScheduleId()));

        if (periodRepository.existsOverlappingPeriod(request.getScheduleId(), request.getSlotId())) {
            throw new RuntimeException("Period with slotId " + request.getSlotId() +
                    " already exists in schedule " + request.getScheduleId());
        }

        Period period = new Period();
        period.setSlotId(request.getSlotId());
        period.setSchedule(schedule);
        period.setSlotType(request.getSlotType() != null ? request.getSlotType() : SlotType.UNDEFINED);
        period.setAdministratorId(currentUserId);

        if (request.getExecutorId() != null && !request.getExecutorId().equals(currentUserId)) {
            period.setExecutorId(request.getExecutorId());
        }

        Period savedPeriod = periodRepository.save(period);

        return convertToDto(savedPeriod);
    }

    @Transactional
    public PeriodDto getPeriodById(String id) {
        Period period = periodRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Period not found with id: " + id));
        return convertToDto(period);
    }

    @Transactional
    public List<PeriodDto> getPeriodsByScheduleId(String scheduleId) {
        return periodRepository.findByScheduleIdOrderBySlotIdAsc(scheduleId)
                .stream()
                .map(this::convertToDto)
                .toList();
    }

    private PeriodDto convertToDto(Period period) {
        PeriodDto dto = new PeriodDto();
        dto.setId(period.getId());
        dto.setSlotId(period.getSlotId());
        dto.setScheduleId(period.getSchedule().getId());
        dto.setSlotType(period.getSlotType());
        dto.setAdministratorId(period.getAdministratorId());
        dto.setExecutorId(period.getExecutorId());
        dto.setCreationDate(period.getCreationDate());
        return dto;
    }
}
