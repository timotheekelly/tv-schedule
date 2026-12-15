package com.tim.tvschedule.application.ingestion.mapper;

import com.tim.tvschedule.application.ingestion.dto.TmdbMovieSearchResponse;
import com.tim.tvschedule.application.tmdb.TmdbImageUrlBuilder;
import com.tim.tvschedule.domain.program.model.MediaType;
import com.tim.tvschedule.domain.program.model.StreamingAvailability;
import com.tim.tvschedule.domain.program.model.StreamingProvider;
import com.tim.tvschedule.infrastructure.tmdb.model.providers.ProgramWatchProviders;
import com.tim.tvschedule.infrastructure.tmdb.model.search.movie.TmdbMovieSearchResult;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.util.List;

@Component
public class TmdbMovieSearchResponseMapper {

    TmdbImageUrlBuilder tmdbImageUrlBuilder;

    TmdbMovieSearchResponseMapper(TmdbImageUrlBuilder tmdbImageUrlBuilder) {
        this.tmdbImageUrlBuilder = tmdbImageUrlBuilder;
    }

    public TmdbMovieSearchResponse toResponse(
            TmdbMovieSearchResult result,
            List<StreamingAvailability> providers
    ) {

        return new TmdbMovieSearchResponse(
                result.tmdbId(),
                MediaType.MOVIE.toString(),
                result.title(),
                extractReleaseYear(result.releaseYear()),
                result.overview(),
                null,
                null,
                result.overview(),
                providers,
                tmdbImageUrlBuilder.buildPosterUrl(result.posterPath()),
                tmdbImageUrlBuilder.buildBackdropUrl(result.backdropPath())
        );
    }

    public List<StreamingAvailability> toStreamingAvailability(
            ProgramWatchProviders response,
            String region
    ) {
        if (response == null || response.results() == null) {
            return List.of();
        }

        ProgramWatchProviders.CountryProviders country =
                response.results().get(region);

        if (country == null) {
            return List.of(new StreamingAvailability(
                    region,
                    List.of(),
                    null,
                    Instant.now()
            ));
        }

        List<StreamingProvider> providers = country.flatrate() == null
                ? List.of()
                : country.flatrate()
                .stream()
                .map(this::toStreamingProvider)
                .toList();

        return List.of(new StreamingAvailability(
                region,
                providers,
                country.link(),
                Instant.now()
        ));
    }

    private StreamingProvider toStreamingProvider(
            ProgramWatchProviders.WatchProvider provider
    ) {
        return new StreamingProvider(
                provider.providerId(),
                provider.providerName(),
                tmdbImageUrlBuilder.buildProviderUrl(provider.logoPath())
        );
    }

    private Integer extractReleaseYear(
            String releaseDate
    ) {

        if (releaseDate == null || releaseDate.isBlank()) {
            return null;
        }

        try {
            return Integer.parseInt(releaseDate.substring(0, 4));
        } catch (Exception e) {
            return null;
        }
    }
}