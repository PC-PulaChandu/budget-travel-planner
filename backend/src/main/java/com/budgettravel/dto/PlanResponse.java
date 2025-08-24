package com.budgettravel.dto;

import java.util.List;
import java.util.Map;

public class PlanResponse {
    
    private String planId;
    private String journeyId;
    private String planType;
    private double totalCost;
    private double transportCost;
    private double hotelCost;
    private double foodCost;
    private Map<String, Object> planDetails;
    private List<String> packingList;
    private double safetyScore;
    private String weatherCheck;
    
    // Getters and setters
    public String getPlanId() { return planId; }
    public void setPlanId(String planId) { this.planId = planId; }
    
    public String getJourneyId() { return journeyId; }
    public void setJourneyId(String journeyId) { this.journeyId = journeyId; }
    
    public String getPlanType() { return planType; }
    public void setPlanType(String planType) { this.planType = planType; }
    
    public double getTotalCost() { return totalCost; }
    public void setTotalCost(double totalCost) { this.totalCost = totalCost; }
    
    public double getTransportCost() { return transportCost; }
    public void setTransportCost(double transportCost) { this.transportCost = transportCost; }
    
    public double getHotelCost() { return hotelCost; }
    public void setHotelCost(double hotelCost) { this.hotelCost = hotelCost; }
    
    public double getFoodCost() { return foodCost; }
    public void setFoodCost(double foodCost) { this.foodCost = foodCost; }
    
    public Map<String, Object> getPlanDetails() { return planDetails; }
    public void setPlanDetails(Map<String, Object> planDetails) { this.planDetails = planDetails; }
    
    public List<String> getPackingList() { return packingList; }
    public void setPackingList(List<String> packingList) { this.packingList = packingList; }
    
    public double getSafetyScore() { return safetyScore; }
    public void setSafetyScore(double safetyScore) { this.safetyScore = safetyScore; }
    
    public String getWeatherCheck() { return weatherCheck; }
    public void setWeatherCheck(String weatherCheck) { this.weatherCheck = weatherCheck; }
}