package com.example.voyageo.itinerary;

import com.example.voyageo.itinerary.client.OpenAiClient;
import com.example.voyageo.itinerary.dto.*;
import com.example.voyageo.itinerary.exception.ItineraryGenerationException;
import org.springframework.stereotype.Service;

@Service
public class ItineraryService {

    private final OpenAiClient openAiClient;

    public ItineraryService(OpenAiClient openAiClient) {
        this.openAiClient = openAiClient;
    }

    public TripResponseDto generate(TripRequestDto request) {

        try {

            return openAiClient.generateItinerary(request);

        } catch (Exception e) {

            throw new ItineraryGenerationException("Failed to generate itinerary", e);
        }
    }
}