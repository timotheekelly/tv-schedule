package com.tim.tvschedule.application.playlist.service;

import com.tim.tvschedule.application.playlist.dto.CreatePlaylistCommand;
import com.tim.tvschedule.domain.playlist.model.Playlist;
import com.tim.tvschedule.domain.playlist.model.PlaylistCreator;
import com.tim.tvschedule.domain.playlist.repository.PlaylistRepository;
import org.bson.types.ObjectId;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PlaylistService {

    private final PlaylistRepository playlistRepository;

    PlaylistService(PlaylistRepository playlistRepository) {
        this.playlistRepository = playlistRepository;
    }

    public Playlist createPlaylist(CreatePlaylistCommand command) {
        // TODO implement user repo
//        User user = userRepository.findById(command.userId())
//                .orElseThrow(UserNotFoundException::new);
//
//        PlaylistCreator creator = new PlaylistCreator(
//                user.getId(),
//                user.getDisplayName()
//        );

        PlaylistCreator creator = new PlaylistCreator(
                null,
                null
        );

        Playlist playlist = Playlist.create(
                creator,
                command.name(),
                command.description()
        );

        return playlistRepository.save(playlist);
    }

    public Playlist getPlaylistForUser(ObjectId playlistId, String userId) {
        return playlistRepository.findByIdAndCreator_UserId(playlistId, userId);
    }

    public List<Playlist> getAllPlaylistsForUser(String userId) {
        return playlistRepository.findByCreator_UserId(userId);
    }
}
