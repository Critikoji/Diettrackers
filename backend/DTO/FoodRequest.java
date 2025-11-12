package backend.Dto;

public class FoodRequest{
    private String foodName;
    private int calories;
    private String mealType; // will this be needed if we're doing the website frontend/dropdown for meal types?
    private Long userId; // use this as a link to the user 

    // setters and getters

    public String getfoodName(){
        return foodName;
    }
    public void setfoodName(String foodName){
        this.foodName = foodName;
    }

    public int getCalories(){
        return calories;
    }
    public void setCalories(int calories){
        this.calories = calories;
    }

    public String getmealType(){
        return mealType;
    }
    public void setmealType(String mealType){
        this.mealType = mealType;
    }

    public Long getuserId(){
        return userId;
    }
    public void setuserId(Long userId){
        this.userId = userId;
    }
}