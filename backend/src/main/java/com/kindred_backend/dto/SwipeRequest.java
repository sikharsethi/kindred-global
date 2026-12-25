package com.kindred_backend.dto;

import com.kindred_backend.entity.SwipeAction;
import jakarta.validation.constraints.NotNull;

public record SwipeRequest(
        @NotNull Long swiperId,
        @NotNull Long targetId,
        @NotNull SwipeAction action
) {}