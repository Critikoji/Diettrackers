package com.team26.diettracker.Controller;

import com.team26.diettracker.Dto.GoalRequest;
import com.team26.diettracker.Model.GoalModel;
import com.team26.diettracker.Repositories.GoalRepository;
import com.team26.diettracker.Utility.ApiResponse;
import org.springframework.web.bind.annotation.*;
import java.util.List;


@RestController
@RequestMapping("/api/goals")
public class GoalController {
    private final GoalRepository goalRepository;
    public GoalController(){
        this.goalRepository = new GoalRepository();
    }

    // create a goal
    @PostMapping("/create")
    public ApiResponse<Void> createGoal(@RequestBody GoalRequest req){
        try{
            boolean success = goalRepository.createGoal(req);
            return success ? new ApiResponse<>(true, "Goal created") : new ApiResponse<>(false, "failed to create goal");

        } catch (Exception e){
            return new ApiResponse<>(false, "Error: " + e.getMessage());
        }
    }

    // fetch the user's goals
    @GetMapping("/user/{userid}")
    public ApiResponse<List<GoalModel>> getUserGoals(@PathVariable int userid){
        try{
            List<GoalModel> goals = goalRepository.getGoalsByUser(userid);
            return new ApiResponse<>(true, "Goals Retrieved", goals);
        } catch (Exception e){
            return new ApiResponse<>(false, "Error: " + e.getMessage());
        }
    }

    // delete goal
    @DeleteMapping("/{goal_id}")
    public ApiResponse<Void> deleteGoal(@PathVariable int goalId){
        try{
            boolean success = goalRepository.deleteGoal(goalId);
            return success ? new ApiResponse<>(true, "Goal detected") : new ApiResponse<>(false, "Failed to delete the goal");
        } catch (Exception e){
            return new ApiResponse<>(false, "Error: " + e.getMessage());
        }
    }
}
