package com.example.study1.services;

import com.example.study1.dto.CreateTemplateRequest;
import com.example.study1.dto.CreateTemplateSlotRequest;
import com.example.study1.dto.ScheduleTemplateDto;
import com.example.study1.dto.TemplateSlotDto;
import com.example.study1.entity.Priority;
import com.example.study1.entity.ScheduleTemplate;
import com.example.study1.entity.TemplateSlot;
import com.example.study1.repositories.interfaces.ScheduleTemplateRepository;
import com.example.study1.repositories.interfaces.TemplateSlotRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ScheduleTemplateService {

    private final ScheduleTemplateRepository templateRepository;
    private final TemplateSlotRepository slotRepository;

    @Transactional
    public ScheduleTemplateDto createTemplate(CreateTemplateRequest request) {
        ScheduleTemplate template = new ScheduleTemplate();
        template.setTemplateType(request.getTemplateType());

        ScheduleTemplate savedTemplate = templateRepository.save(template);

        if (request.getSlots() != null) {
            for (CreateTemplateSlotRequest slotRequest : request.getSlots()) {
                if (slotRepository.existsOverlappingSlot(
                        savedTemplate.getId(),
                        slotRequest.getBeginTime(),
                        slotRequest.getEndTime())) {
                    throw new RuntimeException("Overlapping slot found in template");
                }

                if (!slotRequest.getBeginTime().isBefore(slotRequest.getEndTime())) {
                    throw new RuntimeException("Begin time must be before end time");
                }

                TemplateSlot slot = new TemplateSlot();
                slot.setBeginTime(slotRequest.getBeginTime());
                slot.setEndTime(slotRequest.getEndTime());
                slot.setPriority(slotRequest.getPriority() != null ?
                        slotRequest.getPriority() : Priority.NORMAL);
                slot.setScheduleTemplate(savedTemplate);

                slotRepository.save(slot);
                savedTemplate.getSlots().add(slot);
            }
        }

        return convertToDto(savedTemplate);
    }

    @Transactional
    public ScheduleTemplateDto getTemplateById(String id) {
        ScheduleTemplate template = templateRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Template not found with id: " + id));
        return convertToDto(template);
    }

    @Transactional
    public List<ScheduleTemplateDto> getTemplatesByType(String templateType) {
        return templateRepository.findByTemplateType(templateType)
                .stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    private ScheduleTemplateDto convertToDto(ScheduleTemplate template) {
        ScheduleTemplateDto dto = new ScheduleTemplateDto();
        dto.setId(template.getId());
        dto.setTemplateType(template.getTemplateType());
        dto.setCreationDate(template.getCreationDate());
        dto.setSlots(template.getSlots().stream()
                .map(this::convertSlotToDto)
                .collect(Collectors.toList()));
        return dto;
    }

    private TemplateSlotDto convertSlotToDto(TemplateSlot slot) {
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
