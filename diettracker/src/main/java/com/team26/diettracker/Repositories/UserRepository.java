
package com.team26.diettracker.Repositories;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import org.springframework.stereotype.Repository;

import com.team26.diettracker.DB.lib.DBConnection;
import com.team26.diettracker.Dto.RegisterRequest;
import com.team26.diettracker.Model.UserModel;

@Repository
public class UserRepository {

    // register a user
    public boolean registerUser(RegisterRequest req) {
        String sql = "INSERT INTO users (first_name, surname, username, password_hash, gender, date_of_birth, height_cm, weight_kg, time_created) VALUES (?, ?, ?, ?, ?, ?, ?, ?, NOW())";

        try (Connection conn = DBConnection.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, req.getFirstName());
            stmt.setString(2, req.getSurname());
            stmt.setString(3, req.getUsername());
            stmt.setString(4, req.getPasswordHash());
            stmt.setString(5, req.getGender());
            stmt.setDate(6, Date.valueOf(req.getDateOfBirth()));
            stmt.setDouble(7, req.getHeight());
            stmt.setDouble(8, req.getWeight());

            int affected = stmt.executeUpdate();
            System.out.println("Insert affected rows: " + affected);
            return affected > 0;

        } catch (Exception e) {
            System.err.println("Exception during registerUser: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    // login user
    public UserModel loginUser(RegisterRequest req) {
        String sql = "SELECT * FROM users WHERE username = ?";

        try (Connection conn = DBConnection.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, req.getUsername());
            ResultSet rs = stmt.executeQuery();

            if (!rs.next()) {
                return null; // username doesn't exist
            }

            String storedHash = rs.getString("password_hash");

            if (!storedHash.equals(req.getPasswordHash())) {
                return null;
            }
            return mapUser(rs);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    // find user by username
    public UserModel findByUsername(String username) {
        String sql = "SELECT * FROM users WHERE username = ?";
        UserModel user = null;
        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;

        try {
            conn = DBConnection.getConnection();
            stmt = conn.prepareStatement(sql);
            stmt.setString(1, username);
            rs = stmt.executeQuery();

            if (rs.next()) {
                user = mapUser(rs);
            }

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
                if (rs != null) rs.close();
                if (stmt != null) stmt.close();
                if (conn != null) conn.close();
            } catch (Exception ignored) {
            }
        }
        return user;
    }

    private UserModel mapUser(ResultSet rs) throws SQLException {
        UserModel user = new UserModel();
        user.setUserid(rs.getInt("userid"));
        user.setFirstName(rs.getString("first_name"));
        user.setSurname(rs.getString("surname"));
        user.setUsername(rs.getString("username"));
        user.setPasswordHash(rs.getString("password_hash"));
        user.setGender(rs.getString("gender"));
        user.setDateOfBirth(rs.getDate("date_of_birth").toLocalDate());
        user.setHeight(rs.getDouble("height_cm"));
        user.setWeight(rs.getDouble("weight_kg"));
        user.setTimeCreated(rs.getTimestamp("time_created").toLocalDateTime());
        return user;
    }
}
