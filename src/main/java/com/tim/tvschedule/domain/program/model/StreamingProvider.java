package com.tim.tvschedule.domain.program.model;

public record StreamingProvider(
        Integer providerId,
        String providerName,
        String logoUrl
) {
}
