package com.tim.tvschedule.infrastructure.tmdb.model.search.movie;

import com.tim.tvschedule.domain.program.model.StreamingAvailability;

import java.util.List;

public record TmdbMovieSearchResult(
        Long tmdbId,
        String mediaTye,
        String title,
        String releaseYear,
        String description,
        List<String> genres,
        String tagline,
        String overview,
        List<StreamingAvailability> streamingOptions,
        String posterPath,
        String backdropPath
) {
}