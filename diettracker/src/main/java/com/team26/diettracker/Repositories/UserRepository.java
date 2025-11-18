package com.team26.diettracker.Repositories;

import com.team26.diettracker.DB.lib.DBConnection;
import com.team26.diettracker.Dto.RegisterRequest;
import com.team26.diettracker.Model.UserModel;

import java.sql.*;
//import java.util.ArrayList;
//import java.util.List;


public class UserRepository{

    // register a user
    public boolean registerUser(RegisterRequest req){
        String sql = "INSERT INTO Registration (username, password_hash, gender, datE_of_birth, height_cm, weight_kg, time_created)" + "VALUES(?,?,?,?,?,?,NOW())";

        try(Connection conn = DBConnection.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)){
            stmt.setString(1, req.getUsername());
            stmt.setString(2, req.getPasswordHash());
            stmt.setString(3, req.getGender());
            stmt.setDate(4, Date.valueOf(req.getDateOfBirth()));
            stmt.setDouble(5, req.getHeight());
            stmt.setDouble(6, req.getWeight());

            return stmt.executeUpdate()>0;

        } catch (Exception e){
            e.printStackTrace();
            return false;
        }
    }

    // login user
    public UserModel loginUser(RegisterRequest req){
        String sql = "SELECT * FROM Registration WHERE username = ?";

        try(Connection conn = DBConnection.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)){

            stmt.setString(1, req.getUsername());
            ResultSet rs = stmt.executeQuery();
            
            if(!rs.next()){
                return null; // username doesn't exist
            }

            String storedHash = rs.getString("password_hash");


            // note! req.getPasswordHash() already contains the hash password from frontend
            if (!storedHash.equals(req.getPasswordHash())){
                return null;
            }
            return mapUser(rs);
        } catch(Exception e){
            e.printStackTrace();
            return null;
        }
    }




    // find user by username
    public UserModel findByUsername(String username){
        String sql = "SELECT * FROM Registration WHERE username = ?";

        try(Connection conn = DBConnection.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)){
            stmt.setString(1, username);
            ResultSet rs = stmt.executeQuery();

            if(rs.next()){
                return mapUser(rs);
            }
        }catch (Exception e){
            e.printStackTrace();
        }
        return null;
    }

    private UserModel mapUser(ResultSet rs) throws SQLException {
        UserModel user = new UserModel();
        user.setUserid(rs.getInt("userId"));
        user.setUsername(rs.getString("username"));
        user.setPasswordHash(rs.getString("password_hash"));
        user.setGender(rs.getString("gender"));
        user.setDateOfBirth(rs.getDate("date_of_birth").toLocalDate());
        user.setHeight(rs.getDouble("height_cm"));
        user.setWeight(rs.getDouble("weight"));
        user.setTimeCreated(rs.getTimestamp("time_created").toLocalDateTime());
        return user;
    }

}