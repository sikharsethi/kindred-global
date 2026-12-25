package com.kindred_backend.repository;

import com.kindred_backend.entity.Match;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;

public interface MatchRepository extends JpaRepository<Match, Long> {
    @Query("SELECT m FROM Match m WHERE m.userA.id = :userId OR m.userB.id = :userId ORDER BY m.matchedAt DESC")
    List<Match> findAllByUserId(@Param("userId") Long userId);
}