package com.kindred_backend.service;

import com.kindred_backend.dto.ChatMessageRequest;
import com.kindred_backend.dto.ChatMessageResponse;
import com.kindred_backend.entity.Match;
import com.kindred_backend.entity.Message;
import com.kindred_backend.entity.User;
import com.kindred_backend.repository.MatchRepository;
import com.kindred_backend.repository.MessageRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ChatService {

    private final MatchRepository matchRepository;
    private final MessageRepository messageRepository;
    private final UserService userService;

    @Transactional
    public ChatMessageResponse saveMessage(ChatMessageRequest req) {
        Match match = matchRepository.findById(req.matchId())
                .orElseThrow(() -> new IllegalArgumentException("Match not found: " + req.matchId()));

        User sender = userService.getEntityById(req.senderId());

        boolean isParticipant = match.getUserA().getId().equals(sender.getId())
                || match.getUserB().getId().equals(sender.getId());
        if (!isParticipant) {
            throw new IllegalArgumentException("User is not part of this match.");
        }

        Message saved = messageRepository.save(Message.builder()
                .match(match)
                .sender(sender)
                .content(req.content())
                .build());

        return ChatMessageResponse.from(saved);
    }

    @Transactional(readOnly = true)
    public List<ChatMessageResponse> getMessageHistory(Long matchId) {
        return messageRepository.findByMatchIdOrderBySentAtAsc(matchId).stream()
                .map(ChatMessageResponse::from)
                .toList();
    }
}