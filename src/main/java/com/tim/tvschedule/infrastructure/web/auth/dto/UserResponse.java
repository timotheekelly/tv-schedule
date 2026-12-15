package com.tim.tvschedule.infrastructure.web.auth.dto;

public record UserResponse(
        String id,
        String email,
        String username,
        String displayName,
        String pictureUrl
) {}
