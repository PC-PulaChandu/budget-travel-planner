package com.budgettravel.repository;

import com.budgettravel.entity.Plan;
import com.budgettravel.entity.Journey;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface PlanRepository extends JpaRepository<Plan, String> {
    List<Plan> findByJourney(Journey journey);
    List<Plan> findByJourneyId(String journeyId);
}