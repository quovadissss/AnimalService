package com.lab.vetcare_v2.controllers;

import com.lab.vetcare_v2.dto.MultiRecommendationDto;
import com.lab.vetcare_v2.dto.SymptomDto;
import com.lab.vetcare_v2.services.RecommendationConsumer;
import com.lab.vetcare_v2.services.SymptomProducer;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.TimeUnit;

@RestController
@RequestMapping("/api/owners/{ownerId}/animals/{animalId}/recommendations")
@AllArgsConstructor
public class RecommendationController {

    private final SymptomProducer producer;
    private final RecommendationConsumer consumer;

    @PostMapping
    public CompletableFuture<ResponseEntity<MultiRecommendationDto>> sendSymptoms(
            @PathVariable Long animalId,
            @RequestBody SymptomDto request) {

        request.setAnimalId(animalId);
        CompletableFuture<MultiRecommendationDto> future = consumer.registerRequest(animalId);
        producer.sendSymptoms(request);

        return future
                .orTimeout(60, TimeUnit.SECONDS)
                .thenApply(ResponseEntity::ok)
                .exceptionally(ex -> ResponseEntity.status(504).build());
    }
}
