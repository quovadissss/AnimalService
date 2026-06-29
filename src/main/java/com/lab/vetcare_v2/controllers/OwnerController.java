package com.lab.vetcare_v2.controllers;

import com.lab.vetcare_v2.exceptions.AccessDeniedException;
import com.lab.vetcare_v2.services.OwnerService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import com.lab.vetcare_v2.dto.*;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import com.lab.vetcare_v2.dto.OwnerDto;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/owners")
@AllArgsConstructor
public class OwnerController {

    private final OwnerService ownerService;

    @GetMapping("/hasOwner")
    public ResponseEntity<Long> hasOwner(@RequestHeader("X-User-Id") Long userId) {
        Long ownerId = ownerService.existsByUserId(userId);
        if (ownerId == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(ownerId);
    }

    @PostMapping
    public ResponseEntity<OwnerDto> addOwner(
            @RequestBody @Valid OwnerDto ownerDto,
            @RequestHeader("X-User-Id") Long userId
    ) {
        OwnerDto newOwner = ownerService.createOwner(ownerDto, userId);
        return ResponseEntity.status(HttpStatus.CREATED).body(newOwner);
    }

    @GetMapping("/{ownerId}")
    public ResponseEntity<OwnerDto> getOwnerById(
            @PathVariable Long ownerId,
            @RequestHeader("X-User-Id") Long userId
    ) {
        OwnerDto owner = ownerService.getOwnerById(ownerId);
        if (!ownerService.isOwner(ownerId, userId)) {
            throw new AccessDeniedException("Нет доступа к владельцу");
        }

        return ResponseEntity.ok(owner);
    }

    @PutMapping("/{ownerId}")
    public ResponseEntity<OwnerDto> updateOwner(
            @PathVariable Long ownerId,
            @RequestBody @Valid OwnerDto ownerDto,
            @RequestHeader("X-User-Id") Long userId
    ) {
        if (!ownerService.isOwner(ownerId, userId)) {
            throw new AccessDeniedException("Нет доступа к владельцу");
        }

        OwnerDto updatedOwner = ownerService.updateOwner(ownerId, ownerDto);
        return ResponseEntity.ok(updatedOwner);
    }

    @DeleteMapping("/{ownerId}")
    public ResponseEntity<Void> deleteOwner(
            @PathVariable Long ownerId,
            @RequestHeader("X-User-Id") Long userId
    ) {
        if (!ownerService.isOwner(ownerId, userId)) {
            throw new AccessDeniedException("Нет доступа к владельцу");
        }

        ownerService.deleteOwner(ownerId);
        return ResponseEntity.noContent().build();
    }
}
