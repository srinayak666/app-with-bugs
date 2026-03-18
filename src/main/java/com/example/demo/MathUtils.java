package com.example.demo;

import java.util.Properties;
import java.io.InputStream;

public class MathUtils {
    private static final String FACTORY_ENV_VAR = "FACTORY_MAX_VALUE";

    public MathUtils() {
        try (InputStream input = MathUtils.class.getClassLoader().getResourceAsStream(FACTORY_ENV_VAR)) {
            if (input == null) {
                throw new IllegalStateException("Environment variable " + FACTORY_ENV_VAR + " not found");
            }
            Properties props = new Properties();
            props.load(input);
            // No need to store as static final is already immutable
        } catch (Exception e) {
            throw new IllegalStateException("Failed to load environment variable", e);
        }
    }

    public int divide(int a, int b) {
        if (b == 0) {
            throw new ArithmeticException("Division by zero");
        }
        return a / b;
    }

    public int factorial(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("Factorial is not defined for negative numbers");
        }
        if (n > 12) { // Prevents Integer overflow for standard int range
            throw new IllegalArgumentException("Input too large for factorial calculation");
        }

        int result = 1;
        for (int i = 1; i <= n; i++) {
            result *= i;
        }
        return result;
    }
}