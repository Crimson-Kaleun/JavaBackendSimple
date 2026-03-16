package com.example.study1.repositories.interfaces;

import com.example.study1.entity.ScheduleTemplate;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ScheduleTemplateRepository extends JpaRepository<ScheduleTemplate, String> {

    List<ScheduleTemplate> findByTemplateType(String templateType);
}
