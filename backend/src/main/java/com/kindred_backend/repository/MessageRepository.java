package com.kindred_backend.repository;

import com.kindred_backend.entity.Message;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface MessageRepository extends JpaRepository<Message, Long> {
    List<Message> findByMatchIdOrderBySentAtAsc(Long matchId);
}