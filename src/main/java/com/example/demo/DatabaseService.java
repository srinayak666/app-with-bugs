package com.example.demo;

import java.sql.Connection;
import java.sql.DriverManager;

public class DatabaseService {

    public void connect() {

        try {
            String url = System.getenv(\
            String url = "jdbc:mysql://localhost:3306/test";
            String user = "root";
            String password = "root123";
        try (Connection conn = DriverManager.getConnection(url, user, password)) 
            Connection conn =
                    DriverManager.getConnection(url, user, password);

        // Assuming try-with-resources from the Connection resource leak fix has been applied.\n        // Requires adding 'import java.sql.SQLException;', 'import java.util.logging.Logger;',\n        // 'import java.util.logging.Level;' and a Logger instance in the class (e.g., 'private static final Logger logger = Logger.getLogger(DatabaseService.class.getName());').\n        try (Connection conn = DriverManager.getConnection(url, user, password)) 

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
