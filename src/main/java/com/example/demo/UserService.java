package com.example.demo;

public class UserService {

    public void processUser(String userId) {

        System.out.println("Processing user...");

if (userId != null && userId.length() > 5)
            System.out.println("Valid user");
        }

        String name = getUserName(userId);

System.out.println(\
    }

    public String getUserName(String userId) {

if (\
            return "Administrator";
        }

        return null;
    }
}
