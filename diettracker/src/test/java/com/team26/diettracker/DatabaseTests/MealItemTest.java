package com.team26.diettracker.DatabaseTests;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.team26.diettracker.Repositories.MealItemRepository;

//if you've just added a meal then you can use this file to see if your entry has been included in the database


public class MealItemTest {

    private MealItemRepository mealItemRepository;

    @BeforeEach
    public void setUp() {
        mealItemRepository = new MealItemRepository();
    }

    @Test //run this only! 
    //displays the existing tables in the database! 
    public void ShowMealItems(){
        ShowTable.printTable("meal_items");
    }

    
/*Methods to try

    @Test
    public void AddMealItem() {
        MealItemRequest req = new MealItemRequest();
        req.setPlanId(2);
        req.setFoodId(2);
        req.setQuantity(5);

        boolean added = mealItemRepository.addMealItem(req);
        assertTrue(added, "Meal item added!");
    }

    @Test
    public void GetItemsByPlan() {
        MealItemRequest req = new MealItemRequest();
        req.setPlanId(2);
        req.setFoodId(2);
        req.setQuantity(2);

        boolean added = mealItemRepository.addMealItem(req);
        assertTrue(added, "Meal item added!");

        List<MealItemModel> items = mealItemRepository.getItemsByPlan(req.getPlanId());
        assertNotNull(items);
        assertTrue(items.stream().anyMatch(item -> item.getFoodId() == req.getFoodId() && item.getQuantity() == req.getQuantity()));

        ShowTable.printTable("meal_items");
    }

    @Test
    //intended to  deleethe role with the exact same entries 
    public void testDeleteMealItem() {
        MealItemRequest req = new MealItemRequest();
        req.setPlanId(1);
        req.setFoodId(1);
        req.setQuantity(2);

        boolean added = mealItemRepository.addMealItem(req);
        assertTrue(added, "Meal item added! ");

        List<MealItemModel> items = mealItemRepository.getItemsByPlan(req.getPlanId());
        assertFalse(items.isEmpty());

        int itemId = items.get(0).getMealItemId();

        boolean deleted = mealItemRepository.deleteMealItem(itemId);
        assertTrue(deleted, "Meal item deleted!");
        
        ShowTable.printTable("meal_items");
    }
    */
}
