package com.bot.ai.chatbot.controller;

import com.bot.ai.chatbot.service.ChatService;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin(origins = "*")
public class ChatController {

    private final ChatService chatService;

    public ChatController(ChatService chatService) {
        this.chatService = chatService;
    }

    @GetMapping("/chat")
    public String chat(@RequestParam String message, @RequestParam String chatId) {
        return chatService.getResponse(message, chatId);
    }
}