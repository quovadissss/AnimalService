package com.lab.vetcare_v2.dto;

import com.lab.vetcare_v2.models.Owner;
import lombok.Getter;
import lombok.Setter;
import jakarta.validation.constraints.*;import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Getter
@Setter
public class OwnerDto {

    private Long id;

    @NotBlank(message = "Имя владельца обязательно")
    @Size(max = 100, message = "Имя владельца не должно превышать 100 символов")
    private String name;

    private Long userId;

    // Преобразование из сущности в DTO
    public static OwnerDto fromEntity(Owner owner) {
        OwnerDto dto = new OwnerDto();
        dto.setId(owner.getOwnerId());
        dto.setName(owner.getName());
        dto.setUserId(owner.getUserId());
        return dto;
    }

    // Преобразование из DTO в сущность
    public static Owner toEntity(OwnerDto dto) {
        Owner owner = new Owner();
        owner.setOwnerId(dto.getId());
        owner.setName(dto.getName());
        return owner;
    }
}
