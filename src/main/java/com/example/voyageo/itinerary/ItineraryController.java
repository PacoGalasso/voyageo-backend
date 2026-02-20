package com.example.voyageo.itinerary;


import com.example.voyageo.itinerary.dto.TripRequestDto;
import com.example.voyageo.itinerary.dto.TripResponseDto;
import jakarta.validation.Valid;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(value = "/api/itinerary", produces = MediaType.APPLICATION_JSON_VALUE)
@CrossOrigin(origins = "http://localhost:4200")
public class ItineraryController {

    private final ItineraryService itineraryService;

    public ItineraryController(ItineraryService itineraryService) {
        this.itineraryService = itineraryService;
    }

    @PostMapping(value = "/generate", consumes = MediaType.APPLICATION_JSON_VALUE)
    public TripResponseDto generate(@Valid @RequestBody TripRequestDto request) {
        return itineraryService.generate(request);
    }
}

