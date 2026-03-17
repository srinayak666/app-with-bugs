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
        userService.processUser(userId); // Null check handled in UserService
        userService.processUser("someUser123"); // Example of valid use

        FileProcessor fp = new FileProcessor();
        fp.readFile("nonexistent.txt"); // Example for file not found
        fp.readFile("test.txt"); // Resource leaks handled in FileProcessor

        MathUtils math = new MathUtils();
        try {
            System.out.println("Division result: " + math.divide(10, 0)); // Divide by zero handled
        } catch (IllegalArgumentException e) {
            System.err.println("Error in division: " + e.getMessage());
        }
        System.out.println("Division result: " + math.divide(10, 2));


        // DatabaseService now implements AutoCloseable for resource management
        try (DatabaseService db = new DatabaseService()) {
            db.connect(); // Hardcoded credentials replaced with env variables
            // Perform database operations here
            // The connection will be automatically closed by try-with-resources
        } catch (Exception e) {
            System.err.println("An error occurred with DatabaseService: " + e.getMessage());
        }


        ThreadExample te = new ThreadExample();
        te.startThread();
    }
}

// Helper classes defined within the same file as per "RETURN ONLY JAVA CODE" and "COMPLETE corrected Java file"
// (as long as only one public class is in the file)

class UserService {
    public void processUser(String userId) {
        if (userId == null || userId.trim().isEmpty()) {
            System.out.println("User ID cannot be null or empty. Cannot process user.");
            return;
        }
        System.out.println("Processing user: " + userId);
        // Simulate some user processing logic
    }
}

class FileProcessor {
    public void readFile(String filePath) {
        if (filePath == null || filePath.trim().isEmpty()) {
            System.out.println("File path cannot be null or empty.");
            return;
        }
        // Using try-with-resources to ensure the BufferedReader is closed
        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;
            System.out.println("Reading file: " + filePath);
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }
        } catch (IOException e) {
            System.err.println("Error reading file " + filePath + ": " + e.getMessage());
        }
    }
}

class MathUtils {
    public int divide(int numerator, int denominator) {
        if (denominator == 0) {
            throw new IllegalArgumentException("Denominator cannot be zero.");
        }
        return numerator / denominator;
    }
}

class DatabaseService implements AutoCloseable {
    private Connection connection;

    public void connect() {
        // Replace hardcoded credentials with environment variables
        String dbUrl = System.getenv("DB_URL");
        String dbUser = System.getenv("DB_USER");
        String dbPassword = System.getenv("DB_PASSWORD");

        if (dbUrl == null || dbUrl.isEmpty()) {
            System.err.println("DB_URL environment variable is not set or is empty.");
            return;
        }
        if (dbUser == null || dbUser.isEmpty()) {
            System.err.println("DB_USER environment variable is not set or is empty.");
            return;
        }
        if (dbPassword == null) { // Password can be empty string in some DBs, but not null
            System.err.println("DB_PASSWORD environment variable is not set.");
            return;
        }

        try {
            System.out.println("Attempting to connect to database using URL: " + dbUrl);
            this.connection = DriverManager.getConnection(dbUrl, dbUser, dbPassword);
            System.out.println("Database connected successfully.");
        } catch (SQLException e) {
            System.err.println("Database connection failed: " + e.getMessage());
            this.connection = null; // Ensure connection is null if failed
        }
    }

    public Connection getConnection() {
        return connection;
    }

    @Override
    public void close() {
        if (connection != null) {
            try {
                connection.close();
                System.out.println("Database connection closed.");
            } catch (SQLException e) {
                System.err.println("Error closing database connection: " + e.getMessage());
            } finally {
                connection = null; // Ensure connection reference is cleared
            }
        }
    }
}

class ThreadExample {
    public void startThread() {
        System.out.println("Starting a new thread...");
        Thread thread = new Thread(() -> {
            try {
                System.out.println("Thread started: " + Thread.currentThread().getName());
                // Simulate some work
                Thread.sleep(1000);
                System.out.println("Thread finished: " + Thread.currentThread().getName());
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt(); // Restore interrupt status
                System.err.println("Thread interrupted: " + e.getMessage());
            }
        });
        thread.start();
    }
}