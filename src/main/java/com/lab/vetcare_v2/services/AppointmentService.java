package com.lab.vetcare_v2.services;

import com.lab.vetcare_v2.dto.AppointmentDto;
import com.lab.vetcare_v2.models.Animal;
import com.lab.vetcare_v2.models.Appointment;
import com.lab.vetcare_v2.repositories.AppointmentRepo;
import com.lab.vetcare_v2.utils.OwnershipValidator;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;


@Service
@AllArgsConstructor
@Transactional
public class AppointmentService {

    private final AppointmentRepo appointmentRepository;
    private final OwnershipValidator ownershipValidator;

    public AppointmentDto createAppointment(Long ownerId, Long animalId, AppointmentDto dto, Long userId) {
        Animal animal = ownershipValidator.validateAnimalAccess(ownerId, animalId, userId);
        Appointment appointment = AppointmentDto.toEntity(dto);
        appointment.setAnimal(animal);
        return AppointmentDto.fromEntity(appointmentRepository.save(appointment));
    }

    public AppointmentDto updateAppointment(Long ownerId, Long animalId, Long appointmentId, AppointmentDto dto, Long userId) {
        Appointment appointment = ownershipValidator.validateAppointmentAccess(ownerId, animalId, appointmentId, userId);
        appointment.setDate(dto.getDate());
        appointment.setNotes(dto.getNotes());
        appointment.setDiagnosis(dto.getDiagnosis());
        return AppointmentDto.fromEntity(appointmentRepository.save(appointment));
    }

    public void deleteAppointment(Long ownerId, Long animalId, Long appointmentId, Long userId) {
        Appointment appointment = ownershipValidator.validateAppointmentAccess(ownerId, animalId, appointmentId, userId);
        appointmentRepository.delete(appointment);
    }

    public List<AppointmentDto> getAppointmentsByAnimalId(Long ownerId, Long animalId, Long userId) {
        ownershipValidator.validateAnimalAccess(ownerId, animalId, userId);
        return appointmentRepository.findByAnimalAnimalId(animalId).stream()
                .map(AppointmentDto::fromEntity)
                .toList();
    }

    public List<AppointmentDto> getAppointmentsByOwner(Long ownerId, Long userId) {
        ownershipValidator.validateOwnerAccess(ownerId, userId);
        return appointmentRepository.findByAnimal_Owner_OwnerId(ownerId)
                .stream()
                .map(AppointmentDto::fromEntity)
                .toList();
    }


    public AppointmentDto getAppointmentById(Long ownerId, Long animalId, Long appointmentId, Long userId) {
        Appointment appointment = ownershipValidator.validateAppointmentAccess(ownerId, animalId, appointmentId, userId);
        return AppointmentDto.fromEntity(appointment);
    }
}