package com.example.demo;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseService {

    public void connect() {

        String url = System.getenv("DB_URL");
        String user = System.getenv("DB_USER");
        String password = System.getenv("DB_PASSWORD");

        if (url == null || url.isEmpty()) {
            throw new RuntimeException("Environment variable DB_URL is not set or is empty.");
        }
        if (user == null || user.isEmpty()) {
            throw new RuntimeException("Environment variable DB_USER is not set or is empty.");
        }
        if (password == null) {
            throw new RuntimeException("Environment variable DB_PASSWORD is not set.");
        }

        try (Connection conn = DriverManager.getConnection(url, user, password)) {
            System.out.println("Connected to DB");
        } catch (SQLException e) {
            System.err.println("Database connection failed: " + e.getMessage());
            e.printStackTrace();
        } catch (Exception e) {
            System.err.println("An unexpected error occurred: " + e.getMessage());
            e.printStackTrace();
        }
    }
}