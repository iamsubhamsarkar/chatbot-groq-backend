package com.example.chatbot.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class ChatRequest {

    @NotBlank(message = "User message cannot be blank.")
    @Size(min = 1, max = 2000, message = "User message must be between 1 and 2000 characters.")
    private String userMessage;
}
