package com.kindred_backend.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record ChatMessageRequest(
        @NotNull Long matchId,
        @NotNull Long senderId,
        @NotBlank String content
) {}