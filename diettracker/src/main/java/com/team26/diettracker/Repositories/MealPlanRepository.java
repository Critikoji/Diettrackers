package com.team26.diettracker.Repositories;

import com.team26.diettracker.DB.lib.DBConnection;
import com.team26.diettracker.Dto.MealPlanRequest;
import com.team26.diettracker.Model.MealPlanModel;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

// create meal plan (returns generated id)
public class MealPlanRepository{
    public boolean createMealPlan(MealPlanRequest req){
        String sql = "INSERT INTO meal_plans (userid, plan_name, description, total_calories, time_created)" + "VALUES (?,?,?, NOW())";

        try(Connection conn = DBConnection.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)){

            stmt.setInt(1, req.getUserId());
            stmt.setString(2, req.getPlanName());
            stmt.setString(3, req.getDescription());

            int affected = stmt.executeUpdate();

            return affected > 0;

        } catch (Exception e){
            e.printStackTrace();
            return false;
        }
    }

    //get plans for a user
    public List<MealPlanModel> getMealPlansByUser(int userId){
        List<MealPlanModel> plans = new ArrayList<>();

        String sql = "SELECT * FROM meal_plans WHERE userid = ? ORDER BY time_created DESC";

        try(Connection conn = DBConnection.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)){

            stmt.setInt(1,userId);
            ResultSet rs = stmt.executeQuery();

            while(rs.next()){
                plans.add(mapPlan(rs));
            }

        } catch(Exception e){
            e.printStackTrace();
        }
        return plans;
    }

    // delete a meal plan
    public boolean deleteMealPlan(int planId){
        String sql = "DELETE FROM meal_plans WHERE plan_id = ?";

        try(Connection conn = DBConnection.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)){

            stmt.setInt(1, planId);
            return stmt.executeUpdate()>0;

        }catch (Exception e){
            return false;
        }

    }

    public MealPlanModel findById(int id){
        String sql = "SELECT * FROM meal_plans WHERE plan_id = ?";

        try(Connection conn = DBConnection.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)){

            stmt.setInt(1, id); //change the parameter index to 1! 
            ResultSet rs = stmt.executeQuery();

            if(rs.next()) return mapPlan(rs);
        } catch(Exception e){
        }
        return null;
    }

    private MealPlanModel mapPlan(ResultSet rs) throws SQLException{
        MealPlanModel plan = new MealPlanModel();
        plan.setPlanId(rs.getInt("plan_id"));
        plan.setUserId(rs.getInt("userid"));
        plan.setPlanName(rs.getString("plan_name"));
        plan.setDescription(rs.getString("description"));
        plan.setTotalCalories(rs.getDouble("total_calories"));
        plan.setTimeCreated(rs.getTimestamp("time_created").toLocalDateTime());
        return plan;
    }
}
