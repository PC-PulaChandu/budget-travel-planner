package com.budgettravel.controller;

import com.budgettravel.dto.JourneyRequest;
import com.budgettravel.dto.PlanResponse;
import com.budgettravel.entity.Journey;
import com.budgettravel.service.JourneyService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/journeys")
@CrossOrigin(origins = "http://localhost:3000", allowCredentials = "true")
public class JourneyController {
    
    private final JourneyService journeyService;
    
    public JourneyController(JourneyService journeyService) {
        this.journeyService = journeyService;
    }
    
    @GetMapping
    public ResponseEntity<List<Journey>> getUserJourneys(HttpServletRequest request) {
        String userId = (String) request.getAttribute("userId");
        return journeyService.getUserJourneys(userId);
    }
    
    @PostMapping
    public ResponseEntity<List<PlanResponse>> createJourney(@Valid @RequestBody JourneyRequest request, HttpServletRequest httpRequest) {
        String userId = (String) httpRequest.getAttribute("userId");
        return journeyService.createJourney(request, userId);
    }
}