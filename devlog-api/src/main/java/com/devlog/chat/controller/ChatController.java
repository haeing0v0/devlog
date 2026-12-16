package com.devlog.chat.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.devlog.chat.dto.ChatRequest;
import com.devlog.chat.dto.ChatResponse;
import com.devlog.chat.service.ChatService;

@RestController
@RequestMapping("/api/chat")
public class ChatController {

    private final ChatService chatService;

    public ChatController(
            ChatService chatService) {

        this.chatService = chatService;
    }

    @PostMapping
    public ChatResponse chat(
            @RequestBody ChatRequest request) {

        String answer =
                chatService.chat(
                        request.getMessages(),
                        request.getCurrentPostId()
                );

        return new ChatResponse(answer);
    }
}