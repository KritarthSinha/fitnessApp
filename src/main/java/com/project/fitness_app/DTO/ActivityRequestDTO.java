package com.project.fitness_app.DTO;

import com.project.fitness_app.models.ActivityType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.Map;
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ActivityRequestDTO {
    private String userId;
    private ActivityType activityType;
    private Map<String,Object> additionalMetrices;
    private Integer duration;
    private Integer caloriesBurned;
    private LocalDateTime startTime;
}
