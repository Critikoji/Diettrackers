package com.team26.diettracker.Repositories;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.team26.diettracker.DB.lib.DBConnection;
import com.team26.diettracker.Dto.GoalRequest;
import com.team26.diettracker.Model.GoalModel;

//import org.apache.tomcat.util.openssl.pem_password_cb;

public class GoalRepository{
        public boolean addGoal(GoalModel goal){
                String sql = "INSERT INTO goals (userid, goal_type, nutrient_name, target_value, start_date, end_date, time_created)" + "VALUES (?,?,?,?,?,?, NOW())";

                try(Connection conn = DBConnection.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)){
                        stmt.setInt(1, goal.getUserId());
                        stmt.setString(2, goal.getGoalType());
                        stmt.setString(3, goal.getNutrientName());
                        stmt.setDouble(4, goal.getTargetValue());
                        stmt.setDate(5, Date.valueOf(goal.getStartDate()));
                        stmt.setDate(6, Date.valueOf(goal.getEndDate()));

                        return stmt.executeUpdate()>0;

                } catch (Exception e){
                        return false;
                }
        }

        // inserts a new goal into the goal table 
        public boolean createGoal(GoalRequest req){
                String sql = "INSERT INTO goals (userid, goal_type, nutrient_name, target_value, start_date, end_date, time_created)" + "VALUES (?,?,?,?,?,?, NOW())";
                
                try(Connection conn = DBConnection.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)){
                        stmt.setInt(1,req.getUserID());
                        stmt.setString(2, req.getGoalType());
                        stmt.setString(3, req.getNutrient());
                        stmt.setDouble(4, req.getTarget());
                        stmt.setString(5, req.getStartDate());
                        stmt.setString(6, req.getEndDate());

                        return stmt.executeUpdate()>0;
                } catch (ClassNotFoundException | SQLException e){
                        return false;
                }
        }


        // delete goal by id (returns true if a row was detected)

        public boolean deleteGoal(int goalId){
                String sql = "DELETE FROM goals WHERE goal_id = ?";
                try(Connection conn = DBConnection.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)){
                        stmt.setInt(1, goalId);
                        return stmt.executeUpdate()>0;
                } catch (ClassNotFoundException | SQLException e){ //i've removed the printstacktrace exception use loggers instead if necessary by installing it's dependency on the pom file
                        return false;
                }
        }

        // gets all goals for a user

        public List<GoalModel> getGoalsByUser(int userId){
                List<GoalModel> goals = new ArrayList<>();
                String sql = "SELECT * FROM goals WHERE userId =  ?";

                try(Connection conn = DBConnection.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)){
                        stmt.setInt(1, userId);
                        ResultSet rs = stmt.executeQuery();
                        
                        while(rs.next()){
                                goals.add(mapGoal(rs));
                        }

                } catch (Exception e){
                }
                return goals;
        }

        // maps a ResultSet row to GoalModel

        private GoalModel mapGoal(ResultSet rs) throws SQLException{
                GoalModel goal = new GoalModel();
                goal.setGoalId(rs.getInt("goal_id"));
                goal.setUserId(rs.getInt("userid"));
                goal.setGoalType(rs.getString("goal_type"));
                goal.setNutrientName(rs.getString("nutrient_name"));
                goal.setTargetValue(rs.getDouble("target_value"));
                goal.setStartDate(rs.getDate("start_date").toLocalDate());
                goal.setEndDate(rs.getDate("end_date").toLocalDate());
                goal.setTimeCreated(rs.getTimestamp("time_created").toLocalDateTime());
                return goal;
        }


}
