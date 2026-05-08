package com.cdss.p2;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Teammate 3: Database & MySQL
 */
public class MySQLConnection {
    private static final String URL = "jdbc:mysql://localhost:3306/cdss_db";
    private static final String USER = "root";
    private static final String PASSWORD = ""; 

    private static boolean mockMode = false;

    public static Connection getConnection() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
            mockMode = false;
            return conn;
        } catch (Exception e) {
            System.err.println("Database Connection Failed: " + e.getMessage());
            System.err.println("Switching to Mock/Demo Mode.");
            mockMode = true;
            return null;
        }
    }

    public static boolean isMockMode() {
        return mockMode;
    }
}
