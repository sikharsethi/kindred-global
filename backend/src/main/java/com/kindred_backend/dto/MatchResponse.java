package com.kindred_backend.dto;

import java.time.Instant;

public record MatchResponse(
        Long matchId,
        UserResponse partner,
        Integer compatibilityScore,
        Instant matchedAt
) {}