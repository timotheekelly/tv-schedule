package com.tim.tvschedule.infrastructure.web.dto;

import com.tim.tvschedule.domain.schedule.model.ScheduleSlotType;

public record ScheduleEntryResponse(
        ScheduleSlotType slotType,
        ProgramContentResponse content
) {
}