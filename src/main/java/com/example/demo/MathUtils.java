package com.example.demo;

public class MathUtils {

    public int divide(int a, int b) {
        return a / b;
    }

    public int factorial(int n) {

        int result = 1;

        for (int i = 1; i <= n; i++) {
            result *= i;
        }

        return result;
    }
}
