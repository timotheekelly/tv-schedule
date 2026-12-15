package com.tim.tvschedule.domain.schedule.model;

import com.tim.tvschedule.domain.program.model.Program;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.DayOfWeek;

@Document("schedule_entries")
public record ScheduleEntry(
        @Id String id,
        DayOfWeek day,
        ScheduleSlotType slotType,
        Program content
) {
    public ScheduleEntry(DayOfWeek day, ScheduleSlotType slotType, Program content) {
        this(day + "-" + slotType, day, slotType, content);
    }
}