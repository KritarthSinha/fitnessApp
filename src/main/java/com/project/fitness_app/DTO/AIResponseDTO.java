package com.project.fitness_app.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AIResponseDTO {

    private String recommendation;
    private List<String> improvements;
    private List<String> suggestions;
    private List<String> safety;
}

