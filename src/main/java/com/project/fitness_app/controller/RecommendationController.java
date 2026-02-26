package com.project.fitness_app.controller;

import com.project.fitness_app.models.Recommendation;
import com.project.fitness_app.service.RecommendationService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class RecommendationController {
    private  final RecommendationService recommendationService;
    @GetMapping("/activity/{id}/recommendation")
    public ResponseEntity<Recommendation> getRecommendationByActivity(@PathVariable String id){
        Recommendation recommendation= recommendationService.getRecommendation(id);
        return new ResponseEntity<>(recommendation, HttpStatus.OK);
    }
    @PostMapping("/activity/{id}/recommendation")
    public ResponseEntity<Recommendation> generateRecommendationByActivity(@PathVariable String id){
        Recommendation recommendation= recommendationService.generateRecommendation(id);
        return new ResponseEntity<>(recommendation, HttpStatus.OK);
    }
}
