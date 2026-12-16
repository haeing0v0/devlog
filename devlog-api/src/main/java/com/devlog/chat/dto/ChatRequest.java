package com.devlog.chat.dto;

import java.util.List;

public class ChatRequest {

    private List<ChatMessage> messages;

    private Long currentPostId;

    public List<ChatMessage> getMessages() {
        return messages;
    }

    public void setMessages(
            List<ChatMessage> messages) {

        this.messages = messages;
    }

    public Long getCurrentPostId() {
        return currentPostId;
    }

    public void setCurrentPostId(
            Long currentPostId) {

        this.currentPostId = currentPostId;
    }
}