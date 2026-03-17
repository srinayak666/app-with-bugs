package com.example.demo;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class Application {

    public static void main(String[] args) {

        UserService userService = new UserService();

        String userId = null;
        userService.processUser(userId); // Null userId will be handled
        userService.processUser("user123"); // Example of a valid user ID

        FileProcessor fp = new FileProcessor();
        fp.readFile("nonexistent.txt"); // This file likely doesn't exist, FileProcessor will handle the error and close resources

        MathUtils math = new MathUtils();
        try {
            System.out.println("Result of 10 / 2: " + math.divide(10, 2));
            System.out.println("Result of 10 / 0: " + math.divide(10, 0)); // This will throw an IllegalArgumentException
        } catch (IllegalArgumentException e) {
            System.err.println("Error calculating division: " + e.getMessage());
        }

        // DatabaseService now implements AutoCloseable to ensure resource cleanup
        try (DatabaseService db = new DatabaseService()) {
            db.connect();
            // Database operations would go here
        } catch (Exception e) {
            System.err.println("An error occurred with DatabaseService: " + e.getMessage());
        }

        ThreadExample te = new ThreadExample();
        te.startThread();
        // Give the spawned thread a moment to execute
        try {
            Thread.sleep(1500);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.err.println("Main thread interrupted while waiting for worker thread.");
        }
    }
}

class UserService {

    public void processUser(String userId) {
        if (userId == null || userId.trim().isEmpty()) {
            System.err.println("Error: User ID cannot be null or empty.");
            return;
        }
        System.out.println("Processing user with ID: " + userId);
        // Simulate actual user processing
    }
}

class FileProcessor {

    public void readFile(String filePath) {
        if (filePath == null || filePath.trim().isEmpty()) {
            System.err.println("Error: File path cannot be null or empty.");
            return;
        }
        System.out.println("Attempting to read file: " + filePath);
        // Use try-with-resources to ensure BufferedReader and FileReader are closed
        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }
        } catch (IOException e) {
            System.err.println("Error reading file '" + filePath + "': " + e.getMessage());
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

    private String connectionUrl;
    private String username;
    private String password;
    private boolean connected = false;

    public DatabaseService() {
        // Replace hardcoded credentials with environment variables
        // Fallback to default values if environment variables are not set
        this.connectionUrl = System.getenv("DB_URL");
        this.username = System.getenv("DB_USERNAME");
        this.password = System.getenv("DB_PASSWORD");

        if (this.connectionUrl == null || this.connectionUrl.isEmpty()) {
            this.connectionUrl = "jdbc:h2:mem:testdb"; // Default H2 in-memory URL
            System.err.println("Warning: DB_URL environment variable not set. Using default: " + this.connectionUrl);
        }
        if (this.username == null || this.username.isEmpty()) {
            this.username = "sa"; // Default username
            System.err.println("Warning: DB_USERNAME environment variable not set. Using default: " + this.username);
        }
        if (this.password == null || this.password.isEmpty()) {
            this.password = ""; // Default empty password
            System.err.println("Warning: DB_PASSWORD environment variable not set. Using default (empty password).");
        }
    }

    public void connect() {
        if (connected) {
            System.out.println("Already connected to database.");
            return;
        }
        System.out.println("Attempting to connect to database using URL: " + connectionUrl + ", Username: " + username + "...");
        // Simulate a database connection attempt
        try {
            Thread.sleep(500); // Simulate network latency/connection time
            connected = true;
            System.out.println("Successfully connected to database.");
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.err.println("Database connection attempt interrupted.");
        }
    }

    @Override
    public void close() {
        if (connected) {
            System.out.println("Disconnecting from database.");
            // Simulate database disconnection
            try {
                Thread.sleep(200); // Simulate disconnection time
                connected = false;
                System.out.println("Successfully disconnected from database.");
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                System.err.println("Database disconnection interrupted.");
            }
        } else {
            System.out.println("Not connected to database, no need to disconnect.");
        }
    }
}

class ThreadExample {

    public void startThread() {
        Thread workerThread = new Thread(() -> {
            System.out.println("Worker thread '" + Thread.currentThread().getName() + "' started.");
            try {
                Thread.sleep(1000); // Simulate doing some work
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                System.err.println("Worker thread '" + Thread.currentThread().getName() + "' was interrupted.");
            }
            System.out.println("Worker thread '" + Thread.currentThread().getName() + "' finished.");
        }, "MyWorkerThread"); // Naming the thread for easier debugging
        
        workerThread.start();
        System.out.println("Main thread launched worker thread.");
    }
}