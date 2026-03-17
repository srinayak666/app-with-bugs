package com.example.demo;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class Application {
    private static final String DB_URL = System.getenv("DB_URL");
    private static final String DB_USER = System.getenv("DB_USER");
    private static final String DB_PASSWORD = System.getenv("DB_PASSWORD");

    public static void main(String[] args) {
        UserService userService = new UserService();
        String userId = System.getenv("USER_ID");
        userService.processUser(userId);

        FileProcessor fp = new FileProcessor();
        try {
            fp.readFile("test.txt");
        } catch (IOException e) {
            System.err.println("File processing error: " + e.getMessage());
        }

        MathUtils math = new MathUtils();
        try {
            System.out.println(math.divide(10, 0));
        } catch (ArithmeticException e) {
            System.err.println("Division by zero: " + e.getMessage());
        }

        DatabaseService db = new DatabaseService();
        try {
            db.connect();
        } catch (SQLException | ClassNotFoundException e) {
            System.err.println("Database connection error: " + e.getMessage());
        }

        ThreadExample te = new ThreadExample();
        te.startThread();
    }
}

class UserService {
    public void processUser(String userId) {
        if (userId == null) {
            throw new IllegalArgumentException("User ID cannot be null");
        }
        System.out.println("Processing user: " + userId);
    }
}

class FileProcessor {
    public void readFile(String filePath) throws IOException {
        if (filePath == null || filePath.trim().isEmpty()) {
            throw new IllegalArgumentException("File path cannot be null or empty");
        }
        Path path = Path.of(filePath);
        Files.readAllLines(path);
    }
}

class MathUtils {
    public double divide(double a, double b) {
        if (b == 0) {
            throw new ArithmeticException("Division by zero");
        }
        return a / b;
    }
}

class DatabaseService {
    public void connect() throws SQLException, ClassNotFoundException {
        if (DB_URL == null || DB_USER == null || DB_PASSWORD == null) {
            throw new IllegalStateException("Database credentials not configured");
        }
        Connection connection = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
        connection.close();
    }
}

class ThreadExample {
    public void startThread() {
        Runnable task = () -> {
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        };
        new Thread(task).start();
    }
}