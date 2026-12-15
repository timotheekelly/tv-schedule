package com.tim.tvschedule.infrastructure.web.playlist.mapper;

import com.tim.tvschedule.domain.playlist.model.Playlist;
import com.tim.tvschedule.infrastructure.web.playlist.dto.response.PlaylistResponse;
import org.bson.types.ObjectId;
import org.springframework.stereotype.Component;

@Component
public class PlaylistMapper {

    public PlaylistResponse toResponse(Playlist playlist) {
        return new PlaylistResponse(
                playlist.getId().toHexString(),
                playlist.getCreator(),
                playlist.getCreatedAt(),
                playlist.getUpdatedAt(),
                playlist.getName(),
                playlist.getDescription(),
                playlist.getProgramIds()
                        .stream()
                        .map(ObjectId::toHexString)
                        .toList()
        );
    }
}