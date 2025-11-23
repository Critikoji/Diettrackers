package com.team26.diettracker.DatabaseTests;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

import com.team26.diettracker.DB.lib.DBConnection;

//Show table method for the displaying the database. Bare in mind that table does look a bit cluttered. 
// You do not need to do anything here 
public class ShowTable {
public static void printTable(String tableName) {
    System.out.println(tableName + "Table" +"\n______________");
    String sql = "SELECT * FROM " + tableName;
    try (Connection conn = DBConnection.getConnection();
         Statement stmt = conn.createStatement();
         ResultSet rs = stmt.executeQuery(sql)) {

        int columnCount = rs.getMetaData().getColumnCount();

        // Stringbuilder for formatting the columns 
        StringBuilder header = new StringBuilder();
        for (int i = 1; i <= columnCount; i++) {
            header.append(" ").append(rs.getMetaData().getColumnName(i)).append(" ");
        }
        System.out.println(" ".repeat(columnCount + 1) + " ");
        System.out.println(header.toString());

        // Same with the rows 
        while (rs.next()) {
            StringBuilder row = new StringBuilder();
            for (int i = 1; i <= columnCount; i++) {
                row.append(" ").append(rs.getString(i)).append(" ");
            }
            System.out.println(row.toString());
        }

        System.out.println(" ".repeat(columnCount + 1) + " ");
        } catch (Exception e) {
             System.err.println("Error printing table " + tableName + ": " + e.getMessage());
        }
    }
}
