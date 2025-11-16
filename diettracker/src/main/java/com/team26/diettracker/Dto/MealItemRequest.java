package com.team26.diettracker.Dto;

public class MealItemRequest {
    private int planId; // again, feel free to make changes :) - Olivia
    private int foodId;
    private double quantity;

    public MealItemRequest(){}

    public int getPlanId(){
        return planId;
    }
    public void setPlanId(int planId){
        this.planId = planId;
    }

    public int getFoodId(){
        return foodId;
    }
    public void setFoodId(int foodId){
        this.foodId = foodId;
    }

    public double getQuantity(){
        return quantity;
    }
    public void setQuantity(double quantity){
        this.quantity = quantity;
    }
}
