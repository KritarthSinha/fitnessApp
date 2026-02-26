package com.project.fitness_app.service;

import com.project.fitness_app.DTO.AIRequestDTO;
import com.project.fitness_app.DTO.AIResponseDTO;

public interface AIServiceInterface {
    public AIResponseDTO generateAIRecommendation(AIRequestDTO dto);
}
