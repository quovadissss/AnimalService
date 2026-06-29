package com.lab.vetcare_v2.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class RecommendationDto {
    private String disease_name;
    private List<String> recommendations;
    private Integer matched_count;
}
