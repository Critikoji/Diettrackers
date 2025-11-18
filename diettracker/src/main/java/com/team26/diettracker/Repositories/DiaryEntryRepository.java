package com.team26.diettracker.Repositories;

import com.team26.diettracker.DB.lib.DBConnection;
//import com.team26.diettracker.Dto.DiaryEntryRequest;
import com.team26.diettracker.Model.DiaryEntryModel;

import java.util.List;
import java.util.ArrayList;

import java.sql.*;


public class DiaryEntryRepository{
    public boolean addEntry(DiaryEntryModel req){
        String sql = "INSERT INTO DiaryEntry (userid, foodid, mealType, quantity, entryDate, water_intake_ml, time_created)" + "VALUES(?,?,?,?,?,?, NOW())";

        try(Connection conn = DBConnection.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)){

            stmt.setInt(1, req.getUserId());
            stmt.setInt(2, req.getFoodId());
            stmt.setString(3, req.getMealType());
            stmt.setDouble(4, req.getQuantity());
            stmt.setDate(5, Date.valueOf(req.getEntryDate()));
            stmt.setDouble(6, req.getWaterIntakeMl());

            return stmt.executeUpdate()>0;

        } catch (Exception e){
            e.printStackTrace();
            return false;
        }
    }

    // get entries by user
    public List<DiaryEntryModel> getEntriesByUser(int userid){
        List<DiaryEntryModel> list = new ArrayList<>();

        String sql = "SELECT * FROM DiaryEntry WHERE userid =? ORDER BY time_created DESC";

        try(Connection conn = DBConnection.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)){

            stmt.setInt(1, userid);

            ResultSet rs = stmt.executeQuery();

            while(rs.next()){
                DiaryEntryModel entry = new DiaryEntryModel();
                entry.setEntryId(rs.getInt("entryid"));
                entry.setUserId(rs.getInt("userid"));
                entry.setFoodId(rs.getInt("foodid"));
                entry.setMealType(rs.getString("mealType"));
                entry.setQuantity(rs.getDouble("quantity"));
                entry.setEntryDate(rs.getDate("entryDate").toLocalDate());
                entry.setWaterIntakeMl(rs.getDouble("water_intake_ml"));
                entry.setTimeCreated(rs.getTimestamp("time_created").toLocalDateTime());

                list.add(entry);

            }
        } catch (Exception e){
            e.printStackTrace();
        }

        return list;
    }

    // delete an entry
    public boolean deleteDiaryEntry(int entryId){
        String sql = "DELETE FROM DiaryEntry WHERE entryid = ?";
        try(Connection conn = DBConnection.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)){
            
            stmt.setInt(1, entryId);

            return stmt.executeUpdate()>0;
        } catch(Exception e){
            e.printStackTrace();
            return false;
        }
    }
}
