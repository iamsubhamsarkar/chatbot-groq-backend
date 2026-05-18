package com.example.chatbot.exception;

import com.example.chatbot.dto.ChatResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.context.support.DefaultMessageSourceResolvable;

import java.util.stream.Collectors;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ChatResponse> handleValidationExceptions(MethodArgumentNotValidException ex) {
        String errorMessage = ex.getBindingResult().getAllErrors().stream()
                .map(DefaultMessageSourceResolvable::getDefaultMessage)
                .collect(Collectors.joining(" "));
        ChatResponse errorResponse = new ChatResponse(errorMessage, ChatResponse.Status.ERROR);
        return new ResponseEntity<>(errorResponse, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(LlmApiException.class)
    public ResponseEntity<ChatResponse> handleLlmApiException(LlmApiException ex) {
        // Log the exception details for debugging
        // log.error("LLM API Exception: {}", ex.getMessage(), ex);
        ChatResponse errorResponse = new ChatResponse("The AI service is currently unavailable. Please try again later.", ChatResponse.Status.ERROR);
        return new ResponseEntity<>(errorResponse, HttpStatus.SERVICE_UNAVAILABLE);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ChatResponse> handleGenericException(Exception ex) {
        // Log the exception details for debugging
        // log.error("An unexpected error occurred: {}", ex.getMessage(), ex);
        ChatResponse errorResponse = new ChatResponse("An unexpected server error occurred.", ChatResponse.Status.ERROR);
        return new ResponseEntity<>(errorResponse, HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
