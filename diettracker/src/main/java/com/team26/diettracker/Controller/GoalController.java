package com.team26.diettracker.Controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.team26.diettracker.Dto.GoalRequest;
import com.team26.diettracker.Model.GoalModel;
import com.team26.diettracker.Repositories.GoalRepository;
import com.team26.diettracker.Utility.ApiResponse;


@RestController
@RequestMapping("/api/goal")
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
    @DeleteMapping("/{goalId}")
    public ApiResponse<Void> deleteGoal(@PathVariable int goalId){
        try{
            boolean success = goalRepository.deleteGoal(goalId);
            return success ? new ApiResponse<>(true, "Goal detected") : new ApiResponse<>(false, "Failed to delete the goal");
        } catch (Exception e){
            return new ApiResponse<>(false, "Error: " + e.getMessage());
        }
    }
}
