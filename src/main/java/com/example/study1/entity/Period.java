package com.example.study1.entity;

import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;

import java.time.OffsetDateTime;
import java.util.UUID;

@Entity
@Table(name = "periods")
@Data
public class Period {

    @Id
    @Column
    private String id;

    @Column(name = "slot_id", nullable = false)
    private String slotId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "schedule_id", nullable = false)
    private Schedule schedule;

    @Enumerated(EnumType.STRING)
    @Column(name = "slot_type", length = 20, nullable = false)
    private SlotType slotType;

    @Column(name = "administrator_id", length = 32, nullable = false)
    private String administratorId;

    @Column(name = "executor_id", length = 32)
    private String executorId;

    @CreationTimestamp
    @Column(name = "creation_date", nullable = false)
    private OffsetDateTime creationDate;

    @PrePersist
    public void generateId() {
        if (id == null) {
            id = UUID.randomUUID().toString().replace("-", "");
        }
        if (slotType == null) {
            slotType = SlotType.UNDEFINED;
        }
    }

    public String getNewId() {
        return UUID.randomUUID().toString().replace("-", "");
    }


    public boolean isExecutorDifferentFromAdministrator() {
        return executorId != null && !executorId.equals(administratorId);
    }
}
