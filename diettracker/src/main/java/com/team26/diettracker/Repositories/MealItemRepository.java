package com.team26.diettracker.Repositories;

import com.team26.diettracker.DB.lib.DBConnection;
import com.team26.diettracker.Dto.MealItemRequest;
import com.team26.diettracker.Model.MealItemModel;

import java.sql.*;
import java.util.List;
import java.util.ArrayList;

public class MealItemRepository{
    public boolean addMealItem(MealItemRequest req){
        String sql = "INSERT INTO MealLog (plan_id, food_id, quantity) VALUES (?,?,?)";

        try(Connection conn = DBConnection.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)){
            stmt.setInt(1, req.getPlanId());
            stmt.setInt(2, req.getFoodId());
            stmt.setDouble(3, req.getQuantity());

            return stmt.executeUpdate()>0;
        } catch (Exception e){
            e.printStackTrace();
            return false;
        }
    }

    // get all meal items (in a specific plan)
    public List<MealItemModel> getItemsByPlan(int planId){
        List<MealItemModel> items = new ArrayList<>();

        String sql = "SELECT * FROM MealLog WHERE plan_id = ?";

        try(Connection conn = DBConnection.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)){

            stmt.setInt(1, planId);
            ResultSet rs = stmt.executeQuery();

            while(rs.next()){
                MealItemModel item = new MealItemModel();
                item.setMealItemId(rs.getInt("meal_item_id"));
                item.setPlanId(rs.getInt("plan_id"));
                item.setFoodId(rs.getInt("food_id"));
                item.setQuantity(rs.getDouble("quantity"));

                items.add(item);
            }
        } catch(Exception e){
            e.printStackTrace();
        }
        return items;
    }


    // delete a meal item
    public boolean deleteMealItem(int itemId){
        String sql = "DELETE FROM MealLog WHERE meal_item_id = ?";

        try(Connection conn = DBConnection.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)){

            stmt.setInt(1, itemId);
            return stmt.executeUpdate()>0;

        } catch (Exception e){
            e.printStackTrace();
            return false;
        }
        
    }
}