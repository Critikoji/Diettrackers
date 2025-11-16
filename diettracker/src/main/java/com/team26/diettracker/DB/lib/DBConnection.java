package com.team26.diettracker.DB.lib;

import java.sql.Connection; 
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
/*Implemented Java Driver to add in some database code enquires*/
/*It will help with fetching the necessary connections within my own MYSQL Playground */

    public static Connection getConnection() throws SQLException, ClassNotFoundException {
        Class.forName("com.mysql.cj.jdbc.Driver"); 
        return DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/dietmanagementdb", "root", "Critikoji123"); /* */
        }
}
