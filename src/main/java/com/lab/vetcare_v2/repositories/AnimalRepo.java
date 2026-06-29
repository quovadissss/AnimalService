package com.lab.vetcare_v2.repositories;

import com.lab.vetcare_v2.models.Animal;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AnimalRepo extends JpaRepository<Animal, Long> {
    List<Animal> findByOwnerOwnerId(Long ownerId);
}
