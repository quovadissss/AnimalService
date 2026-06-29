package com.lab.vetcare_v2.utils;

import com.lab.vetcare_v2.exceptions.AccessDeniedException;
import com.lab.vetcare_v2.exceptions.ResourceNotFoundException;
import com.lab.vetcare_v2.models.Animal;
import com.lab.vetcare_v2.models.Appointment;
import com.lab.vetcare_v2.models.Owner;
import com.lab.vetcare_v2.repositories.AnimalRepo;
import com.lab.vetcare_v2.repositories.AppointmentRepo;
import com.lab.vetcare_v2.repositories.OwnerRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class OwnershipValidator {

    private final OwnerRepo ownerRepository;
    private final AnimalRepo animalRepository;
    private final AppointmentRepo appointmentRepository;

    public Owner validateOwnerAccess(Long ownerId, Long userId) {
        Owner owner = ownerRepository.findById(ownerId)
                .orElseThrow(() -> new ResourceNotFoundException("Владелец не найден"));

        if (!owner.getUserId().equals(userId)) {
            throw new AccessDeniedException("Нет доступа к владельцу");
        }

        return owner;
    }


    public Animal validateAnimalAccess(Long ownerId, Long animalId, Long userId) {
        Animal animal = animalRepository.findById(animalId)
                .orElseThrow(() -> new ResourceNotFoundException("Животное не найдено"));

        if (!animal.getOwner().getOwnerId().equals(ownerId)) {
            throw new AccessDeniedException("Животное не принадлежит указанному владельцу");
        }

        if (!animal.getOwner().getUserId().equals(userId)) {
            throw new AccessDeniedException("Нет доступа к животному");
        }

        return animal;
    }


    public Appointment validateAppointmentAccess(Long ownerId, Long animalId, Long appointmentId, Long userId) {
        Appointment appointment = appointmentRepository
                .findByAppointmentIdAndAnimal_AnimalIdAndAnimal_Owner_OwnerId(
                        appointmentId, animalId, ownerId)
                .orElseThrow(() -> new ResourceNotFoundException("Приём не найден"));

        if (!appointment.getAnimal().getOwner().getUserId().equals(userId)) {
            throw new AccessDeniedException("Нет доступа к приёму");
        }

        return appointment;
    }
}
