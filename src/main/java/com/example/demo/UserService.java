package com.example.demo;

public class UserService {

    public void processUser(String userId) {

        System.out.println("Processing user...");

        if (userId != null && userId.length() > 5) {
            System.out.println("Valid user");
        } else if (userId == null) {
            System.out.println("User ID is null.");
        } else {
            System.out.println("User ID is too short or invalid.");
        }

        String name = getUserName(userId);

        if (name != null) {
            System.out.println("User name: " + name.toUpperCase());
        } else {
            System.out.println("User name: Not available for user ID: " + userId);
        }
    }

    public String getUserName(String userId) {

        if ("admin".equals(userId)) { // Handles userId being null safely
            return "Administrator";
        }

        return null;
    }
}