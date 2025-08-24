package com.budgettravel.repository;

import com.budgettravel.entity.Journey;
import com.budgettravel.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface JourneyRepository extends JpaRepository<Journey, String> {
    List<Journey> findByUser(User user);
    List<Journey> findByUserId(String userId);
}