package com.example.voyageo.itinerary.dto;

import java.util.List;

public record TripResponseDto(

        String destinationName,
        List<DayPlan> days
) {

    public record DayPlan(
            int day,
            String title,
            List<String> activities
    ){}
}