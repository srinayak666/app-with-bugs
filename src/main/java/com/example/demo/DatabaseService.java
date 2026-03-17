package com.example.demo;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseService {

    public void connect() {
        String url = System.getenv("DB_URL");
        String user = System.getenv("DB_USER");
        String password = System.getenv("DB_PASSWORD");

        if (url == null || user == null || password == null) {
            System.err.println("Database credentials (DB_URL, DB_USER, DB_PASSWORD) must be set as environment variables.");
            return;
        }

        try (Connection conn = DriverManager.getConnection(url, user, password)) {
            System.out.println("Connected to DB");
        } catch (SQLException e) {
            // Log the specific SQL exception rather than just printing stack trace
            System.err.println("Failed to connect to the database: " + e.getMessage());
            e.printStackTrace();
        } catch (Exception e) {
            // Catch any other general exceptions during connection
            System.err.println("An unexpected error occurred during database connection: " + e.getMessage());
            e.printStackTrace();
        }
    }
}