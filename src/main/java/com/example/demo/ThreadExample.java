package com.example.demo;

import java.util.Properties;
import java.io.InputStream;
import java.io.IOException;

public class ThreadExample {
    private static final String DB_CONFIG_PROPERTY = "db.config";

    public void startThread() {
        Thread t = new Thread(() -> {
            for (int i = 0; i < 5; i++) {
                System.out.println("Running " + i);

                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
        });

        t.start();
    }
}