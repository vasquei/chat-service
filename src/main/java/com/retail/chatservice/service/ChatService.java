package com.retail.chatservice.service;

import com.retail.chatservice.model.ChatMessageRequest;
import com.retail.chatservice.model.ChatMessageResponse;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class ChatService {

    public ChatMessageResponse processMessage(ChatMessageRequest request) {

        // CPU work (autoscaling demo)
        long end = System.currentTimeMillis() + 300;
        while (System.currentTimeMillis() < end) {}

        String sessionId = request.getSessionId();
        if (sessionId == null || sessionId.isEmpty()) {
            sessionId = UUID.randomUUID().toString();
        }

        return new ChatMessageResponse(
                "OXO Bot 🤖: You said -> " + request.getMessage(),
                sessionId
        );
    }
}
