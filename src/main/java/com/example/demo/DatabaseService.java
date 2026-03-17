package com.example.demo;

import java.sql.Connection;
import java.sql.DriverManager;

public class DatabaseService {

    public void connect() {

        try {

            String url = "jdbc:mysql://localhost:3306/test";
            String user = "root";
            String password = "root123";

            Connection conn =
                    DriverManager.getConnection(url, user, password);

            System.out.println("Connected to DB");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
