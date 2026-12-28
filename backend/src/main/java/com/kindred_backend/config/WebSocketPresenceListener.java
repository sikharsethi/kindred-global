package com.kindred_backend.config; // adjust package if needed

import lombok.extern.slf4j.Slf4j;
import org.springframework.context.event.EventListener;
import org.springframework.messaging.simp.stomp.StompHeaderAccessor;
import org.springframework.stereotype.Component;
import org.springframework.web.socket.messaging.SessionConnectEvent;
import org.springframework.web.socket.messaging.SessionDisconnectEvent;

import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

@Slf4j
@Component
public class WebSocketPresenceListener {

    // Maps WebSocket sessionId -> userId
    private final Map<String, Long> sessionUserMap = new ConcurrentHashMap<>();

    @EventListener
    public void handleSessionConnect(SessionConnectEvent event) {
        StompHeaderAccessor accessor = StompHeaderAccessor.wrap(event.getMessage());
        String sessionId = accessor.getSessionId();
        String userIdHeader = accessor.getFirstNativeHeader("userId");

        if (sessionId != null && userIdHeader != null) {
            try {
                Long userId = Long.parseLong(userIdHeader);
                sessionUserMap.put(sessionId, userId);
                log.info("User {} connected (session: {})", userId, sessionId);
            } catch (NumberFormatException e) {
                log.warn("Invalid userId header on connect: {}", userIdHeader);
            }
        }
    }

    @EventListener
    public void handleSessionDisconnect(SessionDisconnectEvent event) {
        String sessionId = event.getSessionId();
        Long userId = sessionUserMap.remove(sessionId);
        if (userId != null) {
            log.info("User {} disconnected (session: {})", userId, sessionId);
        }
    }

    public Set<Long> getOnlineUserIds() {
        return Set.copyOf(sessionUserMap.values());
    }
}