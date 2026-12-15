package com.tim.tvschedule.application.ingestion.dto;

import com.tim.tvschedule.domain.program.model.StreamingAvailability;

import java.util.List;

public record TmdbTvShowSearchResponse(
        Long tmdbId,
        String mediaTye,
        String title,
        Integer releaseYear,
        String description,
        List<String> genres,
        String tagline,
        String overview,
        List<StreamingAvailability> streamingOptions,
        String posterUrl,
        String backdropUrl
) {
}