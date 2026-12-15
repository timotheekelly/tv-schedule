package com.tim.tvschedule.domain.library.service;

import com.tim.tvschedule.application.ingestion.dto.TmdbMovieSearchResponse;
import com.tim.tvschedule.infrastructure.web.dto.ProgramContentResponse;
import com.tim.tvschedule.infrastructure.web.mapper.ProgramContentResponseMapper;
import com.tim.tvschedule.domain.tmdbSearch.TmdbMovieSearchService;
import com.tim.tvschedule.domain.tmdbSearch.TmdbTvShowSearchService;
import com.tim.tvschedule.domain.program.model.MediaType;
import com.tim.tvschedule.domain.program.model.Program;
import com.tim.tvschedule.domain.program.repository.ProgramRepository;
import com.tim.tvschedule.infrastructure.tmdb.model.search.movie.TmdbMovieSearchResult;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@Service
public class LibrarySearchService {

    private final ProgramRepository programRepository;
    private final TmdbMovieSearchService tmdbMovieSearchService;
    private final TmdbTvShowSearchService tmdbTvShowSearchService;
    private final ProgramContentResponseMapper mapper;

    LibrarySearchService(ProgramRepository programRepository,
                         TmdbMovieSearchService tmdbMovieSearchService,
                         TmdbTvShowSearchService tmdbTvShowSearchService,
                         ProgramContentResponseMapper mapper)
    {
        this.programRepository = programRepository;
        this.tmdbMovieSearchService = tmdbMovieSearchService;
        this.tmdbTvShowSearchService = tmdbTvShowSearchService;
        this.mapper = mapper;
    }

    public List<ProgramContentResponse> librarySearch(
            MediaType mediaType, String query) {

        System.out.println("Searching DB: " + query);
        // Search local database
        List<Program> programs = programRepository.findByTitle(mediaType, query);

        System.out.println("DB returned count: " + programs.size());

        Set<Long> existingTmdbIds = programs.stream()
                .map(Program::tmdbId)
                .collect(Collectors.toSet());

        System.out.println("Searching TMDB: " + query);
        // Search TMDB and exclude already retrieved programs
        List<ProgramContentResponse> tmdbPrograms = switch (mediaType) {
            case MOVIE -> {
                List<TmdbMovieSearchResult> movies =
                        tmdbMovieSearchService.searchMovies(query)
                                .stream()
                                .filter(movie -> !existingTmdbIds.contains(movie.tmdbId()))
                                .toList();

                List<Long> tmdbIds = movies.stream()
                        .map(TmdbMovieSearchResult::tmdbId)
                        .toList();

                List<Program> cachedPrograms =
                        programRepository.findByMediaTypeAndTmdbIdIn(
                                MediaType.MOVIE,
                                tmdbIds
                        );

                Set<Long> cachedTmdbIds = cachedPrograms.stream()
                        .map(Program::tmdbId)
                        .collect(Collectors.toSet());

                List<TmdbMovieSearchResult> uncachedMovies = movies.stream()
                        .filter(movie -> !cachedTmdbIds.contains(movie.tmdbId()))
                        .toList();

                List<TmdbMovieSearchResponse> enrichedMovies =
                        tmdbMovieSearchService.enrichMovies(uncachedMovies);

                List<Program> newPrograms = enrichedMovies.stream()
                        .map(mapper::toProgramFromTmdbMovie)
                        .toList();

                programRepository.upsertAll(newPrograms);

                yield Stream.concat(
                        mapper.toProgramContentResponseFromPrograms(cachedPrograms)
                                .stream(),
                        enrichedMovies.stream()
                                .map(mapper::toProgramContentResponseFromTmdbMovies)
                ).toList();
            }
            case TV_SHOW -> tmdbTvShowSearchService.searchTvShows(query)
                    .stream()
                    .filter(show -> !existingTmdbIds.contains(show.tmdbId()))
                    .map(mapper::toProgramContentResponseFromTmdbShow)
                    .toList();
        };

        System.out.println("TMDB returned: " + tmdbPrograms.size());

        return Stream.concat(
                mapper.toProgramContentResponseFromPrograms(programs).stream(),
                tmdbPrograms.stream()
        ).toList();
    }
}
