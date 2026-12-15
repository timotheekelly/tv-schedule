package com.tim.tvschedule.infrastructure.web.playlist.dto.response;

import com.tim.tvschedule.domain.playlist.model.PlaylistCreator;

import java.time.Instant;
import java.util.List;

public record PlaylistResponse(
        String id,
        PlaylistCreator creator,
        Instant createdAt,
        Instant updatedAt,
        String name,
        String description,
        List<String> programIds
) {}