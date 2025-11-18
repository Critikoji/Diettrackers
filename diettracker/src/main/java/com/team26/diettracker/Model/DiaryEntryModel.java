package com.team26.diettracker.Model;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class DiaryEntryModel {
    private int entryid;
    private int userid; // linked to the user
    private int foodid; // linked to the food item 
    private String mealType; // e.g., breakfast, lunch, dinner, snack
    private double quantity;
    private LocalDate entryDate;
    private double water_intake_ml; //water intake in milliliters because thay's the same unit as in the database
    private LocalDateTime time_created; // when the entry was created or last updated


    public int getEntryId() {
        return entryid;
    }
    public void setEntryId(int entryid) {
        this.entryid = entryid;
    }

    public int getUserId() {
        return userid;
    }
    public void setUserId(int userid) {
        this.userid = userid;
    }

    public int getFoodId() {
        return foodid;
    }
    public void setFoodId(int foodid) {
        this.foodid = foodid;
    }

    public String getMealType() {
        return mealType;
    }
    public void setMealType(String mealType) {
        this.mealType = mealType;
    }

    public double getQuantity() {
        return quantity;
    }
    public void setQuantity(double quantity) {
        this.quantity = quantity;
    }

    public LocalDate getEntryDate() {
        return entryDate;
    }
    public void setEntryDate(LocalDate entryDate) {
        this.entryDate = entryDate;
    }

    public double getWaterIntakeMl() {
        return water_intake_ml;
    }
    public void setWaterIntakeMl(double water_intake_ml) {
        this.water_intake_ml = water_intake_ml;
    }
    
    public LocalDateTime getTimeCreated() {
        return time_created;
    }
    public void setTimeCreated(LocalDateTime time_created) {
        this.time_created = time_created;
    }
}
