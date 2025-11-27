package com.team26.diettracker.Repositories;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.team26.diettracker.DB.lib.DBConnection;
import com.team26.diettracker.Dto.DiaryEntryRequest;
import com.team26.diettracker.Model.DiaryEntryModel;

//add diary entry
public class DiaryEntryRepository {
    public DiaryEntryModel addEntry(DiaryEntryRequest req) { //Changed to model instead of request
        String sql = "INSERT INTO diaryentry (userid, entryname, meal_type, quantity, entry_date, time_created) VALUES(?,?,?,?,?, NOW())";

        try (Connection conn = DBConnection.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, req.getUserId());
            stmt.setString(2, req.getEntryName());
            stmt.setString(3, req.getMealType());
            stmt.setDouble(4, req.getQuantity());
            stmt.setDate(5, Date.valueOf(req.getEntryDate()));

            int affectedRows = stmt.executeUpdate();
            if (affectedRows == 0) {
                return null;
            }

            /*The food_id (FK) references the user_id which triggers referencial intregrity 
            violation which is why getting the last inserted identity value is imperative to get
            this query to work. which involved me inserting new data values to the database which
            miraculously fixed the bug*/
            try (PreparedStatement keyStmt = conn.prepareStatement("SELECT LAST_INSERT_ID()");
                 ResultSet rs = keyStmt.executeQuery()) {
                if (rs.next()) {
                    int entryId = rs.getInt(1);
                    DiaryEntryModel entry = new DiaryEntryModel();
                    entry.setEntryId(entryId);
                    entry.setUserId(req.getUserId());
                    entry.setFoodId(0); // will return null upon submission 
                    entry.setEntryName(req.getEntryName());
                    entry.setMealType(req.getMealType());
                    entry.setQuantity(req.getQuantity());
                    entry.setEntryDate(req.getEntryDate());

                    return entry;
                } else {
                    return null;
                }
            }

        } catch (Exception e) {
            e.printStackTrace(); 
            return null;
        }
    }

    // get entries by user
    public List<DiaryEntryModel> getEntriesByUser(int userid) {
        List<DiaryEntryModel> list = new ArrayList<>();

        String sql = "SELECT * FROM diaryentry WHERE userid =? ORDER BY time_created DESC";

        try (Connection conn = DBConnection.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, userid);

            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                DiaryEntryModel entry = new DiaryEntryModel();
                entry.setEntryId(rs.getInt("entry_id"));
                entry.setUserId(rs.getInt("userid"));
                entry.setFoodId(rs.getInt("food_id"));
                entry.setEntryName(rs.getString("entryname"));
                entry.setMealType(rs.getString("meal_type"));
                entry.setQuantity(rs.getDouble("quantity"));
                entry.setEntryDate(rs.getDate("entry_date").toLocalDate());
                entry.setWaterIntakeMl(rs.getDouble("water_intake_ml"));
                entry.setTimeCreated(rs.getTimestamp("time_created").toLocalDateTime());

                list.add(entry);

            }
        } catch (Exception e) {
        }

        return list;
    }

    // delete an entry
    public boolean deleteDiaryEntry(int entryId) {
        String sql = "DELETE FROM diaryentry WHERE entry_id = ?";
        try (Connection conn = DBConnection.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, entryId);

            return stmt.executeUpdate() > 0;
        } catch (Exception e) {
            return false;
        }
    }
}
