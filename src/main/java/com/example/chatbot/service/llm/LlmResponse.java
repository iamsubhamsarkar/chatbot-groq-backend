package com.example.chatbot.service.llm;

import java.util.List;

// This is a placeholder record representing the response from the external LLM.
// The structure may vary depending on the actual LLM provider. This example
// mimics a common structure found in APIs like OpenAI's.
public record LlmResponse(List<Choice> choices) {
    public record Choice(Message message) {}
    public record Message(String role, String content) {}

    public String getFirstChoiceContent() {
        if (choices == null || choices.isEmpty() || choices.get(0).message() == null) {
            return "";
        }
        return choices.get(0).message().content();
    }
}
