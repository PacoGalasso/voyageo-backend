package com.example.voyageo.itinerary;
import com.example.voyageo.itinerary.dto.TripRequestDto;
import com.example.voyageo.itinerary.dto.TripResponseDto;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;
import tools.jackson.databind.ObjectMapper;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Component
public class OpenAiClient {

    private final RestClient restClient;
    private final ObjectMapper objectMapper;

    private final String apiKey;
    private final String model;

    public OpenAiClient(
            ObjectMapper objectMapper,
            @Value("${openai.api-key}") String apiKey,
            @Value("${openai.base-url}") String baseUrl,
            @Value("${openai.model}") String model
    ) {
        this.objectMapper = objectMapper;
        this.apiKey = apiKey;
        this.model = model;

        this.restClient = RestClient.builder()
                .baseUrl(baseUrl)
                .defaultHeader(HttpHeaders.AUTHORIZATION, "Bearer " + apiKey)
                .defaultHeader(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_JSON_VALUE)
                .build();
    }

    public TripResponseDto generateItinerary(TripRequestDto req) {
        ensureApiKeyPresent();

        String instructions = buildInstructions(req.city(), req.country());
        String input = buildUserInput(req);

        Map<String, Object> body = new HashMap<>();
        body.put("model", model);
        body.put("instructions", instructions);
        body.put("input", input);

        @SuppressWarnings("unchecked")
        Map<String, Object> response = restClient.post()
                .uri("/responses")
                .body(body)
                .retrieve()
                .body(Map.class);

        String json = extractOutputText(response);

        try {
            return objectMapper.readValue(json, TripResponseDto.class);
        } catch (Exception e) {
            throw new RuntimeException("AI returned invalid JSON. Raw output: " + json, e);
        }
    }

    private void ensureApiKeyPresent() {
        if (apiKey == null || apiKey.isBlank()) {
            throw new IllegalStateException("OPENAI_API_KEY is missing. Set it as an environment variable.");
        }
    }

    private String buildUserInput(TripRequestDto r) {
        return """
                Paramètres utilisateur :
                - Ville à visiter: %s
                - Pays (optionnel): %s
                - Dates: %s → %s
                - Durée (jours): %d
                - Voyageurs: %d
                - Ambiances: %s
                - Budget: %s
                - Lever: %s
                - Rythme: %s
                - Contraintes mobilité: %s

                Génère une destination réaliste + un programme cohérent avec activité en fonction de l'horaire et des contraintes ainsi que des préférences.
                """
                .formatted(
                        safe(r.city()),
                        safe(r.country()),
                        safe(r.startDateIso()),
                        safe(r.endDateIso()),
                        r.durationDays(),
                        r.travelers(),
                        String.join(", ", r.tripTypes()),
                        safe(r.budget()),
                        safe(r.wakeUpTime()),
                        safe(r.pacePreference()),
                        r.mobilityRestrictions() ? "oui" : "non"
                );
    }

    private String safe(String s) {
        return (s == null || s.isBlank()) ? "N/A" : s;
    }

    private String buildInstructions(String city, String country) {
        String locationHint = (country != null && !country.isBlank())
                ? city + ", " + country
                : city;

        return """
Tu es un expert en organisation de week-end.
Tu DOIS répondre UNIQUEMENT en JSON valide (zéro texte autour).
Le JSON doit respecter EXACTEMENT cette structure :

{
  "destinationName": "string",
  "travelTimeText": "string",
  "budgetText": "string",
  "days": [
    {
      "dayNumber": 1,
      "blocks": [
        {
          "startTime": "09:00",
          "endTime": "11:30",
          "title": "string",
          "description": "string",
          "cost": { "currency": "XXX", "min": 0, "max": 0 }
        }
      ]
    }
  ],
  "suggestedActivities": [
    { "title": "string", "durationText": "string", "cost": { "currency": "XXX", "min": 0, "max": 0 } }
  ],
  "checklist": [
    { "label": "string", "essential": true }
  ]
}

Contraintes importantes :
- Langue : français.
- Devise : utilise la devise LOCALE du pays de destination (%s).
  Exemples : EUR pour la France/Espagne, GBP pour le Royaume-Uni, MAD pour le Maroc, CHF pour la Suisse, USD pour les USA, TRY pour la Turquie, JPY pour le Japon, etc.
  Tous les champs "currency" du JSON doivent utiliser cette devise (code ISO 4217).
- days doit contenir EXACTEMENT N éléments, où N = durationDays fourni par l'utilisateur.
- Pour chaque jour :
  - 4 à 6 blocks
  - horaires réalistes (ex: 09:00-11:00, 11:30-13:00, 15:00-17:00, 19:30-21:30)
  - costs min/max cohérents (0 si gratuit)
- suggestedActivities : 6 à 10 activités, coût cohérent.
- checklist : 8 à 14 items, essential=true pour les indispensables.
- budgetText doit inclure un total estimé pour 2 personnes en devise locale + mention "variable selon logement/transport".
- Le programme doit être réaliste et cohérent géographiquement.
""".formatted(locationHint);
    }

    private String extractOutputText(Map<String, Object> response) {
        if (response == null) throw new RuntimeException("Empty response from OpenAI");

        Object outputObj = response.get("output");
        if (!(outputObj instanceof List<?> outputList)) {
            throw new RuntimeException("Unexpected OpenAI response: missing 'output'.");
        }

        StringBuilder sb = new StringBuilder();

        for (Object item : outputList) {
            if (!(item instanceof Map<?, ?> itemMap)) continue;

            Object type = itemMap.get("type");
            if (!"message".equals(type)) continue;

            Object contentObj = itemMap.get("content");
            if (!(contentObj instanceof List<?> contentList)) continue;

            for (Object c : contentList) {
                if (!(c instanceof Map<?, ?> cMap)) continue;

                Object cType = cMap.get("type");
                Object text = cMap.get("text");

                if ("output_text".equals(cType) && text instanceof String t) {
                    sb.append(t);
                }
            }
        }

        String out = sb.toString().trim();
        if (out.isBlank()) {
            throw new RuntimeException("OpenAI output_text is empty.");
        }
        return out;
    }
}
