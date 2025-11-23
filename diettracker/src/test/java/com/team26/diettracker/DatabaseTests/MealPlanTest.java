package com.team26.diettracker.DatabaseTests;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.team26.diettracker.Repositories.MealPlanRepository;

//if you've submitted your meal plan then you can use this file to see if your entry has been included in the database

public class MealPlanTest {

    private MealPlanRepository mealPlanRepository;
    @BeforeEach
    public void setUp() {
        mealPlanRepository = new MealPlanRepository();
    }
    @Test //run this only
    //displays the existing tables in the database! 
    public void ShowMealPlans(){
        ShowTable.printTable("meal_plans");
    }

/*Methods to try 
    @Test
    public void AddMealPlan() {
        MealPlanRequest req = new MealPlanRequest();
        req.setUserId(1);
        req.setPlanName("Lose Weight"); //you can change the rest of the values if needed
        req.setDescription("I want to lost at least 50kg ");
        req.setTotalCalories(450.8);

        boolean created = mealPlanRepository.createMealPlan(req);
        assertTrue(created, "Meal Plan added!");

        List<MealPlanModel> plans = mealPlanRepository.getMealPlansByUser(req.getUserId());
        assertNotNull(plans);
        assertTrue(plans.stream().anyMatch(p -> "Test Plan".equals(p.getPlanName())));

        ShowTable.printTable("meal_plans");
    }

    @Test
    public void testDeleteMealPlan() {
        MealPlanRequest req = new MealPlanRequest(); //can't get this to work will sort out later!
        req.setUserId(1);  
        req.setPlanName("Delete Test Plan");
        req.setDescription("Plan deleted!");

        boolean created = mealPlanRepository.createMealPlan(req);
        assertTrue(created, "Meal Plan added!");

        List<MealPlanModel> plans = mealPlanRepository.getMealPlansByUser(req.getUserId());
        assertFalse(plans.isEmpty());

        int planId = plans.get(0).getPlanId();

        boolean deleted = mealPlanRepository.deleteMealPlan(planId);
        assertTrue(deleted, "Meal plan should be deleted successfully");

        ShowTable.printTable("meal_plans");
    }
        */
}
