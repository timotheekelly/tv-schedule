package com.tim.tvschedule.application.user.dto;

public record AuthenticateUserCommand(
        String issuer,
        String subject,
        String email,
        String displayName,
        String pictureUrl
) {}