package com.example.demo;

public class UserService {

    public void processUser(String userId) {

        System.out.println("Processing user...");

        if (userId != null && userId.length() > 5) {
            System.out.println("Valid user");
        }

        String name = getUserName(userId);

        if (name != null) {
            System.out.println("User name: " + name.toUpperCase());
        } else {
            System.out.println("User name: Not found or null");
        }
    }

    public String getUserName(String userId) {

        if (userId != null && userId.equals("admin")) {
            return "Administrator";
        }

        return null;
    }
}