package com.tim.tvschedule.infrastructure.web.dto;

public sealed interface ProgramContentResponse
        permits MovieResponse, TvShowResponse {
}