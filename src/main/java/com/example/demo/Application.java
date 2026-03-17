package com.example.demo;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Application {

    public static void main(String[] args) {

        UserService userService = new UserService();

        String userId = null;

        userService.processUser(userId);

        FileProcessor fp = new FileProcessor();
        fp.readFile("test.txt");

        MathUtils math = new MathUtils();
        System.out.println(math.divide(10, 0));

        DatabaseService db = new DatabaseService();
        db.connect();

        ThreadExample te = new ThreadExample();
        te.startThread();
    }
}

class UserService {
    public void processUser(String userId) {
        if (userId == null || userId.trim().isEmpty()) {
            System.err.println("User ID cannot be null or empty. Processing aborted.");
            return;
        }
        System.out.println("Processing user: " + userId);
    }
}

class FileProcessor {
    public void readFile(String filePath) {
        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }
        } catch (IOException e) {
            System.err.println("Error reading file " + filePath + ": " + e.getMessage());
        }
    }
}

class MathUtils {
    public double divide(int numerator, int denominator) {
        if (denominator == 0) {
            System.err.println("Error: Cannot divide by zero.");
            return Double.NaN;
        }
        return (double) numerator / denominator;
    }
}

class DatabaseService {
    public void connect() {
        String dbUrl = System.getenv("DB_URL");
        String dbUser = System.getenv("DB_USER");
        String dbPassword = System.getenv("DB_PASSWORD");

        if (dbUrl == null || dbUser == null || dbPassword == null) {
            System.err.println("Database connection details (DB_URL, DB_USER, DB_PASSWORD) are not set in environment variables.");
            return;
        }

        try (Connection conn = DriverManager.getConnection(dbUrl, dbUser, dbPassword)) {
            System.out.println("Successfully connected to the database.");
        } catch (SQLException e) {
            System.err.println("Database connection failed: " + e.getMessage());
        }
    }
}

class ThreadExample {
    public void startThread() {
        Thread thread = new Thread(() -> {
            System.out.println("Thread started: " + Thread.currentThread().getName());
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                System.err.println("Thread was interrupted: " + e.getMessage());
            }
            System.out.println("Thread finished: " + Thread.currentThread().getName());
        });
        thread.start();
    }
}