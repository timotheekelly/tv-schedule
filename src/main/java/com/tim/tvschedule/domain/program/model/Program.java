package com.tim.tvschedule.domain.program.model;

import org.bson.types.ObjectId;
import org.springframework.data.annotation.Id;

import java.util.List;

public record Program(
        @Id
        ObjectId id,
        Long tmdbId,
        MediaType mediaType,
        String title,
        Integer releaseYear,
        List<String> genres,
        String tagline,
        String overview,
        List<StreamingAvailability> streamingOptions,
        String posterUrl,
        String backdropUrl,
        Integer runtimeMinutes
) {
}