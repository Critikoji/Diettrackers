package com.team26.diettracker.Model;

public class FoodModel {

    private int foodId;

    private String foodName;
    private double calories;
    private double protein;
    private double carbs;
    private double fat;
    private double sugar;
    private double fiber;
    private double sodium;
    private double potassium;
    private double servingSize;
    private String category;
    private String servingUnit;

    //constructors for the JPA entity
    public FoodModel() {}

    public FoodModel(String foodName, double calories, double protein, double carbs,
                     double fat, double sugar, double fiber, double sodium) {
        this.foodName = foodName;
        this.calories = calories;
        this.protein = protein;
        this.carbs = carbs;
        this.fat = fat;
        this.sugar = sugar;
        this.fiber = fiber;
        this.sodium = sodium;
    }

    // even more setters and getters 
    public int getFoodId() {
        return foodId;
    }

    public void setFoodId(int foodId) {
        this.foodId = foodId;
    }

    public String getFoodName() {
        return foodName;
    }

    public void setFoodName(String foodName) {
        this.foodName = foodName;
    }

    public double getCalories() {
        return calories;
    }

    public void setCalories(double calories) {
        this.calories = calories;
    }

    public double getProtein() {
        return protein;
    }

    public void setProtein(double protein) {
        this.protein = protein;
    }

    public double getCarbs() {
        return carbs;
    }

    public void setCarbs(double carbs) {
        this.carbs = carbs;
    }

    public double getPotassium() {
        return potassium;
    }

    public void setPotassium(double potassium) {
        this.potassium = potassium;
    }

    public double getFat() {
        return fat;
    }

    public void setFat(double fat) {
        this.fat = fat;
    }

    public double getSugar() {
        return sugar;
    }

    public void setSugar(double sugar) {
        this.sugar = sugar;
    }

    public double getFiber() {
        return fiber;
    }

    public void setFiber(double fiber) {
        this.fiber = fiber;
    }

    public double getSodium() {
        return sodium;
    }

    public void setSodium(double sodium) {
        this.sodium = sodium;
    }

    public double getservingSize(){
        return servingSize;
    }
    public void setservingSize(double servingSize){
        this.servingSize = servingSize;
    }

    public String getservingUnit(){
        return servingUnit;
    }
    public void setservingUnit(String servingUnit){
        this.servingUnit = servingUnit;
    }

    public String getCategory(){
        return category;
    }
    public void setCategory(String category){
        this.category = category;
    }
}
