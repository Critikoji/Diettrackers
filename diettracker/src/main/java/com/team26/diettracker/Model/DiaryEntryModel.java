package com.team26.diettracker.Model;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class DiaryEntryModel {
    private int entryId;
    private int userid; // linked to the user
    private int food_id; // linked to the food item
    private String entryName;
    private String meal_type; // e.g., breakfast, lunch, dinner, snack
    private double quantity;
    private LocalDate entry_Date;
    private double water_intake_ml; //water intake in milliliters because thay's the same unit as in the database
    private LocalDateTime time_created; // when the entry was created or last updated


    public int getEntryId() {
        return entryId;
    }
    public void setEntryId(int entryId) {
        this.entryId = entryId;
    }

    public int getUserId() {
        return userid;
    }
    public void setUserId(int userid) {
        this.userid = userid;
    }

    public int getFoodId() {
        return food_id;
    }
    public void setFoodId(int food_id) {
        this.food_id = food_id;
    }

    public String getEntryName() {
        return entryName;
    }
    public void setEntryName(String entryName) {
        this.entryName = entryName;
    }

    public String getMealType() {
        return meal_type;
    }
    public void setMealType(String meal_type) {
        this.meal_type = meal_type;
    }

    public double getQuantity() {
        return quantity;
    }
    public void setQuantity(double quantity) {
        this.quantity = quantity;
    }

    public LocalDate getEntryDate() {
        return entry_Date;
    }
    public void setEntryDate(LocalDate entry_Date) {
        this.entry_Date = entry_Date;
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
