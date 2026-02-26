package com.project.fitness_app.DTO;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.project.fitness_app.models.ActivityType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;


import java.time.LocalDateTime;
import java.util.Map;
@Data
@AllArgsConstructor
@Builder
public class ActivityResponseDTO {
    private String id;
    private ActivityType activityType;
    private Map<String,Object> additionalMetrices;
    private Integer duration;
    private Integer caloriesBurned;
    private LocalDateTime startTime;
    private String userId;
}
