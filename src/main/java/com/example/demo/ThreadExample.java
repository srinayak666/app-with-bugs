package com.example.demo;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.NamedThreadGroup;

public class ThreadExample {
    private static final String DB_URL = System.getenv("DB_URL");
    private static final String DB_USER = System.getenv("DB_USER");
    private static final String DB_PASSWORD = System.getenv("DB_PASSWORD");

    public void startThread() {
        Thread t = new Thread(() -> {
            try {
                for (int i = 0; i < 5; i++) {
                    System.out.println("Running " + i);

                    if (i == 4) {
                        try {
                            Thread.sleep(1000);
                        } catch (InterruptedException e) {
                            Thread.currentThread().interrupt();
                        }
                    }
                }
            } catch (Exception e) {
                System.err.println("Thread execution error: " + e.getMessage());
            }
        });

        t.start();
    }
}