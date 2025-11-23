package com.team26.diettracker.DatabaseTests;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.team26.diettracker.Repositories.GoalRepository;
//if you've added your goals then you can use this file to see if your entry has been included in the database
public class GoalTest {

    private GoalRepository goalRepository;

    @BeforeEach
    public void setUp() {
        goalRepository = new GoalRepository();
    }

    @Test //displays the existing tables in the database! 
    public void ShowGoals(){
        ShowTable.printTable("goals");
    }

/*Methods to try 

    @Test
    public void testAddGoalAndGetGoalsByUser() {
        GoalModel goal = new GoalModel();
        goal.setUserId(1);
        goal.setGoalType("Weight Loss");
        goal.setNutrientName("Calories");
        goal.setTargetValue(2000.0);
        goal.setStartDate(LocalDate.now());
        goal.setEndDate(LocalDate.now().plusMonths(1));

        boolean added = goalRepository.addGoal(goal);
        assertTrue(added, "Goal added!");

        List<GoalModel> userGoals = goalRepository.getGoalsByUser(goal.getUserId());
        assertNotNull(userGoals);
        assertTrue(userGoals.stream().anyMatch(g -> "Weight Loss".equals(g.getGoalType())));
    }

    @Test
    public void testDeleteGoal() {
        GoalModel goal = new GoalModel();
        goal.setUserId(1);
        goal.setGoalType("Muscle Gain");
        goal.setNutrientName("Protein");
        goal.setTargetValue(150.0);
        goal.setStartDate(LocalDate.now());
        goal.setEndDate(LocalDate.now().plusMonths(1));

        boolean added = goalRepository.addGoal(goal);
        assertTrue(added, "Goal added!");

        boolean deleted = goalRepository.deleteGoal(goal.getGoalId());
    }
        */
}
