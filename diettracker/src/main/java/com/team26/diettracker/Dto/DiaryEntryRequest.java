package com.team26.diettracker.Dto;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class DiaryEntryRequest {
    private int entryid;
    private int userid; // linked to the user
    private int foodid; // linked to the food item 
    private String mealType; // e.g., breakfast, lunch, dinner, snack
    private double quantity;
    private LocalDate entryDate;
    private double water_intake_ml; //water intake in milliliters because thay's the same unit as in the database
    private LocalDateTime time_created; // when the entry was created or last updated

    // needs the setters and getters :)
    public int getentryid() {
        return entryid;
    }
    public void setentryid(int entryid) {
        this.entryid = entryid;
    }

    public int getuserid() {
        return userid;
    }
    public void setuserid(int userid) {
        this.userid = userid;
    }

    public int getfoodid() {
        return foodid;
    }
    public void setfoodid(int foodid) {
        this.foodid = foodid;
    }

    public String getmealType() {
        return mealType;
    }
    public void setmealType(String mealType) {
        this.mealType = mealType;
    }

    public double getquantity() {
        return quantity;
    }
    public void setquantity(double quantity) {
        this.quantity = quantity;
    }

    public LocalDate getentryDate() {
        return entryDate;
    }
    public void setentryDate(LocalDate entryDate) {
        this.entryDate = entryDate;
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
