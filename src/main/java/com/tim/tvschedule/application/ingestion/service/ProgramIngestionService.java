package com.tim.tvschedule.application.ingestion.service;

import com.tim.tvschedule.application.ingestion.mapper.TmdbRawProgramMapper;
import com.tim.tvschedule.infrastructure.web.dto.ProgramContentResponse;
import com.tim.tvschedule.infrastructure.web.mapper.ProgramContentResponseMapper;
import com.tim.tvschedule.domain.enrichment.model.RawMovieData;
import com.tim.tvschedule.domain.enrichment.model.RawTvShowData;
import com.tim.tvschedule.domain.program.model.MediaType;
import com.tim.tvschedule.domain.program.model.Program;
import com.tim.tvschedule.domain.program.model.StreamingAvailability;
import com.tim.tvschedule.domain.program.model.StreamingProvider;
import com.tim.tvschedule.domain.program.repository.ProgramRepository;
import com.tim.tvschedule.infrastructure.tmdb.client.TmdbClient;
import com.tim.tvschedule.infrastructure.tmdb.model.details.movie.TmdbMovieDetailsApiResult;
import com.tim.tvschedule.infrastructure.tmdb.model.details.tv.TmdbTvShowDetailsApiResult;
import com.tim.tvschedule.infrastructure.tmdb.model.providers.ProgramWatchProviders;
import org.bson.types.ObjectId;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;

@Service
public class ProgramIngestionService {

    private static final String WATCH_PROVIDER_REGION = "GB";

    private final TmdbClient tmdbClient;
    private final TmdbRawProgramMapper tmdbRawProgramMapper;
    private final ProgramRepository programRepository;
    private final ProgramContentResponseMapper programContentResponseMapper;

    public ProgramIngestionService(
            TmdbClient tmdbClient,
            TmdbRawProgramMapper tmdbRawProgramMapper,
            ProgramRepository programRepository,
            ProgramContentResponseMapper programContentResponseMapper) {
        this.tmdbClient = tmdbClient;
        this.tmdbRawProgramMapper = tmdbRawProgramMapper;
        this.programRepository = programRepository;
        this.programContentResponseMapper = programContentResponseMapper;
    }

    public ProgramContentResponse ingestMovie(Long tmdbId) {
        TmdbMovieDetailsApiResult tmdbMovie = tmdbClient.getMovieDetails(tmdbId);
        RawMovieData rawMovie = tmdbRawProgramMapper.toRawMovieData(tmdbMovie);

        Program existing = findExistingByTmdbId(rawMovie.tmdbId());
        StreamingAvailability streamingAvailability = findStreamingAvailabilityForMovie(tmdbId);

        Program movie = buildMovie(rawMovie, streamingAvailability, existing);

        return programContentResponseMapper.toProgramContentResponse(
                programRepository.save(movie)
        );
    }

    public ProgramContentResponse ingestTvShow(Long tmdbId) {
        TmdbTvShowDetailsApiResult tmdbTvShow = tmdbClient.getTvShowDetails(tmdbId);
        RawTvShowData rawTvShow = tmdbRawProgramMapper.toRawTvShowData(tmdbTvShow);

        Program existing = findExistingByTmdbId(rawTvShow.tmdbId());
        StreamingAvailability streamingAvailability = findStreamingAvailabilityForTvShow(tmdbId);

        Program tvShow = buildTvShow(rawTvShow, streamingAvailability, existing);

        return programContentResponseMapper.toProgramContentResponse(
                programRepository.save(tvShow)
        );
    }

    public Program findExistingByTmdbId(long tmdbId) {
        return null;
    }

    public void clearAllPrograms() {
        programRepository.deleteAll();
    }

    public List<StreamingProvider> findWatchProvidersForMovie(Long tmdbId) {
        return findStreamingAvailabilityForMovie(tmdbId).providers();
    }

    private StreamingAvailability findStreamingAvailabilityForMovie(Long tmdbId) {
        return toStreamingAvailability(tmdbClient.getMovieWatchProviders(tmdbId));
    }

    private StreamingAvailability findStreamingAvailabilityForTvShow(Long tmdbId) {
        return toStreamingAvailability(tmdbClient.getTvShowWatchProviders(tmdbId));
    }

    private StreamingAvailability toStreamingAvailability(ProgramWatchProviders response) {
        if (response == null || response.results() == null) {
            return new StreamingAvailability(WATCH_PROVIDER_REGION, List.of(), null, Instant.now());
        }

        ProgramWatchProviders.CountryProviders regionProviders = response.results().get(WATCH_PROVIDER_REGION);

        if (regionProviders == null) {
            return new StreamingAvailability(WATCH_PROVIDER_REGION, List.of(), null, Instant.now());
        }

        List<StreamingProvider> providers = regionProviders.flatrate() != null
                ? regionProviders.flatrate().stream().map(this::toStreamingProvider).toList()
                : List.of();

        return new StreamingAvailability(WATCH_PROVIDER_REGION, providers, regionProviders.link(), Instant.now());
    }

    private StreamingProvider toStreamingProvider(ProgramWatchProviders.WatchProvider provider) {
        return new StreamingProvider(provider.providerId(), provider.providerName(), provider.logoPath());
    }

//    private Program findExistingByTmdbId(Long tmdbId) {
//        if (tmdbId == null) {
//            return null;
//        }
//
//        return programRepository.findAll().stream()
//                .filter(program -> tmdbId.equals(program.tmdbId()))
//                .findFirst()
//                .orElse(null);
//    }

    private Program buildMovie(RawMovieData rawMovie, StreamingAvailability streamingAvailability, Program existing) {
        ObjectId id = existing != null ? existing.id() : new ObjectId();

        return new Program(
                id,
                rawMovie.tmdbId(),
                MediaType.MOVIE,
                rawMovie.title(),
                rawMovie.releaseYear(),
                rawMovie.genres(),
                rawMovie.tagline(),
                rawMovie.overview(),
                null,
                rawMovie.posterPath(),
                rawMovie.backdropPath(),
                rawMovie.runtimeMinutes()
                );
    }

    private Program buildTvShow(RawTvShowData rawTvShow, StreamingAvailability streamingAvailability, Program existing) {
        ObjectId id = existing != null ? existing.id() : new ObjectId();

        return new Program(
                id,
                rawTvShow.tmdbId(),
                MediaType.TV_SHOW,
                rawTvShow.title(),
                rawTvShow.releaseYear(),
                rawTvShow.genres(),
                rawTvShow.tagline(),
                rawTvShow.overview(),
                null,
                rawTvShow.posterPath(),
                rawTvShow.backdropPath(),
                null
        );
    }


}
