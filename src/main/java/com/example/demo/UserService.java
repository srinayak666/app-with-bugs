package com.example.demo;

public class UserService {

    public void processUser(String userId) {

        if (userId != null && userId.length() > 5) 

        if (userId.length() > 5) {
            System.out.println("Valid user");
        }

        String name = getUserName(userId);

        System.out.println("User name: " + name.toUpperCase());
    }

    public String getUserName(String userId) {
        if (\
        if (userId.equals("admin")) {
            return "Administrator";
        return \

        return null;
    }
}
