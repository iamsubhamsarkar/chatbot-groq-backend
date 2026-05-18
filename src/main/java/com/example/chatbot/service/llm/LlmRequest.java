package com.example.chatbot.service.llm;

import java.util.List;

/**
 * Represents the request payload sent to an OpenAI-compatible LLM API like Groq.
 * This structure is based on the official OpenAI API reference.
 */
public record LlmRequest(String model, List<Message> messages) {

    /**
     * Represents a single message in the chat history.
     * @param role The role of the message author (e.g., "system", "user", "assistant").
     * @param content The content of the message.
     */
    public record Message(String role, String content) {}
}
