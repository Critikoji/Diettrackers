package com.team26.diettracker.Dto;

//import org.springframework.data.jpa.repository.query.EqlParser.StartContext;

public class GoalRequest {
    private int userId; // not sure if we need this, so feel free to remove
    private String goalType;
    private String nutrient;
    private String startDate;
    private String endDate;
    private double target;

    public GoalRequest(){}

    public int getUserID(){
        return userId;
    }
    public void setUserID(int userId){
        this.userId = userId;
    }

    public String getGoalType(){
        return goalType;
    }
    public void setGoalType(String goalType){
        this.goalType = goalType;
    }

    public String getNutrient(){
        return nutrient;
    }
    public void setNutrient(String nutrient){
        this.nutrient = nutrient;
    }

    public String setStartDate(){
        return startDate;
    }
    public void getStartDate(String startDate){
        this.startDate = startDate;
    }

    public String getEndDate(){
        return endDate;
    }
    public void setEndDate(String endDate){
        this.endDate = endDate;
    }

    public double getTarget(){
        return target;
    }
    public void setTarget(double target){
        this.target = target;
    }
}
