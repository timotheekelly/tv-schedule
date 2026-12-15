package com.tim.tvschedule.infrastructure.web.controller;

import com.tim.tvschedule.infrastructure.web.dto.ScheduleResponse;
import com.tim.tvschedule.domain.schedule.service.ScheduleService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/schedules")
public class ScheduleController {

    private final ScheduleService scheduleService;

    public ScheduleController(ScheduleService scheduleService) {
        this.scheduleService = scheduleService;
    }

    @GetMapping
    public ResponseEntity<ScheduleResponse> getSchedule() {
        return scheduleService.getSchedule()
                .map(ScheduleResponse::from)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.noContent().build());
    }

//    @GetMapping
//    public List<ScheduleResponse> getSchedules() {
//        return Collections.singletonList(ScheduleResponse.from(scheduleService.getSchedule(1)));
//    }

//    @PostMapping("/create/{prompt}")
//    public List<Program> createSchedule(@PathVariable String prompt) {
//        return scheduleService.createSchedule(prompt);
//    }
}