package com.tim.tvschedule.application.playlist.dto;

public record CreatePlaylistCommand(
        String userId,
        String name,
        String description
) {}