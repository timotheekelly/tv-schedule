package com.tim.tvschedule.infrastructure.web.playlist.controller;

import com.tim.tvschedule.application.playlist.dto.CreatePlaylistCommand;
import com.tim.tvschedule.infrastructure.web.playlist.dto.response.PlaylistResponse;
import com.tim.tvschedule.application.playlist.service.PlaylistService;
import com.tim.tvschedule.infrastructure.web.playlist.dto.request.CreatePlaylistRequest;
import com.tim.tvschedule.infrastructure.web.playlist.mapper.PlaylistMapper;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.security.oauth2.client.authentication.OAuth2AuthenticationToken;

import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api/playlists")
public class PlaylistController {

    private final PlaylistService playlistService;
    private final PlaylistMapper playlistMapper;

    public PlaylistController(PlaylistService playlistService, PlaylistMapper playlistMapper) {
        this.playlistService = playlistService;
        this.playlistMapper = playlistMapper;
    }

    // TODO: Decouple internal user IDs from OAuth2 provider identifiers.
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public PlaylistResponse createPlaylist(
            @Valid @RequestBody CreatePlaylistRequest request,
            OAuth2AuthenticationToken authentication
    ) {
        String userId = userIdFromAuthToken(authentication);

        CreatePlaylistCommand command = new CreatePlaylistCommand(
                userId,
                request.name(),
                request.description()
        );

        return playlistMapper.toResponse(
                playlistService.createPlaylist(command)
        );
    }

    @GetMapping
    @ResponseStatus(HttpStatus.ACCEPTED)
    public List<PlaylistResponse> getAllPlaylistsForUser(OAuth2AuthenticationToken authentication) {
        return playlistMapper.toResponse(
                playlistService.getAllPlaylistsForUser(userIdFromAuthToken(authentication))
        );
    }


    // helper functions
    private String userIdFromAuthToken(OAuth2AuthenticationToken authentication) {
        return authentication.getAuthorizedClientRegistrationId()
                + ":" + authentication.getName();
    }
}
