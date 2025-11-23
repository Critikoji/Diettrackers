package com.team26.diettracker.Repositories;

import com.team26.diettracker.Model.FoodModel;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
import org.springframework.jdbc.core.RowMapper; //interface for fetching db results

import java.sql.ResultSet;
import java.util.List;

@Repository
public class FoodRepository {
    private final JdbcTemplate jdbc;

    public FoodRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    //row mapper for mapping db results
    private final RowMapper<FoodModel> mapper = (ResultSet rs, int rowNum) -> {
        FoodModel food = new FoodModel();
        food.setFoodID(rs.getInt("food_id"));
        food.setFoodName(rs.getString("foodname"));
        food.setCalories(rs.getDouble("calories"));
        food.setProtein(rs.getDouble("protein_g"));
        food.setCarbs(rs.getDouble("carbs_g"));
        food.setFat(rs.getDouble("fats_g"));
        food.setSugar(rs.getDouble("sugar_g"));
        food.setFiber(rs.getDouble("fiber_g"));
        food.setPotassium(rs.getDouble("potassium_mg"));
        food.setCategory(rs.getString("category"));
        return food;
    };

    public List<FoodModel> getAllFoods() {
        return jdbc.query("SELECT * FROM foods", mapper);
    }
    public FoodModel getFoodById(int food_id) {
        return jdbc.queryForObject("SELECT * FROM foods WHERE food_id = ?", mapper, food_id);
    }

public int save(FoodModel food) {
        return jdbc.update(
                "INSERT INTO foods (foodname, calories, protein_g, carbs_g, fats_g, sugar_g, fiber_g, potassium_mg, category) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)",
                food.getFoodName(),
                food.getCalories(),
                food.getProtein(),
                food.getCarbs(),
                food.getFat(),
                food.getSugar(),
                food.getFiber(),
                food.getPotassium(),
                food.getCategory()
        );
    }

    public int deleteFoodById(int food_id) {
        return jdbc.update("DELETE FROM foods WHERE food_id = ?", food_id);
    }
}
