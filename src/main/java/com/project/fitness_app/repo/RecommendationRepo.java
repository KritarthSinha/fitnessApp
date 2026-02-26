package com.project.fitness_app.repo;

import com.project.fitness_app.models.Recommendation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RecommendationRepo extends JpaRepository<Recommendation,String> {
    public Recommendation findByActivityId(String id);
}
