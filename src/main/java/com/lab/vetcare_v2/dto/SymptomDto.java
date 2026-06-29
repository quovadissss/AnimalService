package com.lab.vetcare_v2.dto;

import lombok.Data;
import java.util.List;

@Data
public class SymptomDto {
    private Long animalId;
    private List<String> symptoms;
}
