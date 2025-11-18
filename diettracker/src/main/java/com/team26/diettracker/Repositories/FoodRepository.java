package  com.team26.diettracker.Repositories;

import com.team26.diettracker.DB.lib.DBConnection;
//import com.team26.diettracker.Dto.FoodRequest;
import com.team26.diettracker.Model.FoodModel;
import java.util.List;
import java.util.ArrayList;
import java.sql.*;

public class FoodRepository{
    public boolean addFood(FoodModel req){
        String sql = "INSERT INTO FoodLog (foodname, serving_size, serving_unit, calories, protein_g, fats_g, sugar_g, potassium_mg, fiber_g, category)" + "VALUES(?,?,?,?,?,?,?,?,?,?,?)";

        try(Connection conn = DBConnection.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)){
            stmt.setString(1, req.getFoodName());
            stmt.setDouble(2, req.getservingSize());
            stmt.setString(3, req.getservingUnit());
            stmt.setDouble(4, req.getCalories());
            stmt.setDouble(5, req.getProtein());
            stmt.setDouble(6, req.getFat());
            stmt.setDouble(7, req.getSugar());
            stmt.setDouble(8, req.getPotassium());
            stmt.setDouble(9, req.getFiber());
            stmt.setString(10, req.getCategory());

            return stmt.executeUpdate()>0;

        } catch (Exception e){
            e.printStackTrace();
            return false;
        }
    }

    // get food by category
    public List<FoodModel> getFoodByCategory(String category){
        List<FoodModel> list = new ArrayList<>();
        String sql = "SELECT * FROM FoodLog WHERE category = ?";

        try(Connection conn = DBConnection.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)){

            stmt.setString(1, category);

            ResultSet rs = stmt.executeQuery();

            while(rs.next()){
                list.add(mapFood(rs));
            }
        } catch (Exception e){
            e.printStackTrace();
        }
        return list;
    }


    // get all food items
    public List<FoodModel> getAllFood(){
        List<FoodModel> list = new ArrayList<>();
        String sql = "SELECT * FROM FoodLog";

        try(Connection conn = DBConnection.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql); ResultSet rs = stmt.executeQuery()){
            while(rs.next()){
                list.add(mapFood(rs));
            }
        }catch (Exception e){
            e.printStackTrace();
        }

        return list;
        
    }


// find food by ID
    public FoodModel findById(int id){
        String sql = "SELECT * FROM FoodLog WHERE food_id = ?";
        try(Connection conn = DBConnection.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)){
            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();

            if(rs.next()) return mapFood(rs);
        } catch (Exception e){
            e.printStackTrace();
        }
        return null;
    }

    private FoodModel mapFood(ResultSet rs) throws SQLException{
        FoodModel f = new FoodModel();
        f.setFoodId(rs.getInt("food_id"));
        f.setFoodName(rs.getString("foodname"));
        f.setservingSize(rs.getDouble("serving_size"));
        f.setservingUnit(rs.getString("serving_unit"));
        f.setCalories(rs.getDouble("calories"));
        f.setProtein(rs.getDouble("protein_g"));
        f.setFat(rs.getDouble("fats_g"));
        f.setSugar(rs.getDouble("sugar_g"));
        f.setPotassium(rs.getDouble("potassium_mg"));
        f.setFiber(rs.getDouble("fiber_g"));
        f.setCategory(rs.getString("category"));
        return f;
    }

}