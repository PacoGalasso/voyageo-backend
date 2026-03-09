package com.example.voyageo.common.error;

import com.example.voyageo.itinerary.exception.*;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ItineraryGenerationException.class)
    public ResponseEntity<ApiError> handleGeneration(ItineraryGenerationException ex) {

        return ResponseEntity.internalServerError()
                .body(new ApiError(500, ex.getMessage(), LocalDateTime.now()));
    }

    @ExceptionHandler(OpenAiApiException.class)
    public ResponseEntity<ApiError> handleOpenAi(OpenAiApiException ex) {

        return ResponseEntity.badGateway()
                .body(new ApiError(502, ex.getMessage(), LocalDateTime.now()));
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiError> handleGeneric(Exception ex) {

        return ResponseEntity.internalServerError()
                .body(new ApiError(500, "Internal server error", LocalDateTime.now()));
    }
}