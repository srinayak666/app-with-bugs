package com.example.demo;

import java.sql.Connection;
import java.sql.DriverManager;
import java.util.Properties;

public class DatabaseService {

    private final String dbUrl;
    private final String dbUser;
    private final String dbPassword;
    private Connection connection;

    public DatabaseService() {
        this.dbUrl = System.getenv("DB_URL");
        this.dbUser = System.getenv("DB_USER");
        this.dbPassword = System.getenv("DB_PASSWORD");
    }

    public void connect() {
        if (connection != null && !connection.isClosed()) {
            return;
        }

        try {
            if (dbUrl == null || dbUser == null || dbPassword == null) {
                throw new IllegalStateException("Database credentials not properly configured");
            }

            Properties props = new Properties();
            props.setProperty("user", dbUser);
            props.setProperty("password", dbPassword);

            connection = DriverManager.getConnection(dbUrl, props);
            System.out.println("Connected to DB");
        } catch (Exception e) {
            System.err.println("Connection failed: " + e.getMessage());
            throw new RuntimeException("Database connection error", e);
        }
    }

    public void disconnect() {
        if (connection != null && !connection.isClosed()) {
            try {
                connection.close();
            } catch (Exception e) {
                System.err.println("Error closing connection: " + e.getMessage());
            }
        }
    }
}