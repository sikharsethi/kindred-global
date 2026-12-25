package com.kindred_backend.controller;

import com.kindred_backend.dto.MatchResponse;
import com.kindred_backend.dto.SwipeRequest;
import com.kindred_backend.dto.SwipeResponse;
import com.kindred_backend.dto.UserResponse;
import com.kindred_backend.service.MatchmakingService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
public class MatchmakingController {

    private final MatchmakingService matchmakingService;

    @GetMapping("/discover/{userId}")
    public List<UserResponse> getDiscoveryDeck(
            @PathVariable Long userId,
            @RequestParam(required = false) String region
    ) {
        return matchmakingService.getDiscoveryDeck(userId, region);
    }

    @PostMapping("/swipes")
    public SwipeResponse swipe(@Valid @RequestBody SwipeRequest request) {
        return matchmakingService.recordSwipe(request);
    }

    @GetMapping("/matches/{userId}")
    public List<MatchResponse> getMatches(@PathVariable Long userId) {
        return matchmakingService.getMatches(userId);
    }
}