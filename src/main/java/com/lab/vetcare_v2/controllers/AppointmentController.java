package com.lab.vetcare_v2.controllers;

import com.lab.vetcare_v2.dto.AppointmentDto;
import com.lab.vetcare_v2.services.AppointmentService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/owners/{ownerId}/appointments")
@AllArgsConstructor
public class AppointmentController {

    private final AppointmentService service;

    @GetMapping
    public ResponseEntity<List<AppointmentDto>> getAllAppointmentsByOwner(
            @PathVariable Long ownerId,
            @RequestHeader("X-User-Id") Long userId
    ) {
        List<AppointmentDto> dtos = service.getAppointmentsByOwner(ownerId, userId);
        return ResponseEntity.ok(dtos);
    }

    @PostMapping("/animals/{animalId}")
    public ResponseEntity<AppointmentDto> createAppointment(
            @PathVariable Long ownerId,
            @PathVariable Long animalId,
            @RequestBody @Valid AppointmentDto dto,
            @RequestHeader("X-User-Id") Long userId
    ) {
        AppointmentDto created = service.createAppointment(ownerId, animalId, dto, userId);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @GetMapping("/animals/{animalId}/{appointmentId}")
    public ResponseEntity<AppointmentDto> getAppointmentById(
            @PathVariable Long ownerId,
            @PathVariable Long animalId,
            @PathVariable Long appointmentId,
            @RequestHeader("X-User-Id") Long userId
    ) {
        AppointmentDto dto = service.getAppointmentById(ownerId, animalId, appointmentId, userId);
        return ResponseEntity.ok(dto);
    }

    @PutMapping("/animals/{animalId}/{appointmentId}")
    public ResponseEntity<AppointmentDto> updateAppointment(
            @PathVariable Long ownerId,
            @PathVariable Long animalId,
            @PathVariable Long appointmentId,
            @RequestBody @Valid AppointmentDto dto,
            @RequestHeader("X-User-Id") Long userId
    ) {
        AppointmentDto updated = service.updateAppointment(ownerId, animalId, appointmentId, dto, userId);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/animals/{animalId}/{appointmentId}")
    public ResponseEntity<Void> deleteAppointment(
            @PathVariable Long ownerId,
            @PathVariable Long animalId,
            @PathVariable Long appointmentId,
            @RequestHeader("X-User-Id") Long userId
    ) {
        service.deleteAppointment(ownerId, animalId, appointmentId, userId);
        return ResponseEntity.noContent().build();
    }
}
