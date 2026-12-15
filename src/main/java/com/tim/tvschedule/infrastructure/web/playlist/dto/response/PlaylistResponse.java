package com.tim.tvschedule.infrastructure.web.playlist.dto.response;

import com.tim.tvschedule.domain.playlist.model.PlaylistCreator;

import java.util.List;

public record PlaylistResponse(
        String id,
        String name,
        String description,
        String posterUrl,
        PlaylistCreator creator,
        List<String> programIds
) {}