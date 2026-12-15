package com.tim.tvschedule.infrastructure.web.dto;

import com.tim.tvschedule.domain.program.model.StreamingAvailability;

import java.util.List;

public record MovieResponse(
        String id,
        Long tmdbId,
        String mediaType,
        String title,
        Integer releaseYear,
        List<String> genres,
        String tagline,
        String overview,
        List<StreamingAvailability> streamingOptions,
        String poster,
        String backdrop,
        Integer runtime

) implements ProgramContentResponse {
}
