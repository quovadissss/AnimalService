package com.lab.vetcare_v2.services;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.lab.vetcare_v2.dto.MultiRecommendationDto;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;

@Service
@RequiredArgsConstructor
public class RecommendationConsumer {

    private final ObjectMapper objectMapper;
    private final Map<Long, CompletableFuture<MultiRecommendationDto>> pendingRequests = new ConcurrentHashMap<>();

    public CompletableFuture<MultiRecommendationDto> registerRequest(Long animalId) {
        CompletableFuture<MultiRecommendationDto> future = new CompletableFuture<>();
        pendingRequests.put(animalId, future);
        return future;
    }

    @KafkaListener(topics = "recommendations-generated", groupId = "recommendations-consumer-group")
    public void consume(String message) {
        System.out.println("Kafka message received: " + message);
        try {
            MultiRecommendationDto response = objectMapper.readValue(message, MultiRecommendationDto.class);
            CompletableFuture<MultiRecommendationDto> future = pendingRequests.remove(response.getAnimalId());
            if (future != null) {
                future.complete(response);
            }
        } catch (JsonProcessingException e) {
            System.err.println("JSON parsing error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
