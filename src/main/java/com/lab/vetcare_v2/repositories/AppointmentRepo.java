package com.lab.vetcare_v2.repositories;

import com.lab.vetcare_v2.models.Appointment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface AppointmentRepo extends JpaRepository<Appointment, Long> {
    List<Appointment> findByAnimalAnimalId(Long animalId);
    Optional<Appointment> findByAppointmentIdAndAnimal_AnimalIdAndAnimal_Owner_OwnerId(
            Long appointmentId, Long animalId, Long ownerId);
    List<Appointment> findByAnimal_Owner_OwnerId(Long ownerId);

}
