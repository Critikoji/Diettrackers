package com.team26.diettracker.Controller;

import com.team26.diettracker.Model.FoodModel;
import com.team26.diettracker.Repositories.FoodRepository;
import com.team26.diettracker.Utility.ApiResponse;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/foods")
@CrossOrigin("*")
public class FoodController{
    private final FoodRepository foodRepository;

    public FoodController(FoodRepository foodRepository){
        this.foodRepository = foodRepository;
    }

    // add a food item
    @PostMapping
    public ApiResponse<Void> addFood(@RequestBody FoodModel req){
        try{
            int rows = foodRepository.save(req);
            boolean success = rows > 0;
            return success ? new ApiResponse<>(true, "Food item added") : new ApiResponse<>(false, "failed to add food item");
        } catch (Exception e){
            return new ApiResponse<>(false, "server error: " + e.getMessage());
        }
    }

    // get all by category
    @GetMapping("/category/{category}")
    public ApiResponse<List<FoodModel>> getFoodByCategory(@PathVariable String category){
        try{
            List<FoodModel> list = foodRepository.getAllFoods().stream().filter(food -> food.getCategory().equalsIgnoreCase(category)).toList();
            return new ApiResponse<>(true, "Foods fetched: ", list);
        } catch (Exception e){
            return new ApiResponse<>(false, "server error: "+ e.getMessage());
        }
    }

    // get all food

    @GetMapping("/all")
    public ApiResponse<List<FoodModel>> getAllFood(){
        try{
            List<FoodModel> list = foodRepository.getAllFoods();
            return new ApiResponse<>(true, "all foods fetched: ", list);
            
        } catch (Exception e){
            return new ApiResponse<>(false, "server error: " + e.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    public ApiResponse<Void> deleteFood(@PathVariable int id) {
        try {
            FoodModel food = foodRepository.getFoodById(id);
            if (food == null) {
                return new ApiResponse<>(false, "Food item not found");
            }
            int rowsAffected = foodRepository.deleteFoodById(id);
            if (rowsAffected > 0) {
                return new ApiResponse<>(true, "Food item deleted successfully");
            } else {
                return new ApiResponse<>(false, "Failed to delete food item");
            }
        } catch (Exception e) {
            return new ApiResponse<>(false, "server error: " + e.getMessage());
        }
    }


}