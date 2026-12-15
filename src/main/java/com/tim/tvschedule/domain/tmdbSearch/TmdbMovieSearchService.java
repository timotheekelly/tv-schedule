package com.tim.tvschedule.domain.tmdbSearch;

import com.tim.tvschedule.application.ingestion.dto.TmdbMovieSearchResponse;
import com.tim.tvschedule.application.ingestion.mapper.TmdbMovieSearchResponseMapper;
import com.tim.tvschedule.domain.program.model.StreamingAvailability;
import com.tim.tvschedule.infrastructure.tmdb.client.TmdbClient;
import com.tim.tvschedule.infrastructure.tmdb.model.details.movie.TmdbMovieDetailsApiResult;
import com.tim.tvschedule.infrastructure.tmdb.model.providers.ProgramWatchProviders;
import com.tim.tvschedule.infrastructure.tmdb.model.search.movie.TmdbMovieSearchResult;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Semaphore;


@Service
public class TmdbMovieSearchService {

    private final TmdbClient tmdbClient;
    private final TmdbMovieSearchResponseMapper mapper;
    private final String DEFAULT_REGION = "GB";
    private final ExecutorService tmdbExecutor;
    private final Semaphore providerSemaphore = new Semaphore(5);


    public TmdbMovieSearchService(
            TmdbClient tmdbClient,
            TmdbMovieSearchResponseMapper mapper, ExecutorService tmdbExecutor
    ) {
        this.tmdbClient = tmdbClient;
        this.mapper = mapper;
        this.tmdbExecutor = tmdbExecutor;
    }

    public List<TmdbMovieSearchResult> searchMovies(String query) {
        return tmdbClient.searchMovies(query);
    }

    public List<TmdbMovieSearchResponse> enrichMovies(
            List<TmdbMovieSearchResult> movies
    ) {
        List<CompletableFuture<TmdbMovieSearchResponse>> futures =
                movies.stream()
                        .map(movie -> CompletableFuture.supplyAsync(
                                () -> enrichMovie(movie),
                                tmdbExecutor
                        ))
                        .toList();

        return futures.stream()
                .map(CompletableFuture::join)
                .toList();
    }

    private TmdbMovieSearchResponse enrichMovie(
            TmdbMovieSearchResult movie
    ) {
        try {
            providerSemaphore.acquire();

            try {
                ProgramWatchProviders providers =
                        tmdbClient.getMovieWatchProviders(movie.tmdbId());

                List<StreamingAvailability> availability =
                        mapper.toStreamingAvailability(
                                providers,
                                DEFAULT_REGION
                        );

                return mapper.toResponse(movie, availability);

            } finally {
                providerSemaphore.release();
            }

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new IllegalStateException(
                    "Movie enrichment interrupted", e
            );
        }
    }

    public TmdbMovieDetailsApiResult getMovieDetails(Long tmdbId) {
        return tmdbClient.getMovieDetails(tmdbId);
    }

}