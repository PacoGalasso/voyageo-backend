package com.example.voyageo.health;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class HealthController {

    @GetMapping("/health")
    public String health(){
        return "Voyageo API healthy";
    }
}