package com.budgettravel.service;

import com.budgettravel.dto.PlanResponse;
import com.budgettravel.entity.Journey;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Arrays;
import java.util.List;

@Service
public class MLService {
    
    @Value("${ml.service.url}")
    private String mlServiceUrl;
    
    @Value("${weather.api.key:}")
    private String weatherApiKey;
    
    @Value("${places.api.key:}")
    private String placesApiKey;
    
    private final RestTemplate restTemplate;
    
    public MLService() {
        this.restTemplate = new RestTemplate();
    }
    
    public List<PlanResponse> generatePlans(Journey journey) {
        try {
            // Prepare request for ML service
            MLServiceRequest request = new MLServiceRequest();
            request.setStartLocation(journey.getStartLocation());
            request.setDestination(journey.getDestination());
            request.setExtraPlaces(journey.getExtraPlaces());
            request.setMood(journey.getMood());
            request.setStartDate(journey.getStartDate().toString());
            request.setDurationDays(journey.getDurationDays());
            request.setBudget(journey.getBudget());
            request.setTransportType(journey.getTransportType());
            request.setMembers(journey.getMembers());
            request.setWeatherApiKey(weatherApiKey);
            request.setPlacesApiKey(placesApiKey);
            
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            HttpEntity<MLServiceRequest> entity = new HttpEntity<>(request, headers);
            
            // Call ML service
            ResponseEntity<PlanResponse[]> response = restTemplate.exchange(
                mlServiceUrl + "/predictPlan",
                HttpMethod.POST,
                entity,
                PlanResponse[].class
            );
            
            return Arrays.asList(response.getBody());
        } catch (Exception e) {
            // Fallback to mock data if ML service is unavailable
            return generateMockPlans(journey);
        }
    }
    
    private List<PlanResponse> generateMockPlans(Journey journey) {
        // Mock data for demonstration
        PlanResponse withinBudget = new PlanResponse();
        withinBudget.setPlanType("within_budget");
        withinBudget.setTotalCost(journey.getBudget() * 0.9);
        withinBudget.setTransportCost(journey.getBudget() * 0.4);
        withinBudget.setHotelCost(journey.getBudget() * 0.3);
        withinBudget.setFoodCost(journey.getBudget() * 0.2);
        
        PlanResponse extraSaving = new PlanResponse();
        extraSaving.setPlanType("extra_saving");
        extraSaving.setTotalCost(journey.getBudget() * 0.7);
        extraSaving.setTransportCost(journey.getBudget() * 0.3);
        extraSaving.setHotelCost(journey.getBudget() * 0.25);
        extraSaving.setFoodCost(journey.getBudget() * 0.15);
        
        PlanResponse expensive = new PlanResponse();
        expensive.setPlanType("expensive");
        expensive.setTotalCost(journey.getBudget() * 1.2);
        expensive.setTransportCost(journey.getBudget() * 0.5);
        expensive.setHotelCost(journey.getBudget() * 0.4);
        expensive.setFoodCost(journey.getBudget() * 0.3);
        
        return List.of(withinBudget, extraSaving, expensive);
    }
    
    // Inner class for ML service request
    public static class MLServiceRequest {
        private String startLocation;
        private String destination;
        private String extraPlaces;
        private String mood;
        private String startDate;
        private int durationDays;
        private double budget;
        private String transportType;
        private int members;
        private String weatherApiKey;
        private String placesApiKey;
        
        // Getters and setters
        public String getStartLocation() { return startLocation; }
        public void setStartLocation(String startLocation) { this.startLocation = startLocation; }
        
        public String getDestination() { return destination; }
        public void setDestination(String destination) { this.destination = destination; }
        
        public String getExtraPlaces() { return extraPlaces; }
        public void setExtraPlaces(String extraPlaces) { this.extraPlaces = extraPlaces; }
        
        public String getMood() { return mood; }
        public void setMood(String mood) { this.mood = mood; }
        
        public String getStartDate() { return startDate; }
        public void setStartDate(String startDate) { this.startDate = startDate; }
        
        public int getDurationDays() { return durationDays; }
        public void setDurationDays(int durationDays) { this.durationDays = durationDays; }
        
        public double getBudget() { return budget; }
        public void setBudget(double budget) { this.budget = budget; }
        
        public String getTransportType() { return transportType; }
        public void setTransportType(String transportType) { this.transportType = transportType; }
        
        public int getMembers() { return members; }
        public void setMembers(int members) { this.members = members; }
        
        public String getWeatherApiKey() { return weatherApiKey; }
        public void setWeatherApiKey(String weatherApiKey) { this.weatherApiKey = weatherApiKey; }
        
        public String getPlacesApiKey() { return placesApiKey; }
        public void setPlacesApiKey(String placesApiKey) { this.placesApiKey = placesApiKey; }
    }
}