package com.team26.diettracker.Repositories;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.team26.diettracker.DB.lib.DBConnection;
import com.team26.diettracker.Model.DiaryEntryModel;

//add diary entry
public class DiaryEntryRepository{
    public boolean addEntry(DiaryEntryModel req){
        String sql = "INSERT INTO diaryentry (userid, food_id, meal_type, quantity, entry_date, water_intake_ml, time_created)" + "VALUES(?,?,?,?,?,?, NOW())";

        try(Connection conn = DBConnection.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)){

            stmt.setInt(1, req.getUserId());
            stmt.setInt(2, req.getFoodId());
            stmt.setString(3, req.getMealType());
            stmt.setDouble(4, req.getQuantity());
            stmt.setDate(5, Date.valueOf(req.getEntryDate()));
            stmt.setDouble(6, req.getWaterIntakeMl());

            return stmt.executeUpdate()>0;

        } catch (Exception e){
            return false;
        }
    }

    // get entries by user
    public List<DiaryEntryModel> getEntriesByUser(int userid){
        List<DiaryEntryModel> list = new ArrayList<>();

        String sql = "SELECT * FROM diaryentry WHERE userid =? ORDER BY time_created DESC";

        try(Connection conn = DBConnection.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)){

            stmt.setInt(1, userid);

            ResultSet rs = stmt.executeQuery();

            while(rs.next()){
                DiaryEntryModel entry = new DiaryEntryModel();
                entry.setEntryId(rs.getInt("entry_id"));
                entry.setUserId(rs.getInt("userid"));
                entry.setFoodId(rs.getInt("food_id"));
                entry.setMealType(rs.getString("meal_type"));
                entry.setQuantity(rs.getDouble("quantity"));
                entry.setEntryDate(rs.getDate("entry_date").toLocalDate());
                entry.setWaterIntakeMl(rs.getDouble("water_intake_ml"));
                entry.setTimeCreated(rs.getTimestamp("time_created").toLocalDateTime());

                list.add(entry);

            }
        } catch (Exception e){
        }

        return list;
    }

    // delete an entry
    public boolean deleteDiaryEntry(int entryId){
        String sql = "DELETE FROM diaryentry WHERE entry_id = ?";
        try(Connection conn = DBConnection.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)){
            
            stmt.setInt(1, entryId);

            return stmt.executeUpdate()>0;
        } catch(Exception e){
            return false;
        }
    }
}
