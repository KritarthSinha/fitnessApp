package com.project.fitness_app.service;

import com.project.fitness_app.DTO.ActivityRequestDTO;
import com.project.fitness_app.DTO.ActivityResponseDTO;
import com.project.fitness_app.models.Activity;
import com.project.fitness_app.models.User;
import com.project.fitness_app.repo.ActivityRepo;
import com.project.fitness_app.repo.UserRepo;
import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.Nullable;
import org.springframework.stereotype.Service;

import javax.management.RuntimeErrorException;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ActivityService {
    private final ActivityRepo activityRepo;
    private final UserService userService;
    private final RecommendationService recommendationService;
    public ActivityResponseDTO addActivity(ActivityRequestDTO activityRequestDTO){
       // System.out.println(activityRequestDTO);
        User user = userService.getUserById(activityRequestDTO.getUserId());
        Activity activity = Activity.builder()
                .user(user)
                .activityType(activityRequestDTO.getActivityType())
                .additionalMetrices(activityRequestDTO.getAdditionalMetrices())
                .caloriesBurned(activityRequestDTO.getCaloriesBurned())
                .duration(activityRequestDTO.getDuration())
                .build();

        Activity savedActivity = activityRepo.save(activity);
        return mapToRespose(savedActivity);

    }

    private ActivityResponseDTO mapToRespose(Activity savedActivity) {
        return ActivityResponseDTO.builder()
                .activityType(savedActivity.getActivityType())
                .id(savedActivity.getId())
                .additionalMetrices(savedActivity.getAdditionalMetrices())
                .userId(savedActivity.getUser().getId())
                .duration(savedActivity.getDuration())
                .caloriesBurned(savedActivity.getCaloriesBurned())
                .startTime(savedActivity.getStartTime())
                .build();
    }

    public List<ActivityResponseDTO> getActivitiesByUser(String userId) {
        List<Activity>activities = activityRepo.findByUserId(userId);
        List<ActivityResponseDTO>activityResponseDTOList=new ArrayList<>();
        for(Activity activity:activities){
            activityResponseDTOList.add(mapToRespose(activity));
        }
        return activityResponseDTOList;
    }
}
