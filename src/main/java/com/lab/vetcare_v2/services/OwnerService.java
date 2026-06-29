package com.lab.vetcare_v2.services;
import com.lab.vetcare_v2.dto.OwnerDto;
import com.lab.vetcare_v2.exceptions.DuplicateResourceException;
import com.lab.vetcare_v2.exceptions.ResourceNotFoundException;
import com.lab.vetcare_v2.models.Owner;
import com.lab.vetcare_v2.repositories.OwnerRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional
public class OwnerService {

    private final OwnerRepo ownerRepo;

    public OwnerDto createOwner(OwnerDto ownerDto, Long userId) {
        try {
            Owner owner = OwnerDto.toEntity(ownerDto);
            owner.setUserId(userId);
            return OwnerDto.fromEntity(ownerRepo.save(owner));
        } catch (DataIntegrityViolationException ex) {
            throw new DuplicateResourceException("У этого пользователя уже есть владелец");
        }
    }


    public OwnerDto getOwnerById(Long ownerId) {
        return ownerRepo.findById(ownerId)
                .map(OwnerDto::fromEntity)
                .orElseThrow(() -> new ResourceNotFoundException("Владелец не найден"));
    }


    public OwnerDto updateOwner(Long ownerId, OwnerDto ownerDto) {
        return ownerRepo.findById(ownerId)
                .map(owner -> {
                    owner.setName(ownerDto.getName());
                    return OwnerDto.fromEntity(ownerRepo.save(owner));
                })
                .orElseThrow(() -> new ResourceNotFoundException("Владелец не найден"));
    }


    public void deleteOwner(Long ownerId) {
        Owner owner = ownerRepo.findById(ownerId)
                .orElseThrow(() -> new ResourceNotFoundException("Владелец не найден"));
        ownerRepo.delete(owner);
    }


    public boolean isOwner(Long ownerId, Long userId) {
        return ownerRepo.findById(ownerId)
                .map(owner -> owner.getUserId().equals(userId))
                .orElse(false);
    }

    public Long existsByUserId(Long userId) {
        if(ownerRepo.existsByUserId(userId)) {
            return ownerRepo.getOwnerIdsByUserId(userId).getFirst();
        }else return null;
    }
}

