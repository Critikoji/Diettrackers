package com.team26.diettracker.Dto;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class DiaryEntryRequest {
    private int entry_id;
    private int userid; // linked to the user
    private int food_id; // linked to the food item 
    private String meal_type; // e.g., breakfast, lunch, dinner, snack
    private double quantity;
    private LocalDate entry_date;
    private double water_intake_ml; //water intake in milliliters because thay's the same unit as in the database
    private LocalDateTime time_created; // when the entry was created or last updated

    // needs the setters and getters :)
    public int getEntryID() {
        return entry_id;
    }
    public void seEntryID(int entry_id) {
        this.entry_id = entry_id;
    }

    public int getuserid() {
        return userid;
    }
    public void setuserid(int userid) {
        this.userid = userid;
    }

    public int getFoodId() {
        return food_id;
    }
    public void setFoodId(int food_id) {
        this.food_id = food_id;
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
        return entry_date;
    }
    public void setEntryDate(LocalDate entry_date) {
        this.entry_date = entry_date;
    }

    public double getwater_intake_ml() {
        return water_intake_ml;
    }
    public void setwater_intake_ml(double water_intake_ml) {
        this.water_intake_ml = water_intake_ml;
    }
    
    public LocalDateTime gettime_created() {
        return time_created;
    }
    public void settime_created(LocalDateTime time_created) {
        this.time_created = time_created;
    }
}
