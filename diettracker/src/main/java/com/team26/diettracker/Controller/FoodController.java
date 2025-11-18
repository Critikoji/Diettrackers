package com.team26.diettracker.Controller;

import com.team26.diettracker.Model.FoodModel;
import com.team26.diettracker.Repositories.FoodRepository;
import com.team26.diettracker.Utility.ApiResponse;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/food")
public class FoodController{
    private final FoodRepository foodRepository;

    public FoodController(){
        this.foodRepository = new FoodRepository();
    }

    // add a food item
    @PostMapping("/add")
    public ApiResponse<Void> addFood(@RequestBody FoodModel req){
        try{
            boolean success = foodRepository.addFood(req);
            return success ? new ApiResponse<>(true, "Food item added") : new ApiResponse<>(false, "failed to add food item");
        } catch (Exception e){
            return new ApiResponse<>(false, "server error: " + e.getMessage());
        }
    }

    // get all food
    @GetMapping("/category/{category}")
    public ApiResponse<List<FoodModel>> getFoodByCategory(@PathVariable String category){
        try{
            List<FoodModel> list = foodRepository.getFoodByCategory(category);
            return new ApiResponse<>(true, "Foods fetched: ", list);
        } catch (Exception e){
            return new ApiResponse<>(false, "server error: "+ e.getMessage());
        }
    }

    // get all food

    @GetMapping("/all")
    public ApiResponse<List<FoodModel>> getAllFood(){
        try{
            List<FoodModel> list = foodRepository.getAllFood();
            return new ApiResponse<>(true, "all foods fetched: ", list);
            
        } catch (Exception e){
            return new ApiResponse<>(false, "server error: " + e.getMessage());
        }
    }
}