package com.example.voyageo.itinerary;

import com.example.voyageo.itinerary.dto.TripRequestDto;
import com.example.voyageo.itinerary.dto.TripResponseDto;
import org.springframework.stereotype.Service;

/**
 * Service "orchestrateur".
 * Il ne connaît pas HTTP, ni Angular.
 * Il demande juste au client IA de générer une réponse.
 */
@Service
public class ItineraryService {
    private final OpenAiClient openAiClient;

    public ItineraryService(OpenAiClient openAiClient) {
        this.openAiClient = openAiClient;
    }

    public TripResponseDto generate(TripRequestDto request) {
        return openAiClient.generateItinerary(request);
    }
}
