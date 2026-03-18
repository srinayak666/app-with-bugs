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

                    if (i == 0) {
                        TimeUnit.MILLISECONDS.sleep(1000);
                    }

                    if (DB_URL == null || DB_USER == null || DB_PASSWORD == null) {
                        throw new IllegalStateException("Database credentials not configured");
                    }
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });

        t.start();
    }
}