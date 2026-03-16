package com.example.study1.entity;

import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;

import java.time.OffsetDateTime;
import java.util.UUID;

@Entity
@Table(name = "employees")
@Data
public class Employee {

    @Id
    @Column
    private String id;

    @Column(name = "employee_name", nullable = false)
    private String employeeName;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", length = 20, nullable = false)
    private EmployeeStatus status;

    @Enumerated(EnumType.STRING)
    @Column(name = "position", length = 20, nullable = false)
    private EmployeePosition position;

    @CreationTimestamp
    @Column(name = "creation_date", nullable = false)
    private OffsetDateTime creationDate;

    @PrePersist
    public void generateId() {
        if (id == null) {
            id = UUID.randomUUID().toString().replace("-", "");
        }
        if (status == null) {
            status = EmployeeStatus.WORKING;
        }
        if (position == null) {
            position = EmployeePosition.UNDEFINED;
        }
    }

    public String getNewId() {
        return UUID.randomUUID().toString().replace("-", "");
    }


    public boolean isActive() {
        return status == EmployeeStatus.WORKING || status == EmployeeStatus.TRIAL;
    }

    public boolean canBeAssignedAsExecutor() {
        return isActive() && position != EmployeePosition.UNDEFINED;
    }

    public boolean isManager() {
        return position == EmployeePosition.MANAGER;
    }
}
