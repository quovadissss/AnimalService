package com.lab.vetcare_v2.controllers;

import com.lab.vetcare_v2.dto.AnimalDto;
import com.lab.vetcare_v2.services.AnimalService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/owners/{ownerId}/animals")
@AllArgsConstructor
public class AnimalController {

    private final AnimalService animalService;

    @GetMapping("/{animalId}")
    public ResponseEntity<AnimalDto> getAnimalById(
            @PathVariable Long ownerId,
            @PathVariable Long animalId,
            @RequestHeader("X-User-Id") Long userId
    ) {
        AnimalDto animal = animalService.getAnimalById(ownerId, animalId, userId);
        return ResponseEntity.ok(animal);
    }

    @GetMapping
    public ResponseEntity<List<AnimalDto>> getAllAnimalsByOwnerId(
            @PathVariable Long ownerId,
            @RequestHeader("X-User-Id") Long userId
    ) {
        List<AnimalDto> animals = animalService.getAnimalsByOwnerId(ownerId, userId);
        return ResponseEntity.ok(animals);
    }

    @PostMapping
    public ResponseEntity<AnimalDto> createAnimal(
            @PathVariable Long ownerId,
            @RequestBody @Valid AnimalDto animalDto,
            @RequestHeader("X-User-Id") Long userId
    ) {
        AnimalDto created = animalService.createAnimal(ownerId, animalDto, userId);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @PutMapping("/{animalId}")
    public ResponseEntity<AnimalDto> updateAnimal(
            @PathVariable Long ownerId,
            @PathVariable Long animalId,
            @RequestBody @Valid AnimalDto animalDto,
            @RequestHeader("X-User-Id") Long userId
    ) {
        AnimalDto updated = animalService.updateAnimal(ownerId, animalId, animalDto, userId);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{animalId}")
    public ResponseEntity<Void> deleteAnimal(
            @PathVariable Long ownerId,
            @PathVariable Long animalId,
            @RequestHeader("X-User-Id") Long userId
    ) {
        animalService.deleteAnimal(ownerId, animalId, userId);
        return ResponseEntity.noContent().build();
    }
}
