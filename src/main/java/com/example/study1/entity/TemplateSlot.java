package com.example.study1.entity;

import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalTime;
import java.time.OffsetDateTime;
import java.util.UUID;

@Entity
@Table(name = "template_slots")
@Data
public class TemplateSlot {

    @Id
    @Column
    private String id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "schedule_template_id", nullable = false)
    private ScheduleTemplate scheduleTemplate;

    @Column(name = "begin_time", nullable = false)
    private LocalTime beginTime;

    @Column(name = "end_time", nullable = false)
    private LocalTime endTime;

    @Enumerated(EnumType.STRING)
    @Column(name = "priority", length = 20, nullable = false)
    private Priority priority;

    @CreationTimestamp
    @Column(name = "creation_date", nullable = false)
    private OffsetDateTime creationDate;

    @PrePersist
    public void generateId() {
        if (id == null) {
            id = UUID.randomUUID().toString().replace("-", "");
        }
        if (priority == null) {
            priority = Priority.NORMAL;
        }
    }

    public String getNewId() {
        return UUID.randomUUID().toString().replace("-", "");
    }


    public boolean isValidTimeRange() {
        return beginTime != null && endTime != null && beginTime.isBefore(endTime);
    }
}
