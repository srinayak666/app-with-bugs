package com.example.demo;

import java.sql.Connection;
import java.sql.DriverManager;

public class DatabaseService {

    public void connect() {

        try {

            String url = "jdbc:mysql://localhost:3306/test";
            String user = "root";
package com.example.demo;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseService

            Connection conn =
                    DriverManager.getConnection(url, user, password);
package com.example.demo;

import java.sql.Connection;
import java.sql.DriverManager;
package com.example.demo;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseService

public class DatabaseService
            System.out.println("Connected to DB");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
