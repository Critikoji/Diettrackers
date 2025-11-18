package com.team26.diettracker.Model;

public class MealItemModel {
    private int mealItemId;
    private int planId;
    private int foodId;
    private double quantity;

    public MealItemModel(){}

    public MealItemModel(int mealItemId, int planId, int foodId, double quantity){
        this.mealItemId = mealItemId;
        this.planId = planId;
        this.foodId = foodId;
        this.quantity = quantity;
    }

    public int getMealItemId(){
        return mealItemId;
    }
    public void setMealItemId(int mealItemId){
        this.mealItemId = mealItemId;
    }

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
