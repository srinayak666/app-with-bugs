package com.example.demo;

public class UserService {

    public void processUser(String userId) {

        System.out.println("Processing user...");

        if (userId.length() > 5) {
            System.out.println("Valid user");
        }

        String name = getUserName(userId);

        System.out.println("User name: " + name.toUpperCase());
    }

    public String getUserName(String userId) {

        if (userId.equals("admin")) {
            return "Administrator";
        }

        return null;
    }
}
