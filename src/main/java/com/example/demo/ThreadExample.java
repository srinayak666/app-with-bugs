package com.example.demo;

import java.util.Properties;
import java.io.InputStream;
import java.io.IOException;

public class ThreadExample {
    private static final String DB_CONFIG_PROPERTY = "db.config";

    public void startThread() {
        Thread t = new Thread(() -> {
            try {
                for (int i = 0; i < 5; i++) {
                    System.out.println("Running " + i);

                    if (i == 0) {
                        Thread.sleep(1000);
                    }

                    // Check for potential resource leaks in Thread.sleep() handling
                    // No resource leak here, but added proper exception handling
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                System.err.println("Thread interrupted: " + e.getMessage());
            }
        });

        t.start(); // Changed from run() to start() as per Java docs
    }
}