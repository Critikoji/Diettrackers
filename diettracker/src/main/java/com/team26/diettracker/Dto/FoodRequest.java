package com.team26.diettracker.Dto;

public class FoodRequest{
    private int food_id;
    private String foodname;
    private int calories;
    private double protein_g;
    private double carbs_g;
    private double fat_g;
    private double potassium_mg; 
    private double fiber_mg;
    private String foodCategory;
    
    /*private String mealType; // will this be needed if we're doing the website frontend/dropdown for meal types?
   /* this will go under the meal type as a composite */
    
    /*It doesn't have to be included but there needs to be other efficient way for to select so fourth
     * if you have another idea that would be better feel free to change it. Though bare in mind that the 
     * task does ask us to at least feature a dropdown for the food items - Kelvin
      */

    /*Have a look at the database schema to have an idea on the attributes it will be in the MVP diagrams */
    /*Any changes are welcome. */

    private String userid; // use this as a link to the user 
                            
    public int getfoodid() {
        return food_id;
    }
    public void setfoodid(int food_id) {
        this.food_id = food_id;
    }

    public String getfoodname() {
        return foodname;
    }

    public void setfoodname(String foodname) {
        this.foodname = foodname;
    }

    public int getcalories() {
        return calories;
    }

    public void setcalories(int calories) {
        this.calories = calories;
    }

    public double getprotein_g() {
        return protein_g;
    }

    public void setprotein_g(double protein_g) {
        this.protein_g = protein_g;
    }

    public double getcarbs_g() {
        return carbs_g;
    }

    public void setcarbs_g(double carbs_g) {
        this.carbs_g = carbs_g;
    }

    public double getfat_g() {
        return fat_g;
    }

    public void setfat_g(double fat_g) {
        this.fat_g = fat_g;
    }

    public double getpotassium_mg() {
        return potassium_mg;
    }

    public void setpotassium_mg(double potassium_mg) {
        this.potassium_mg = potassium_mg;
    }

    public double getfiber_mg() {
        return fiber_mg;
    }

    public void setfiber_mg(double fiber_mg) {
        this.fiber_mg = fiber_mg;
    }

    public String getfoodCategory() {
        return foodCategory;
    }

    public void setfoodCategory(String foodCategory) {
        this.foodCategory = foodCategory;
    }

    public String getuserid() {
        return userid;
    }

    public void setuserid(String userid) {
        this.userid = userid;
    }
}