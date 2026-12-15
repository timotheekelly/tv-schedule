package com.tim.tvschedule.infrastructure.tmdb.model.search.movie;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

public record TmdbMovieSearchApiResult(
        Long id,
        String title,
        String overview,

        @JsonProperty("genre_ids")
        List<Integer> genreIds,

        @JsonProperty("poster_path")
        String posterPath,
        @JsonProperty("backdrop_path")
        String backdropPath,

        @JsonProperty("release_date")
        String releaseDate

) {}