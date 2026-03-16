package com.example.study1.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.time.OffsetDateTime;
import java.util.Arrays;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "schedules")
@Data
@Getter
@Setter
public class Schedule {

    @Id
    @Column
    private String id;

    @Column(name = "schedule_name")
    private String scheduleName;

    @Column(name = "schedule_tags")
    private String scheduleTags;

    @Column(name = "creation_date", nullable = false)
    private OffsetDateTime creationDate;

    @PrePersist
    void generateId(){
        if (id == null) {
            id = UUID.randomUUID().toString().replace("-", "");
        }
    }

    public String getNewId() {
        return UUID.randomUUID().toString().replace("-", "");
    }

    public List<String> getTagsList() {
        if (scheduleTags == null || scheduleTags.isEmpty()) {
            return List.of();
        }
        return Arrays.asList(scheduleTags.split(","));
    }

    public void setTagsList(List<String> tags) {
        if (tags == null || tags.isEmpty()) {
            this.scheduleTags = null;
        }
        else {
            this.scheduleTags = String.join(",", tags);
        }
    }

}
