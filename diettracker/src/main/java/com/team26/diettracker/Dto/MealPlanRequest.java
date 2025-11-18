package com.team26.diettracker.Dto;

public class MealPlanRequest{
    private int userId; 
    private String planName;
    private String description;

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
}
