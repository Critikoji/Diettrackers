package com.team26.diettracker.Controller;

import java.util.List;

//additional imports for mapping
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.team26.diettracker.Model.FoodModel;
import com.team26.diettracker.Repositories.FoodRepository;
import com.team26.diettracker.Utility.ApiResponse;

@RestController
@RequestMapping("/api/foods")
@CrossOrigin("*")
public class FoodController {
    private final FoodRepository foodRepository;

    public FoodController(FoodRepository foodRepository) {
        this.foodRepository = foodRepository;
    }

    // add a food item
    @PostMapping(value = "")
    public ApiResponse<Void> addFood(@RequestBody FoodModel req) {
        System.out.println("Received POST /api/foods: " + req);
        try {
            int rows = foodRepository.save(req);
            boolean success = rows > 0;
            System.out.println("Saved rows: " + rows);
            return success ? new ApiResponse<>(true, "Food item added") : new ApiResponse<>(false, "failed to add food item");
        } catch (Exception e) {
            e.printStackTrace();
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