package com.team26.diettracker.DB.lib;

import java.sql.Connection; 
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
/*Implemented Java Driver to add in some database code enquires*/
/*It will help with fetching the necessary connections within my own MYSQL Playground */
//updated to match SQL reqiurements
    private static final String URL = "jdbc:mysql://localhost:3306/dietmanagementdb?useSSL=false&serverTimezone=UTC";
    private static final String USER = "root";
    private static final String PASSWORD = "Critikoji123."; 

    public static Connection getConnection() throws SQLException, ClassNotFoundException {
        try{
            return DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (SQLException e){
            e.printStackTrace();
            return null;
        }
    }
}
