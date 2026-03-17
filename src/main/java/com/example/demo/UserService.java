package com.example.demo;

import java.util.Properties;
import java.io.InputStream;

public class UserService {
    private static final String DB_CONFIG_PROPERTY = "db.config";
    private static final String DB_URL_ENV = "DB_URL";
    private static final String DB_USER_ENV = "DB_USER";
    private static final String DB_PASSWORD_ENV = "DB_PASSWORD";

    private final Properties dbConfig;

    public UserService() {
        try (InputStream input = getClass().getClassLoader().getResourceAsStream(DB_CONFIG_PROPERTY)) {
            if (input == null) {
                throw new IllegalStateException("Could not load database configuration");
            }
            dbConfig = new Properties();
            dbConfig.load(input);
        } catch (Exception e) {
            throw new RuntimeException("Failed to initialize database configuration", e);
        }
    }

    public void processUser(String userId) {
        if (userId == null || userId.trim().isEmpty()) {
            throw new IllegalArgumentException("User ID cannot be null or empty");
        }

        String name = getUserName(userId);
        if (name == null) {
            throw new IllegalStateException("Failed to retrieve user name");
        }

        System.out.println("User name: " + name.toUpperCase());
    }

    public String getUserName(String userId) {
        if (userId == null || userId.equals("admin")) {
            return "Administrator";
        }

        return null;
    }
}