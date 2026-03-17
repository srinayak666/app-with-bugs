package com.example.demo;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class Application {

    public static void main(String[] args) {

        UserService userService = new UserService();

        String userId = null;

        userService.processUser(userId);

        FileProcessor fp = new FileProcessor();
        fp.readFile("test.txt");

        MathUtils math = new MathUtils();
        System.out.println("Result of division: " + math.divide(10, 0));

        DatabaseService db = new DatabaseService();
        db.connect();

        ThreadExample te = new ThreadExample();
        te.startThread();
    }
}

class UserService {
    public void processUser(String userId) {
        if (userId == null || userId.trim().isEmpty()) {
            System.err.println("Error: User ID cannot be null or empty. Cannot process user.");
            return;
        }
        System.out.println("Processing user with ID: " + userId);
        // Further processing logic
    }
}

class FileProcessor {
    public void readFile(String fileName) {
        // Using try-with-resources to ensure BufferedReader and FileReader are closed automatically
        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
            String line;
            System.out.println("Reading file: " + fileName);
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }
        } catch (IOException e) {
            System.err.println("Error reading file " + fileName + ": " + e.getMessage());
            // It's good practice to provide a more specific action based on the error,
            // e.g., logging it or throwing a custom exception.
        }
    }
}

class MathUtils {
    public int divide(int numerator, int denominator) {
        if (denominator == 0) {
            System.err.println("Error: Division by zero is not allowed.");
            // Return a specific value or throw an exception.
            // Returning 0 or Integer.MIN_VALUE might be misleading.
            // For integer division, throwing an ArithmeticException is standard.
            // However, to avoid crashing main, we'll return a 'sentinel' value for now
            // and log the error. In a real-world scenario, an exception would be preferred
            // for immediate failure feedback.
            return 0; // Or Integer.MIN_VALUE to signal an error
        }
        return numerator / denominator;
    }
}

class DatabaseService {
    // Replace hardcoded credentials with environment variables
    private static final String DB_URL_ENV = "DB_URL";
    private static final String DB_USER_ENV = "DB_USER";
    private static final String DB_PASSWORD_ENV = "DB_PASSWORD";

    public void connect() {
        String dbUrl = System.getenv(DB_URL_ENV);
        String dbUser = System.getenv(DB_USER_ENV);
        String dbPassword = System.getenv(DB_PASSWORD_ENV);

        if (dbUrl == null || dbUser == null || dbPassword == null) {
            System.err.println("Error: Database credentials (DB_URL, DB_USER, DB_PASSWORD) not found in environment variables.");
            System.err.println("Using dummy values for demonstration of resource handling.");
            dbUrl = "jdbc:h2:mem:testdb"; // Example dummy URL
            dbUser = "sa"; // Example dummy user
            dbPassword = ""; // Example dummy password
            // In a real application, you would likely exit or throw an exception here
            // if credentials are truly missing.
        }

        System.out.println("Attempting to connect to database using URL: " + dbUrl);

        // Using try-with-resources to ensure Connection and Statement are closed automatically
        try (Connection connection = DriverManager.getConnection(dbUrl, dbUser, dbPassword);
             Statement statement = connection.createStatement()) {

            System.out.println("Database connection established successfully!");
            // Perform some database operation (e.g., execute a query)
            statement.execute("CREATE TABLE IF NOT EXISTS users (id INT PRIMARY KEY, name VARCHAR(255))");
            System.out.println("Dummy table created/checked.");

        } catch (SQLException e) {
            System.err.println("Database connection failed or operation error: " + e.getMessage());
            // Log the full stack trace in a real application
            // e.printStackTrace();
        }
    }
}

class ThreadExample {
    public void startThread() {
        Thread myThread = new Thread(() -> {
            try {
                System.out.println("Thread started: " + Thread.currentThread().getName());
                Thread.sleep(1000); // Simulate some work
                System.out.println("Thread finished: " + Thread.currentThread().getName());
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt(); // Restore the interrupted status
                System.err.println("Thread was interrupted: " + e.getMessage());
            }
        });
        myThread.setName("MyCustomThread");
        myThread.start();
        System.out.println("Main thread launched custom thread.");
    }
}