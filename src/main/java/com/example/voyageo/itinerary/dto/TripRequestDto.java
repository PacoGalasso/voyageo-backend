package com.example.voyageo.itinerary.dto;

import jakarta.validation.constraints.*;
import java.time.LocalDate;
import java.util.List;

public record TripRequestDto(

        @NotBlank
        @Size(min = 2)
        String city,

        @NotBlank
        String country,

        @NotNull
        LocalDate startDateIso,

        @NotNull
        LocalDate endDateIso,

        @Min(1)
        int durationDays,

        @Min(1)
        int travelers,

        List<String> tripTypes,

        String budget,

        String wakeUpTime,

        String pacePreference,

        boolean mobilityRestrictions
) {}