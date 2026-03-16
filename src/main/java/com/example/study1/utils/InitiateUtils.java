package com.example.study1.utils;

import com.example.study1.dto.CreateScheduleRequest;
import com.example.study1.dto.ScheduleDto;
import com.example.study1.entity.Schedule;
import com.example.study1.services.interfaces.AppService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Service;

import java.time.OffsetDateTime;
import java.util.List;

@Service
public class InitiateUtils implements CommandLineRunner {

    private final AppService appService;

    public InitiateUtils (AppService appService) {//незабываем конструктор для внедрения
        this.appService = appService;
    }

    @Override
    public void run(String... args) throws Exception {
        System.out.println("run");

        CreateScheduleRequest schedule = new CreateScheduleRequest();
        schedule.setScheduleName("Tom");
        schedule.setScheduleTags(List.of("Tag1", "Tag2"));
        appService.createSchedule(schedule);

    }
}
