package com.kindred_backend.dto;

public record SwipeResponse(
        boolean matched,
        Long matchId,
        Integer compatibilityScore,
        String message
) {}