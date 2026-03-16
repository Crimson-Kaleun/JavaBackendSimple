package com.example.study1.entity;

import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;

import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "schedule_templates")
@Data
public class ScheduleTemplate {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column
    private String id;

    @CreationTimestamp
    @Column(name = "creation_date", nullable = false)
    private OffsetDateTime creationDate;

    @Column(name = "template_type", length = 2, nullable = false)
    private String templateType;

    @OneToMany(mappedBy = "scheduleTemplate", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<TemplateSlot> slots = new ArrayList<>();

    @PrePersist
    public void generateId() {
        if (id == null) {
            id = UUID.randomUUID().toString().replace("-", "");
        }
    }

    public String getNewId() {
        return UUID.randomUUID().toString().replace("-", "");
    }


    public void addSlot(TemplateSlot slot) {
        slots.add(slot);
        slot.setScheduleTemplate(this);
    }

    public void removeSlot(TemplateSlot slot) {
        slots.remove(slot);
        slot.setScheduleTemplate(null);
    }
}
