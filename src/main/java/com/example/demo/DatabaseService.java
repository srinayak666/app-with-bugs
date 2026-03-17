package com.example.demo;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseService {

    public void connect() {
        String url = System.getenv("DB_URL");
        String user = System.getenv("DB_USER");
        String password = System.getenv("DB_PASSWORD");

        if (url == null || url.trim().isEmpty()) {
            System.err.println("Error: Environment variable DB_URL is not set or is empty.");
            return;
        }
        if (user == null || user.trim().isEmpty()) {
            System.err.println("Error: Environment variable DB_USER is not set or is empty.");
            return;
        }
        if (password == null || password.trim().isEmpty()) {
            System.err.println("Error: Environment variable DB_PASSWORD is not set or is empty.");
            return;
        }

        try (Connection conn = DriverManager.getConnection(url, user, password)) {
            System.out.println("Connected to DB");
        } catch (SQLException e) {
            System.err.println("Failed to connect to the database.");
            e.printStackTrace();
        }
    }
}