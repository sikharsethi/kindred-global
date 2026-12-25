package com.kindred_backend.repository;

import com.kindred_backend.entity.Swipe;
import com.kindred_backend.entity.SwipeAction;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface SwipeRepository extends JpaRepository<Swipe, Long> {
    Optional<Swipe> findBySwiperIdAndTargetId(Long swiperId, Long targetId);
    boolean existsBySwiperIdAndTargetIdAndActionIn(Long swiperId, Long targetId, List<SwipeAction> actions);
}