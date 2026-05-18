package com.example.chatbot.service;

import com.example.chatbot.dto.ChatRequest;
import com.example.chatbot.exception.LlmApiException;
import com.example.chatbot.service.llm.LlmRequest;
import com.example.chatbot.service.llm.LlmResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.HttpServerErrorException;
import org.springframework.web.client.RestClient;

import java.util.List;

@Service
public class AiChatService {

    private final RestClient restClient;

    private static final String SYSTEM_CONTEXT = "Act as a helpful technical assistant. Keep your answers concise.";
    private static final String GROQ_API_URL = "https://api.groq.com/openai/v1/chat/completions";
    private static final String LLM_MODEL = "llama-3.3-70b-versatile";

    public AiChatService(RestClient.Builder restClientBuilder, @Value("${llm.api.key}") String llmApiKey) {
        this.restClient = restClientBuilder
                .baseUrl(GROQ_API_URL)
                .defaultHeader("Authorization", "Bearer " + llmApiKey)
                .build();
    }

    public String getAiResponse(ChatRequest chatRequest) {
        LlmRequest.Message systemMessage = new LlmRequest.Message("system", SYSTEM_CONTEXT);
        LlmRequest.Message userMessage = new LlmRequest.Message("user", chatRequest.getUserMessage());

        LlmRequest llmRequest = new LlmRequest(LLM_MODEL, List.of(systemMessage, userMessage));

        try {
            LlmResponse llmResponse = restClient.post()
                    .body(llmRequest)
                    .retrieve()
                    .body(LlmResponse.class);

            if (llmResponse == null) {
                throw new LlmApiException("Received an empty or null response from the LLM API.");
            }

            return llmResponse.getFirstChoiceContent();

        } catch (HttpClientErrorException | HttpServerErrorException e) {
            // Log the exact error from the API for debugging rate limits or auth issues
            // In a real app, use a proper logger like SLF4J
            System.err.println("LLM API Error: " + e.getResponseBodyAsString());
            throw new LlmApiException("Failed to communicate with the LLM service due to client/server error.", e);
        }
    }
}
