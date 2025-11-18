package com.team26.diettracker.Controller;

import com.team26.diettracker.Dto.MealItemRequest;
import com.team26.diettracker.Model.MealItemModel;
import com.team26.diettracker.Repositories.MealItemRepository;
import com.team26.diettracker.Utility.ApiResponse;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/mealitem")
public class MealItemController {
    private final MealItemRepository mealItemRepository;

    public MealItemController(){
        this.mealItemRepository = new MealItemRepository();
    }

    // add an item to the meal plan
    @PostMapping("/add")
    public ApiResponse<Void> addMealItem(@RequestBody MealItemRequest req){
        try{
            boolean success = mealItemRepository.addMealItem(req);
            return success ? new ApiResponse<>(true, "Meal item added") : new ApiResponse<>(false, "failed to add the meal item");
        } catch (Exception e){
            return new ApiResponse<>(false, "error: " + e.getMessage());
        }
    }

    // get food items for a plan
    @GetMapping("/plan/{planid}")
    public ApiResponse<List<MealItemModel>> getItemsByPlan(@PathVariable int planId){
        try{
            List<MealItemModel> items = mealItemRepository.getItemsByPlan(planId);
            return new ApiResponse<>(true, "meal items retrieved", items);
        } catch (Exception e){
            return new ApiResponse<>(false, "error: "+ e.getMessage());
        }
    }

    // delete a meal item
    @DeleteMapping("/{itemid}")
    public ApiResponse<Void> deleteMealItem(@PathVariable int itemId){
        try{
            boolean success = mealItemRepository.deleteMealItem(itemId);
            return success ? new ApiResponse<>(true, "meal item detected") : new ApiResponse<>(false, "failed to delete meal item");
        } catch (Exception e){
            return new ApiResponse<>(false, "error: "+e.getMessage());
        }
    }


    
}
