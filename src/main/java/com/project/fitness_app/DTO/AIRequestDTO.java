package com.project.fitness_app.DTO;

import jakarta.persistence.criteria.CriteriaBuilder;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Map;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class AIRequestDTO {
    private int age;
    private String activityType;
    private String gender;
    private Map<String,Object> additionalMetrices;
}
