package com.team26.diettracker.Dto;

public class MealIPlanRequest {
    private int userId; // not sure if we need this, so feel free to remove
    private String planName;
    private String description;

    // followed the second screenshot provided in the discord of the tables, but feel free to make changes. - Olivia

    public MealIPlanRequest(){}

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
}
