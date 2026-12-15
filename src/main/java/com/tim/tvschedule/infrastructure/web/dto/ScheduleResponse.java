package com.tim.tvschedule.infrastructure.web.dto;

import com.tim.tvschedule.domain.schedule.model.ScheduleEntry;
import com.tim.tvschedule.domain.schedule.model.Schedule;
import org.bson.types.ObjectId;

import java.time.LocalDate;
import java.util.List;

public record ScheduleResponse(
        ObjectId id,
        LocalDate weekStart,
        String prompt,
        String description,
        List<ScheduleEntry> entries
) {
    public static ScheduleResponse from(Schedule schedule) {
        return new ScheduleResponse(
                schedule.id(),
                schedule.weekStart(),
                schedule.prompt(),
                schedule.description(),
                schedule.entries()
        );
    }
}