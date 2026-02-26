package com.project.fitness_app.service;

import com.project.fitness_app.DTO.AIRequestDTO;
import com.project.fitness_app.DTO.AIResponseDTO;
import com.project.fitness_app.models.Activity;
import com.project.fitness_app.models.Recommendation;
import com.project.fitness_app.models.User;
import com.project.fitness_app.repo.ActivityRepo;
import com.project.fitness_app.repo.RecommendationRepo;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
@Service
@RequiredArgsConstructor
public class RecommendationService {

    private final AIService aiService;
    private final RecommendationRepo recommendationRepo;
    private final ActivityRepo activityRepo;
    private final UserService userService;
    public Recommendation generateRecommendation(String activityId){
        Activity activity = activityRepo.findById(activityId).orElseThrow(()->new RuntimeException(" No activity exist"));
        User user = activity.getUser();
//        if(!userService.isPremiumUser(user.isPremium() , user.getPremiumExpirationTime())){
//            throw new RuntimeException("You are not a premium user");
//        }
        AIRequestDTO aiRequestDTO = AIRequestDTO.builder().age(user.getAge())
                .additionalMetrices(activity.getAdditionalMetrices()).
                activityType(activity.getActivityType().name()).
                gender(user.getGender()).
                build();

        AIResponseDTO aiResponse = aiService.generateAIRecommendation(aiRequestDTO);

        Recommendation recommendation = new Recommendation();
        recommendation.setRecommendation(aiResponse.getRecommendation());
        recommendation.setImprovements(aiResponse.getImprovements());
        recommendation.setSuggestions(aiResponse.getSuggestions());
        recommendation.setSafety(aiResponse.getSafety());
        recommendation.setUser(user);
        recommendation.setActivity(activity);
        recommendation.setCreatedAt(LocalDateTime.now());

        return recommendationRepo.save(recommendation);
    }

    public Recommendation getRecommendation(String id) {
        return recommendationRepo.findByActivityId(id);
    }
}
