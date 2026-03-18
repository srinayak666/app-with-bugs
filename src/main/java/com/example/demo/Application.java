package com.example.demo;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;

public class Application {
    public static void main(String[] args) {
        UserService userService = new UserService();
        String userId = System.getenv("USER_ID");
        if (userId == null) {
            userId = "default_user";
        }
        userService.processUser(userId);

        FileProcessor fp = new FileProcessor();
        try {
            fp.readFile("test.txt");
        } catch (IOException e) {
            System.err.println("File read error: " + e.getMessage());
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
        } catch (Exception e) {
            System.err.println("Database connection error: " + e.getMessage());
        }

        ThreadExample te = new ThreadExample();
        te.startThread();
    }
}