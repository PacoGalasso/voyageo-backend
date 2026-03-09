package com.example.voyageo.itinerary.exeption;

public class OpenAiApiException extends RuntimeException {

    public OpenAiApiException(String message, Throwable cause) {
        super(message, cause);
    }
}