package com.ov.mediconnecthopsitalapplication;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {

    private static Connection databaseLink = null;

    public static Connection getConnection() {
        String databaseName = "mediconnectdb";
        String user = "java_user";
        String password = "12345";   // Your confirmed password

        // Local MySQL connection string with important fixes
        String url = "jdbc:mysql://127.0.0.1:3306/" + databaseName
                + "?useSSL=false"
                + "&serverTimezone=UTC"
                + "&allowPublicKeyRetrieval=true";

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            if (databaseLink == null || databaseLink.isClosed()) {
                databaseLink = DriverManager.getConnection(url, user, password);
//                System.out.println("✅ Successfully connected to local database: " + databaseName);
            }

        } catch (ClassNotFoundException e) {
            System.err.println("MySQL JDBC Driver not found in the project.");
            e.printStackTrace();
        } catch (SQLException e) {
            System.err.println("Connection Failed!");
            System.err.println("Error: " + e.getMessage());
            e.printStackTrace();
        }

        return databaseLink;
    }

    public static void closeConnection() {
        try {
            if (databaseLink != null && !databaseLink.isClosed()) {
                databaseLink.close();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}