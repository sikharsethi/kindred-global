package com.kindred_backend.controller;

import com.kindred_backend.dto.ChatMessageRequest;
import com.kindred_backend.dto.ChatMessageResponse;
import com.kindred_backend.service.ChatService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/messages")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
public class ChatController {

    private final ChatService chatService;
    private final SimpMessagingTemplate messagingTemplate;

    // Real-time WebSocket handler: clients send to /app/chat.send
    @MessageMapping("/chat.send")
    public void sendLiveMessage(@Valid ChatMessageRequest request) {
        ChatMessageResponse saved = chatService.saveMessage(request);
        messagingTemplate.convertAndSend("/topic/matches/" + request.matchId(), saved);
    }

    // REST fallback to send a message (also broadcasts live to any WebSocket subscriber)
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ChatMessageResponse sendMessageRest(@Valid @RequestBody ChatMessageRequest request) {
        ChatMessageResponse saved = chatService.saveMessage(request);
        messagingTemplate.convertAndSend("/topic/matches/" + request.matchId(), saved);
        return saved;
    }

    // REST endpoint to load full chat history when opening a conversation
    @GetMapping("/{matchId}")
    public List<ChatMessageResponse> getHistory(@PathVariable Long matchId) {
        return chatService.getMessageHistory(matchId);
    }
}