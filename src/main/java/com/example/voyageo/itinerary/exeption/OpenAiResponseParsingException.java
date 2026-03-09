package com.example.voyageo.itinerary.exeption;


public class OpenAiResponseParsingException extends RuntimeException {

    public OpenAiResponseParsingException(String message, Throwable cause) {
        super(message, cause);
    }
}