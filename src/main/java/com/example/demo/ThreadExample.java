package com.example.demo;

public class ThreadExample {

    public void startThread() {

        Thread t = new Thread(() -> {

            for (int i = 0; i < 5; i++) {

                System.out.println("Running " + i);

                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt(); // Restore the interrupted status
                    break; // Exit the loop if the thread is interrupted
                }
            }

        });

        t.start(); // Correctly start the new thread
    }
}