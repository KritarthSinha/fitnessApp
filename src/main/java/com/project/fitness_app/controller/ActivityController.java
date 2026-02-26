package com.project.fitness_app.controller;

import com.project.fitness_app.DTO.ActivityRequestDTO;
import com.project.fitness_app.DTO.ActivityResponseDTO;
import com.project.fitness_app.service.ActivityService;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.http.HttpResponse;
import java.util.List;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class ActivityController {
    private final ActivityService activityService;
    @PostMapping("/activity")
    public ResponseEntity<ActivityResponseDTO>trackActivity(@RequestBody ActivityRequestDTO activityRequestDTO){
    return new ResponseEntity<>( activityService.addActivity(activityRequestDTO),HttpStatus.OK );
    }
    @GetMapping("/users/{userId}/activities")
    public ResponseEntity<List<ActivityResponseDTO>>
    getActivities(@PathVariable String userId) {

        return ResponseEntity.ok(
                activityService.getActivitiesByUser(userId)
        );
    }

}
