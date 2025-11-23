package com.team26.diettracker.Dto;

import java.time.LocalDateTime;
public class MealPlanRequest{
    private int userId; 
    private String planName;
    private String description;
    private Double total_calories;
    private LocalDateTime timeCreated;

    // followed the second screenshot provided in the discord of the tables, but feel free to make changes. - Olivia

    public MealPlanRequest(){}

    public int getUserId(){
        return userId;
    }
    public void setUserId(int userId){
        this.userId = userId;
    }

    public String getPlanName(){
        return planName;
    }
    public void setPlanName(String planName){
        this.planName = planName;
    }

    public String getDescription(){
        return description;
    }
    public void setDescription(String description){
        this.description = description;
    }

    public Double getTotalCalories(){
        return total_calories;
    }
    public void setTotalCalories(Double total_calories){
        this.total_calories = total_calories;
    }

    public LocalDateTime getTimeCreated(){
        return timeCreated;
    }
    public void setTimeCreated(LocalDateTime timeCreated){
        this.timeCreated = timeCreated;
    }
};

