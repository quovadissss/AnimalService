package com.lab.vetcare_v2.services;

import com.lab.vetcare_v2.repositories.*;
import com.lab.vetcare_v2.models.*;
import com.lab.vetcare_v2.dto.*;
import com.lab.vetcare_v2.utils.OwnershipValidator;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;


@Service
@AllArgsConstructor
@Transactional
public class AnimalService {

    private final AnimalRepo animalRepository;
    private final OwnershipValidator ownershipValidator;

    public AnimalDto createAnimal(Long ownerId, AnimalDto dto, Long userId) {
        Owner owner = ownershipValidator.validateOwnerAccess(ownerId, userId);
        Animal animal = AnimalDto.toEntity(dto);
        animal.setOwner(owner);
        return AnimalDto.fromEntity(animalRepository.save(animal));
    }

    public AnimalDto updateAnimal(Long ownerId, Long animalId, AnimalDto dto, Long userId) {
        Animal animal = ownershipValidator.validateAnimalAccess(ownerId, animalId, userId);
        animal.setName(dto.getName());
        animal.setSpecies(dto.getSpecies());
        animal.setBreed(dto.getBreed());
        animal.setGender(dto.getGender());
        animal.setAge(dto.getAge());
        animal.setWeight(dto.getWeight());
        return AnimalDto.fromEntity(animalRepository.save(animal));
    }

    public void deleteAnimal(Long ownerId, Long animalId, Long userId) {
        Animal animal = ownershipValidator.validateAnimalAccess(ownerId, animalId, userId);
        animalRepository.delete(animal);
    }

    public List<AnimalDto> getAnimalsByOwnerId(Long ownerId, Long userId) {
        ownershipValidator.validateOwnerAccess(ownerId, userId);
        return animalRepository.findByOwnerOwnerId(ownerId).stream()
                .map(AnimalDto::fromEntity)
                .toList();
    }

    public AnimalDto getAnimalById(Long ownerId, Long animalId, Long userId) {
        Animal animal = ownershipValidator.validateAnimalAccess(ownerId, animalId, userId);
        return AnimalDto.fromEntity(animal);
    }
}