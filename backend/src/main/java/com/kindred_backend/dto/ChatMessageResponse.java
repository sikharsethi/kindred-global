package com.kindred_backend.dto;

import com.kindred_backend.entity.Message;
import java.time.Instant;

public record ChatMessageResponse(
        Long id,
        Long matchId,
        Long senderId,
        String senderName,
        String content,
        Instant sentAt
) {
    public static ChatMessageResponse from(Message message) {
        return new ChatMessageResponse(
                message.getId(),
                message.getMatch().getId(),
                message.getSender().getId(),
                message.getSender().getName(),
                message.getContent(),
                message.getSentAt()
        );
    }
}