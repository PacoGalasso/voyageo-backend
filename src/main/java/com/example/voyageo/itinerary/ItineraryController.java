package com.example.voyageo.itinerary;

import com.example.voyageo.itinerary.dto.*;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/itinerary")
public class ItineraryController {

    private final ItineraryService service;

    public ItineraryController(ItineraryService service) {
        this.service = service;
    }

    @PostMapping("/generate")
    public ResponseEntity<TripResponseDto> generate(
            @Valid @RequestBody TripRequestDto request) {

        TripResponseDto response = service.generate(request);

        return ResponseEntity.status(201).body(response);
    }
}