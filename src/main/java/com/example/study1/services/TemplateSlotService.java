package com.example.study1.services;

import com.example.study1.dto.CreateTemplateSlotRequest;
import com.example.study1.dto.TemplateSlotDto;
import com.example.study1.entity.Priority;
import com.example.study1.entity.ScheduleTemplate;
import com.example.study1.entity.TemplateSlot;
import com.example.study1.repositories.interfaces.ScheduleTemplateRepository;
import com.example.study1.repositories.interfaces.TemplateSlotRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class TemplateSlotService {

    private final TemplateSlotRepository slotRepository;
    private final ScheduleTemplateRepository templateRepository;

    @Transactional
    public TemplateSlotDto createSlot(String templateId, CreateTemplateSlotRequest request) {
        ScheduleTemplate template = templateRepository.findById(templateId)
                .orElseThrow(() -> new RuntimeException("Template not found with id: " + templateId));

        if (slotRepository.existsOverlappingSlot(templateId, request.getBeginTime(), request.getEndTime())) {
            throw new RuntimeException("Overlapping slot found in template");
        }

        if (!request.getBeginTime().isBefore(request.getEndTime())) {
            throw new RuntimeException("Begin time must be before end time");
        }

        TemplateSlot slot = new TemplateSlot();
        slot.setBeginTime(request.getBeginTime());
        slot.setEndTime(request.getEndTime());
        slot.setPriority(request.getPriority() != null ? request.getPriority() : Priority.NORMAL);
        slot.setScheduleTemplate(template);
        slot.setId(slot.getNewId());

        TemplateSlot savedSlot = slotRepository.save(slot);
        return convertToDto(savedSlot);
    }

    @Transactional
    public TemplateSlotDto getSlotById(String id) {
        TemplateSlot slot = slotRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Slot not found with id: " + id));
        return convertToDto(slot);
    }

    private TemplateSlotDto convertToDto(TemplateSlot slot) {
        TemplateSlotDto dto = new TemplateSlotDto();
        dto.setId(slot.getId());
        dto.setScheduleTemplateId(slot.getScheduleTemplate().getId());
        dto.setBeginTime(slot.getBeginTime());
        dto.setEndTime(slot.getEndTime());
        dto.setPriority(slot.getPriority());
        dto.setCreationDate(slot.getCreationDate());
        return dto;
    }
}
