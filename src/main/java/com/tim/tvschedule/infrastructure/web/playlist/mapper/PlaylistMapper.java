package com.tim.tvschedule.infrastructure.web.playlist.mapper;

import com.tim.tvschedule.domain.playlist.model.Playlist;
import com.tim.tvschedule.infrastructure.web.playlist.dto.response.PlaylistResponse;
import org.bson.types.ObjectId;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class PlaylistMapper {

    public PlaylistResponse toResponse(Playlist playlist) {
        return new PlaylistResponse(
                playlist.getId().toHexString(),
                playlist.getName(),
                playlist.getDescription(),
                null,
                playlist.getCreator(),
                playlist.getProgramIds()
                        .stream()
                        .map(ObjectId::toHexString)
                        .toList()
        );
    }

    public List<PlaylistResponse> toResponse(List<Playlist> playlist) {
        return playlist.stream()
                .map(this::toResponse)
                .toList();
    }
}