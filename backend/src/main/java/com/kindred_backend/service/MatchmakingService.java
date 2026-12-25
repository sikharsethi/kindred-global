package com.kindred_backend.service;

import com.kindred_backend.dto.MatchResponse;
import com.kindred_backend.dto.SwipeRequest;
import com.kindred_backend.dto.SwipeResponse;
import com.kindred_backend.dto.UserResponse;
import com.kindred_backend.entity.Match;
import com.kindred_backend.entity.Swipe;
import com.kindred_backend.entity.SwipeAction;
import com.kindred_backend.entity.User;
import com.kindred_backend.repository.MatchRepository;
import com.kindred_backend.repository.SwipeRepository;
import com.kindred_backend.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Comparator;
import java.util.List;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class MatchmakingService {

    private final UserService userService;
    private final UserRepository userRepository;
    private final SwipeRepository swipeRepository;
    private final MatchRepository matchRepository;

    @Transactional(readOnly = true)
    public List<UserResponse> getDiscoveryDeck(Long userId, String region) {
        User current = userService.getEntityById(userId);
        List<User> candidates = (region != null && !region.isBlank() && !region.equalsIgnoreCase("ALL"))
                ? userRepository.findByRegionIgnoreCase(region)
                : userRepository.findAll();

        return candidates.stream()
                .filter(u -> !u.getId().equals(userId))
                .filter(u -> swipeRepository.findBySwiperIdAndTargetId(userId, u.getId()).isEmpty())
                .map(u -> UserResponse.from(u, calculateCompatibility(current, u)))
                .sorted(Comparator.comparing(UserResponse::compatibilityScore).reversed())
                .toList();
    }

    @Transactional
    public SwipeResponse recordSwipe(SwipeRequest req) {
        if (req.swiperId().equals(req.targetId())) {
            throw new IllegalArgumentException("You cannot swipe on yourself.");
        }

        User swiper = userService.getEntityById(req.swiperId());
        User target = userService.getEntityById(req.targetId());

        if (swipeRepository.findBySwiperIdAndTargetId(swiper.getId(), target.getId()).isPresent()) {
            return new SwipeResponse(false, null, null, "Already swiped on this profile.");
        }

        swipeRepository.save(Swipe.builder()
                .swiper(swiper)
                .target(target)
                .action(req.action())
                .build());

        if (req.action() == SwipeAction.PASS) {
            return new SwipeResponse(false, null, null, "Passed.");
        }

        boolean isMutual = swipeRepository.existsBySwiperIdAndTargetIdAndActionIn(
                target.getId(),
                swiper.getId(),
                List.of(SwipeAction.LIKE, SwipeAction.SUPER_CONNECT)
        );

        if (!isMutual) {
            return new SwipeResponse(false, null, null, "Swipe recorded.");
        }

        // Always store smaller ID in userA to enforce unique unordered pairs
        User userA = swiper.getId() < target.getId() ? swiper : target;
        User userB = swiper.getId() < target.getId() ? target : swiper;
        int score = calculateCompatibility(userA, userB);

        Match match = matchRepository.save(Match.builder()
                .userA(userA)
                .userB(userB)
                .compatibilityScore(score)
                .build());

        return new SwipeResponse(true, match.getId(), score, "It's a global match!");
    }

    @Transactional(readOnly = true)
    public List<MatchResponse> getMatches(Long userId) {
        return matchRepository.findAllByUserId(userId).stream()
                .map(m -> {
                    User partner = m.getUserA().getId().equals(userId) ? m.getUserB() : m.getUserA();
                    return new MatchResponse(
                            m.getId(),
                            UserResponse.from(partner, m.getCompatibilityScore()),
                            m.getCompatibilityScore(),
                            m.getMatchedAt()
                    );
                })
                .toList();
    }

    private int calculateCompatibility(User a, User b) {
        int score = 50;

        if (a.getConnectionGoal().equalsIgnoreCase(b.getConnectionGoal())) {
            score += 20;
        }

        Set<String> interestsA = a.getInterests();
        Set<String> interestsB = b.getInterests();
        long shared = interestsA.stream().filter(interestsB::contains).count();
        score += (int) Math.min(shared * 8, 24);

        if (a.getLearningLanguage() != null && a.getLearningLanguage().equalsIgnoreCase(b.getNativeLanguage())) {
            score += 6;
        }

        return Math.min(score, 100);
    }
}