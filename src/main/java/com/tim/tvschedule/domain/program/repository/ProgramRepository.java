package com.tim.tvschedule.domain.program.repository;

import com.tim.tvschedule.domain.program.model.MediaType;
import com.tim.tvschedule.domain.program.model.Program;

import java.util.List;
import java.util.Optional;

public interface ProgramRepository {

    List<Program> findAll();

    List<Program> findByTitle(String title);

    List<Program> findByTitle(MediaType mediaType, String title);

    List<Program> findByType(MediaType type);

    Optional<Program> findById(String id);

    Program save(Program program);

    void saveAll(List<Program> programs);

    void upsertAll(List<Program> programs);

    List<Program> findByMediaTypeAndTmdbIdIn(
            MediaType mediaType,
            List<Long> tmdbIds
    );

    void deleteById(String id);

    void deleteAll();

    Optional<Program> findByTmdbId(Long tmdbId);
}
