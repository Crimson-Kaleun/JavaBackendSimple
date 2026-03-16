package com.example.study1.repositories.interfaces;

import com.example.study1.entity.Period;
import com.example.study1.entity.Schedule;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PeriodRepository extends JpaRepository<Period, String> {

    List<Period> findByScheduleOrderByCreationDateAsc(Schedule schedule);

    @Query("SELECT COUNT(p) > 0 FROM Period p " +
            "WHERE p.schedule.id = :scheduleId " +
            "AND p.slotId = :slotId")
    boolean existsOverlappingPeriod(@Param("scheduleId") String scheduleId,
                                    @Param("slotId") String slotId);

    List<Period> findByScheduleIdOrderBySlotIdAsc(String scheduleId);
}
