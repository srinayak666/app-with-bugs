package com.example.demo;

import java.util.Properties;
import java.io.InputStream;

public class MathUtils {
    private static final String FACTORY_ENV_VAR = "MATH_FACTORY_MAX_VALUE";

    public MathUtils() {
        Properties envProps = new Properties();
        try (InputStream input = MathUtils.class.getClassLoader().getResourceAsStream(FACTORY_ENV_VAR)) {
            if (input == null) {
                throw new IllegalStateException("Environment variable " + FACTORY_ENV_VAR + " not found");
            }
            envProps.load(input);
            // No need to store max value as it's read-only
        } catch (Exception e) {
            throw new RuntimeException("Failed to load environment variable", e);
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
        if (n > Integer.MAX_VALUE) {
            throw new IllegalArgumentException("Input too large for factorial calculation");
        }

        int result = 1;
        for (int i = 1; i <= n; i++) {
            result *= i;
        }
        return result;
    }
}