package com.budgettravel.dto;

import java.time.LocalDate;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class JourneyRequest {
    
    @NotBlank(message = "Start location is required")
    private String startLocation;
    
    @NotBlank(message = "Destination is required")
    private String destination;
    
    private String extraPlaces;
    private String mood;
    
    @NotNull(message = "Start date is required")
    private LocalDate startDate;
    
    @Min(value = 1, message = "Duration must be at least 1 day")
    private int durationDays;
    
    @DecimalMin(value = "0.0", message = "Budget must be positive")
    private double budget;
    
    private String transportType;
    
    @Min(value = 1, message = "At least 1 member is required")
    private int members;
    
    // Getters and setters
    public String getStartLocation() { return startLocation; }
    public void setStartLocation(String startLocation) { this.startLocation = startLocation; }
    
    public String getDestination() { return destination; }
    public void setDestination(String destination) { this.destination = destination; }
    
    public String getExtraPlaces() { return extraPlaces; }
    public void setExtraPlaces(String extraPlaces) { this.extraPlaces = extraPlaces; }
    
    public String getMood() { return mood; }
    public void setMood(String mood) { this.mood = mood; }
    
    public LocalDate getStartDate() { return startDate; }
    public void setStartDate(LocalDate startDate) { this.startDate = startDate; }
    
    public int getDurationDays() { return durationDays; }
    public void setDurationDays(int durationDays) { this.durationDays = durationDays; }
    
    public double getBudget() { return budget; }
    public void setBudget(double budget) { this.budget = budget; }
    
    public String getTransportType() { return transportType; }
    public void setTransportType(String transportType) { this.transportType = transportType; }
    
    public int getMembers() { return members; }
    public void setMembers(int members) { this.members = members; }
}