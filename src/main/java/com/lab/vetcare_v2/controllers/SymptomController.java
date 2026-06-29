package com.lab.vetcare_v2.controllers;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;
import org.springframework.http.ResponseEntity;
import java.util.List;

@RestController
@RequestMapping("/api/owners/symptoms")
public class SymptomController {

    private final RestTemplate restTemplate;

    public SymptomController(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    @GetMapping
    public ResponseEntity<List<String>> getAllSymptoms() {
        String url = "http://RECOMMENDATION-SERVICE/api/symptoms";
        List<String> symptoms = restTemplate.getForObject(url, List.class);
        return ResponseEntity.ok(symptoms);
    }

}
