package com.example.study1.repositories.interfaces;

import com.example.study1.entity.ScheduleTemplate;
import com.example.study1.entity.TemplateSlot;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalTime;
import java.util.List;

@Repository
public interface TemplateSlotRepository extends JpaRepository<TemplateSlot, String> {

    List<TemplateSlot> findByScheduleTemplateOrderByBeginTimeAsc(ScheduleTemplate template);

    // Проверка на пересечение слотов в шаблоне
    @Query("SELECT COUNT(ts) > 0 FROM TemplateSlot ts " +
            "WHERE ts.scheduleTemplate.id = :templateId " +
            "AND ((ts.beginTime BETWEEN :beginTime AND :endTime) " +
            "OR (ts.endTime BETWEEN :beginTime AND :endTime) " +
            "OR (:beginTime BETWEEN ts.beginTime AND ts.endTime))")
    boolean existsOverlappingSlot(@Param("templateId") String templateId,
                                  @Param("beginTime") LocalTime beginTime,
                                  @Param("endTime") LocalTime endTime);
}
