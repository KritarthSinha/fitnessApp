package com.project.fitness_app.repo;

import com.project.fitness_app.models.Activity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ActivityRepo extends JpaRepository<Activity,String> {
    public List<Activity> findByUserId(String userId);
}
