package com.lab.vetcare_v2.dto;
import com.lab.vetcare_v2.models.Animal;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AnimalDto {

    private Long id;

    @NotBlank(message = "Имя животного не может быть пустым")
    @Size(max = 100, message = "Имя животного не должно превышать 100 символов")
    private String name;

    @Size(max = 50, message = "Вид животного не должен превышать 50 символов")
    private String species;

    @Size(max = 100, message = "Порода не должна превышать 100 символов")
    private String breed;

    @Pattern(regexp = "Male|Female|Unknown", message = "Пол должен быть: Male, Female или Unknown")
    private String gender;

    @Min(value = 0, message = "Возраст не может быть отрицательным")
    private Integer age;

    @DecimalMin(value = "0.0", inclusive = false, message = "Вес должен быть положительным")
    @Digits(integer = 5, fraction = 2, message = "Вес должен быть числом с максимум 5 цифрами и 2 знаками после запятой")
    private Double weight;

    public static AnimalDto fromEntity(Animal animal) {
        AnimalDto dto = new AnimalDto();
        dto.setId(animal.getAnimalId());
        dto.setName(animal.getName());
        dto.setSpecies(animal.getSpecies());
        dto.setBreed(animal.getBreed());
        dto.setGender(animal.getGender());
        dto.setAge(animal.getAge());
        dto.setWeight(animal.getWeight());
        return dto;
    }

    public static Animal toEntity(AnimalDto dto) {
        Animal animal = new Animal();
        animal.setName(dto.getName());
        animal.setSpecies(dto.getSpecies());
        animal.setBreed(dto.getBreed());
        animal.setGender(dto.getGender());
        animal.setAge(dto.getAge());
        animal.setWeight(dto.getWeight());
        return animal;
    }
}