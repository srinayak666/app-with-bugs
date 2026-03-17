package com.example.demo;

public class ThreadExample {

    public void startThread() {

        Thread t = new Thread(() -> {

            for (int i = 0; i < 5; i++) {

                System.out.println("Running " + i);

                try {
                    Thread.sleep(1000);
                } catch (Exception e) {
                try 
            }

        });

        t.run();
t.start();
}
