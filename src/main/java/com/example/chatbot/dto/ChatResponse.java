package com.example.chatbot.dto;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class ChatResponse {

    private String aiResponse;
    private Status status;
    private LocalDateTime timestamp;

    public enum Status {
        SUCCESS,
        ERROR
    }

    public ChatResponse(String aiResponse, Status status) {
        this.aiResponse = aiResponse;
        this.status = status;
        this.timestamp = LocalDateTime.now();
    }
}
