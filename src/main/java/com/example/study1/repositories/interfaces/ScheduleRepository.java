package com.example.study1.repositories.interfaces;

import com.example.study1.dto.ScheduleDto;
import com.example.study1.entity.Schedule;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ScheduleRepository extends JpaRepository<Schedule, String> {

}
