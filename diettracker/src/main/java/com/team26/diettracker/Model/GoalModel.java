package com.team26.diettracker.Model;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class GoalModel {
    private int goal_id;
    private int userId;
    private String goalType;
    private String nutrientName;
    private double targetValue;
    private LocalDate startDate;
    private LocalDate endDate;
    private LocalDateTime timeCreated;
    
    public GoalModel(){}

    public GoalModel(int goal_id, int userId, String goalType, String nutrientName, double targetValue, LocalDate startDate, LocalDate endDate, LocalDateTime timeCreated){
        this.goal_id = goal_id;
        this.userId = userId;
        this.goalType = goalType;
        this.nutrientName = nutrientName;
        this.targetValue = targetValue;
        this.startDate = startDate;
        this.endDate = endDate;
        this.timeCreated = timeCreated;
    }

    public int getGoalId(){
        return goal_id;
    }
    public void setGoalId(int goal_id){
        this.goal_id = goal_id;
    }

    public int getUserId(){
        return userId;
    }
    public void setUserId(int userId){
        this.userId = userId;
    }

    public String getGoalType(){
        return goalType;
    }
    public void setGoalType(String goalType){
        this.goalType = goalType;
    }

    public String getNutrientName(){
        return nutrientName;
    }
    public void setNutrientName(String nutrientName){
        this.nutrientName = nutrientName;
    }

    public double getTargetValue(){
        return targetValue;
    }
    public void setTargetValue(double targetValue){
        this.targetValue = targetValue;
    }

    public LocalDate getStartDate(){
        return startDate;
    }
    public void setStartDate(LocalDate startDate){
        this.startDate = startDate;
    }

    public LocalDate getEndDate(){
        return endDate;
    }
    public void setEndDate(LocalDate endDate){
        this.endDate = endDate;
    }

    public LocalDateTime getTimeCreated(){
        return timeCreated;
    }
    public void setTimeCreated(LocalDateTime timeCreated){
        this.timeCreated = timeCreated;
    }
}
