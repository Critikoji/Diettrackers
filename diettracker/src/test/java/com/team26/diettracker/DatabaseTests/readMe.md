## Test files
These tests are made to check if the data from the frontend is in the database 


However, I've made some testing frameworks via JUnit so that you can have a play around with the different methods that were implemented by Olivia in the repository files. Some of these tests may either insert or delete values in the Databas. Bare in mind some of these may not work properly however. 

Also to note that the `ShowTable` method only shows you the table e.g. results of a table being appended or deleted and may not work specified queires such as filtering like MySQL can.

## Important 
* Please ensure that you have installed **Maven for Java** and **SpringBoot Extension Pack** in Vscode before testing any of these methods. otherwhise it will not work.
* Also ensure you are using a version of Java that is compatible to the version that Maven is running under. In this instance you need **Java 21.0.9 (Java/JDK SE21)** 
  * You can check which version of Java you are using via running `java -v` in the terminal
  * If you're running an outdated version [watch this video on how to update it](https://www.youtube.com/shorts/JvNh4yjNpt0?feature=share)
  * If all else don't work make sure to have a `JAVA_HOME` in your environment variable. To Do this on Windows
    *  Type on your search bar **Environment Varible** and click on **Edit the System Environment Variables**
    * Click **Environment Variable** > **New (Under User Variables)**
    * Write `JAVA_HOME` as the **Variable name** and browse the location of the JDK installation e.g. `C:\Program Files\Eclipse Adoptium\jdk-21.0.9.10-hotspot` as the **Variable Value**
* Make sure to open the `diettracker` folder on vsCode and not the fully cloned repository you made as that's where the package is. If you do open the cloned repository the entire code will recieve errors 

## How To Use
#### ShowTable (Main Use)
1) Run the `Test` annotation on the `Show[TableNames] e.g. ShowMealPlans` methods and the database will show. The formatting is not the best unfortunately.

#### Testing methods
1) Select the method you want to test e.g. `FoodTest.java` 
2) Find a method you want to run e.g. `addFood()`
3) Run the `Test` annotation and then it should show you the results.
4. if you see this build message
```
------------------------------------------------------------------------
BUILD SUCCESS
------------------------------------------------------------------------
Total time:  3.673 s
Finished at: 2025-11-22T18:13:14Z
------------------------------------------------------------------------
```

or (Using ShowTable method)

```
foodsTable
                        
  food_id   foodname   calories   protein_g   carbs_g   fats_g   sugar_g   potassium_mg   fiber_g   category 
  1    Chicken and Chips    300.0    15.0    25.0    7.0    3.0    350.0    6.0    Breakfast  
  2    Test Food    250.0    10.0    20.0    5.0    2.0    300.0    5.0    Test Category  
  3    Chicken and Chips    300.0    15.0    25.0    7.0    3.0    350.0    6.0    Breakfast  
  4    Chicken and Chips    300.0    15.0    25.0    7.0    3.0    350.0    6.0    Breakfast  
  5    Chicken and Chips    300.0    15.0    25.0    7.0    3.0    350.0    6.0    Breakfast  
  6    Pork Ribs    3044.0    153.0    25.0    37.0    3.0    353.0    6.0    Dinner
------------------------------------------------------------------------
BUILD SUCCESS
------------------------------------------------------------------------
Total time:  3.673 s
Finished at: 2025-11-22T18:13:14Z---
```
Then the code has run successfully. 

If you would like to change or implement your own methods. Please ensure to edit the rest of the files in the `java\com\` to ensure the code is consistent. 

Yes this is what my database looks like on MYSQL
It has been cleared! 

Gitlab Repository Structure
```
frontend 

```