package com.tim.tvschedule.infrastructure.web.mapper;

import com.tim.tvschedule.application.ingestion.dto.TmdbMovieSearchResponse;
import com.tim.tvschedule.application.ingestion.dto.TmdbTvShowSearchResponse;
import com.tim.tvschedule.infrastructure.web.dto.MovieResponse;
import com.tim.tvschedule.infrastructure.web.dto.ProgramContentResponse;
import com.tim.tvschedule.infrastructure.web.dto.TvShowResponse;
import com.tim.tvschedule.domain.program.model.MediaType;
import com.tim.tvschedule.domain.program.model.Program;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class ProgramContentResponseMapper {

    public ProgramContentResponseMapper() {
    }

    public List<ProgramContentResponse> toProgramContentResponseFromPrograms(List<Program> programs) {
        return programs.stream()
                .map(this::toProgramContentResponse)
                .toList();
    }

    public ProgramContentResponse toProgramContentResponse(Program content) {
        return switch (content.mediaType()) {
            case MediaType.MOVIE -> toMovieResponse(content);
            case MediaType.TV_SHOW -> toTvShowResponse(content);
            default -> throw new IllegalStateException("Unexpected value: " + content);
        };
    }

    private MovieResponse toMovieResponse(Program movie) {
        return new MovieResponse(
                movie.id().toHexString(),
                movie.tmdbId(),
                movie.mediaType().toString(),
                movie.title(),
                movie.releaseYear(),
                movie.genres(),
                movie.tagline(),
                movie.overview(),
                movie.streamingOptions(),
                movie.posterUrl(),
                movie.backdropUrl(),
                movie.runtimeMinutes()
        );
    }

    private TvShowResponse toTvShowResponse(Program tvShow) {
        return new TvShowResponse(
                tvShow.id().toHexString(),
                tvShow.mediaType().toString(),
                tvShow.title(),
                tvShow.releaseYear(),
                tvShow.genres(),
                tvShow.tagline(),
                tvShow.overview(),
                null,
                tvShow.posterUrl(),
                tvShow.backdropUrl()
        );
    }

    public List<ProgramContentResponse> toProgramContentResponseFromTmdbMovies(List<TmdbMovieSearchResponse> programs) {
        return programs.stream()
                .map(this::toProgramContentResponseFromTmdbMovies)
                .toList();
    }

    public ProgramContentResponse toProgramContentResponseFromTmdbMovies(TmdbMovieSearchResponse content) {
        return toMovieResponseFromTmdbMovie(content);
    }

    private ProgramContentResponse toMovieResponseFromTmdbMovie(TmdbMovieSearchResponse movie) {
        return new MovieResponse(
                null,
                movie.tmdbId(),
                MediaType.MOVIE.toString(),
                movie.title(),
                movie.releaseYear(),
                movie.genres(),
                movie.tagline(),
                movie.overview(),
                movie.streamingOptions(),
                movie.posterUrl(),
                movie.backdropUrl(),
                null
        );
    }

    public List<ProgramContentResponse> toProgramContentResponseFromTmdbShows(List<TmdbTvShowSearchResponse> programs) {
        return programs.stream()
                .map(this::toProgramContentResponseFromTmdbShow)
                .toList();
    }

    public ProgramContentResponse toProgramContentResponseFromTmdbShow(TmdbTvShowSearchResponse content) {
        return toTvShowResponseFromTmdbShow(content);
    }

    private TvShowResponse toTvShowResponseFromTmdbShow(TmdbTvShowSearchResponse tvShow) {
        return new TvShowResponse(
                tvShow.tmdbId().toString(),
                MediaType.TV_SHOW.toString(),
                tvShow.title(),
                tvShow.releaseYear(),
                tvShow.genres(),
                tvShow.tagline(),
                tvShow.overview(),
                tvShow.streamingOptions(),
                tvShow.posterUrl(),
                tvShow.backdropUrl()
        );
    }

    public Program toProgramFromTmdbMovie(TmdbMovieSearchResponse movie) {
        return new Program(
                null,
                movie.tmdbId(),
                MediaType.MOVIE,
                movie.title(),
                movie.releaseYear(),
                movie.genres(),
                movie.tagline(),
                movie.overview(),
                movie.streamingOptions(),
                movie.posterUrl(),
                movie.backdropUrl(),
                null
        );
    }
}
