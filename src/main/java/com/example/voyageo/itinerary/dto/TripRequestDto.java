package com.example.voyageo.itinerary.dto;


import jakarta.validation.constraints.*;

import java.util.List;

public record TripRequestDto(

        @NotBlank @Size(min = 2)
        String city,

        String country,

        @NotBlank
        String startDateIso,

        @NotBlank
        String endDateIso,

        @Min(1) @Max(14)
        int durationDays,

        @Min(1) @Max(20)
        int travelers,

        @NotEmpty
        List<String> tripTypes,

        @NotBlank
        String budget,

        @NotBlank
        String wakeUpTime,

        @NotBlank
        String pacePreference,

        boolean mobilityRestrictions
) {
}