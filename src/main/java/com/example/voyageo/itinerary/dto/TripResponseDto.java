package com.example.voyageo.itinerary.dto;

import jakarta.validation.constraints.NotBlank;

import java.util.List;

/**
 * Ce que le backend renvoie au frontend.
 * Structure pensée pour l'écran "Résultat" côté Angular.
 */
public record TripResponseDto(
        @NotBlank String destinationName,
        @NotBlank String travelTimeText,
        @NotBlank String budgetText,

        List<DayPlan> days,               // ✅ N jours (au lieu de day1/day2)

        List<Activity> suggestedActivities, // ✅ activités détaillées
        List<ChecklistItem> checklist       // ✅ checklist structurée
) {
    public record DayPlan(
            int dayNumber,                  // 1..N
            List<TimeBlock> blocks           // matin/aprem/soir ou créneaux
    ) {
    }

    public record TimeBlock(
            String startTime,               // "09:00"
            String endTime,                 // "11:30"
            String title,                   // "Visite médina"
            String description,             // 1 phrase
            Cost cost                        // coût estimé
    ) {
    }

    public record Activity(
            String title,
            String durationText,            // "2h"
            Cost cost
    ) {
    }

    public record ChecklistItem(
            String label,
            boolean essential               // true/false
    ) {
    }

    public record Cost(
            String currency,
            int min,                        // ex 0, 50, 200
            int max                         // ex 0, 80, 300
    ) {
    }
}
