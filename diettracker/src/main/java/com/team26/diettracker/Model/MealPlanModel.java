package com.team26.diettracker.Model;

import java.time.LocalDateTime;

public class MealPlanModel {
    private int planId;
    private int userId;
    private String planName;
    private String description;
    private Double total_calories;
    private LocalDateTime timeCreated;

    public MealPlanModel(){}

    public MealPlanModel(int planId, int userId, String planName, String description, LocalDateTime timeCreated){
        this.planId = planId;
        this.userId = userId;
        this.planName = planName;
        this.description = description;
        this.timeCreated = timeCreated;
    }

    public int getPlanId(){
        return planId;
    }
    public void setPlanId(int planId){
        this.planId = planId;
    }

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
}
