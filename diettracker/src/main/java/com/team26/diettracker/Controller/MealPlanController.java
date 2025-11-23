package com.team26.diettracker.Controller;

import com.team26.diettracker.Dto.MealPlanRequest;
import com.team26.diettracker.Model.MealPlanModel;
import com.team26.diettracker.Repositories.MealPlanRepository;
import com.team26.diettracker.Utility.ApiResponse;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/meal_plans")
public class MealPlanController {
    private final MealPlanRepository mealPlanRepository;

    public MealPlanController(){
        this.mealPlanRepository = new MealPlanRepository();
    }

    // create a plan
    @PostMapping("/create")
    public ApiResponse<Void> createMealPlan(@RequestBody MealPlanRequest req){
        try{
            boolean success = mealPlanRepository.createMealPlan(req);
            return success ? new ApiResponse<>(true, "meal plan was created successfully.") : new ApiResponse<>(false, "failed to create meal plan");

        } catch(Exception e){
            return new ApiResponse<>(false, "Error: "+ e.getMessage());
        }
    }

    // fetch all user plans
    @GetMapping("/user/{userid}")
    public ApiResponse<List<MealPlanModel>> getUserMealPlans(@PathVariable int userid){
        try{
            List<MealPlanModel> plans = mealPlanRepository.getMealPlansByUser(userid);
            return new ApiResponse<>(true, "meal plans retrieved: ", plans);

        }catch (Exception e){
            return new ApiResponse<>(false, "error: " + e.getMessage());
        }
    }

    // delete a plan
    @DeleteMapping("/{plan_id}")
    public ApiResponse<Void> deletePlan(@PathVariable int planId){
        try{
            boolean success = mealPlanRepository.deleteMealPlan(planId);
            return success ? new ApiResponse<>(true, "meal plan detected") : new ApiResponse<>(false, "failed to delete the meal plan");
        } catch (Exception e){
            return new ApiResponse<>(false, "error: " + e.getMessage());
        }
    }
}
