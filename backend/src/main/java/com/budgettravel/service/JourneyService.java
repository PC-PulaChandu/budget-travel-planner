package com.budgettravel.service;

import com.budgettravel.dto.JourneyRequest;
import com.budgettravel.dto.PlanResponse;
import com.budgettravel.entity.Journey;
import com.budgettravel.entity.Plan;
import com.budgettravel.entity.User;
import com.budgettravel.repository.JourneyRepository;
import com.budgettravel.repository.PlanRepository;
import com.budgettravel.repository.UserRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class JourneyService {
    
    private final JourneyRepository journeyRepository;
    private final PlanRepository planRepository;
    private final UserRepository userRepository;
    private final MLService mlService;
    
    public JourneyService(JourneyRepository journeyRepository, PlanRepository planRepository,
                         UserRepository userRepository, MLService mlService) {
        this.journeyRepository = journeyRepository;
        this.planRepository = planRepository;
        this.userRepository = userRepository;
        this.mlService = mlService;
    }
    
    public ResponseEntity<List<Journey>> getUserJourneys(String userId) {
        List<Journey> journeys = journeyRepository.findByUserId(userId);
        return ResponseEntity.ok(journeys);
    }
    
    public ResponseEntity<List<PlanResponse>> createJourney(JourneyRequest request, String userId) {
        Optional<User> userOpt = userRepository.findById(userId);
        if (userOpt.isEmpty()) {
            return ResponseEntity.badRequest().body(null);
        }
        
        User user = userOpt.get();
        Journey journey = new Journey();
        journey.setUser(user);
        journey.setStartLocation(request.getStartLocation());
        journey.setDestination(request.getDestination());
        journey.setExtraPlaces(request.getExtraPlaces());
        journey.setMood(request.getMood());
        journey.setStartDate(request.getStartDate());
        journey.setDurationDays(request.getDurationDays());
        journey.setBudget(request.getBudget());
        journey.setTransportType(request.getTransportType());
        journey.setMembers(request.getMembers());
        
        journeyRepository.save(journey);
        
        // Call ML service to generate plans
        List<PlanResponse> plans = mlService.generatePlans(journey);
        
        return ResponseEntity.ok(plans);
    }
    
    public ResponseEntity<List<Plan>> getJourneyPlans(String journeyId) {
        List<Plan> plans = planRepository.findByJourneyId(journeyId);
        return ResponseEntity.ok(plans);
    }
}