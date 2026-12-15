package com.tim.tvschedule.domain.user.model;

import java.time.Instant;

public record AuthIdentity(
        String issuer,
        String subject,
        Instant linkedAt
) {}