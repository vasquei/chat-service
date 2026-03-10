package com.retail.chatservice.controller;

import com.retail.chatservice.model.ChatMessageRequest;
import com.retail.chatservice.model.ChatMessageResponse;
import com.retail.chatservice.service.ChatService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/chat")
public class ChatController {

    private final ChatService chatService;

    public ChatController(ChatService chatService) {
        this.chatService = chatService;
    }

    @PostMapping
    public ChatMessageResponse chat(@RequestBody ChatMessageRequest request) {
        return chatService.processMessage(request); // ✅ correct method
    }

    @GetMapping
    public String info() {
        return "Use POST /chat";
    }
}
