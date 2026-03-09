package com.example.voyageo.itinerary.exeption;

public class ItineraryGenerationException extends RuntimeException {

    public ItineraryGenerationException(String message, Throwable cause) {
        super(message, cause);
    }
}