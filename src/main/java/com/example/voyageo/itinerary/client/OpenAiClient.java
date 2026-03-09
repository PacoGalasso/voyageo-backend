package com.example.voyageo.itinerary.client;

import com.example.voyageo.itinerary.dto.*;
import com.example.voyageo.itinerary.exception.OpenAiApiException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import java.util.Map;

@Component
public class OpenAiClient {

    private final RestClient restClient;
    private final ObjectMapper objectMapper;
    private final String model;

    public OpenAiClient(
            ObjectMapper objectMapper,
            @Value("${openai.api-key}") String apiKey,
            @Value("${openai.base-url}") String baseUrl,
            @Value("${openai.model}") String model
    ) {

        this.objectMapper = objectMapper;
        this.model = model;

        this.restClient = RestClient.builder()
                .baseUrl(baseUrl)
                .defaultHeader("Authorization", "Bearer " + apiKey)
                .defaultHeader("Content-Type", "application/json")
                .build();
    }

    public TripResponseDto generateItinerary(TripRequestDto request) {

        try {

            Map<String,Object> body = Map.of(
                    "model", model,
                    "input", "Generate a weekend itinerary JSON for " + request.city()
            );

            String response = restClient.post()
                    .uri("/responses")
                    .body(body)
                    .retrieve()
                    .body(String.class);

            return objectMapper.readValue(response, TripResponseDto.class);

        } catch (Exception e) {

            throw new OpenAiApiException("OpenAI call failed", e);
        }
    }
}