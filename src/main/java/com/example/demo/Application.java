package com.example.demo;

public class Application {

    public static void main(String[] args) {

        UserService userService = new UserService();

        String userId = null;

        userService.processUser(userId);

        FileProcessor fp = new FileProcessor();
        fp.readFile("test.txt");

        MathUtils math = new MathUtils();
        System.out.println(math.divide(10, 0));

        DatabaseService db = new DatabaseService();
        db.connect();

        ThreadExample te = new ThreadExample();
        te.startThread();
    }
}
