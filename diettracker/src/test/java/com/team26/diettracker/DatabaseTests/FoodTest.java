package com.team26.diettracker.DatabaseTests;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.datasource.DriverManagerDataSource;

import com.team26.diettracker.Repositories.FoodRepository;
//if you've inserted a food in the nutrition tracker then you can use this file to see if your entry has been included in the database

public class FoodTest { // DO NOT RUN EVERYTHING AT THE SAME TIME
    private FoodRepository foodRepository;

    @Test //run this only
    //displays the existing tables in the database! 
    public void ShowFoods(){
        ShowTable.printTable("foods");
    }
//SQL driver for connecting to the database
    @BeforeEach
    public void setUp() {
        DriverManagerDataSource dataSource = new DriverManagerDataSource();
        dataSource.setDriverClassName("com.mysql.cj.jdbc.Driver");
        dataSource.setUrl("jdbc:mysql://localhost:3306/dietmanagementdb"); 
        dataSource.setUsername("root"); 
        dataSource.setPassword("Critikoji123."); 

        JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

        foodRepository = new FoodRepository(jdbcTemplate);
    }

/*Methods to try 
    @Test //Finds the food by its name
    public void FindFoods() {
        List<FoodModel> foods = foodRepository.getAllFoods();
        //make sure that value is the same as the value in the database. Should be "Test Food"
        FoodModel fetchedFood = foods.stream().filter(f -> "Test Food".equals(f.getFoodName())).findFirst().orElse(null); 
        assertNotNull(fetchedFood);
        ShowTable.printTable("foods");
    }


    @Test //add a new food to the database
    public void addFood() {
        FoodModel food = new FoodModel();
        food.setFoodName("Pork Ribs");
        food.setCalories(3044.0);
        food.setProtein(153.0);
        food.setCarbs(25.0);
        food.setFat(37.0);
        food.setSugar(3.0);
        food.setPotassium(353.0);
        food.setFiber(6.0);
        food.setCategory("Dinner");

        int result = foodRepository.save(food);
        ShowTable.printTable("foods");
    }

    @Test //get all foods
    public void GetAllFood() {
        List<FoodModel> foods = foodRepository.getAllFoods();
        assertNotNull(foods);
        assertTrue(foods.size() >= 0);
    }

    @Test //get all foods by category
    public void GetFoodByCategory() {
        List<FoodModel> foods = foodRepository.getAllFoods().stream().filter(f -> "Test Category".equalsIgnoreCase(f.getCategory())).toList();
        assertNotNull(foods);
        }

    @Test //deletes a food from the database. 
    public void deleteFoodById() {
        List<FoodModel> foods = foodRepository.getAllFoods();
        FoodModel insertedFood = foods.get(1);
        int deleteResult = foodRepository.deleteFoodById(insertedFood.getFoodId());
        assertEquals(1, deleteResult);

        ShowTable.printTable("foods");
    }
         */
}
