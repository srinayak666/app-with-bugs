package com.example.demo;

import java.util.Properties;
import java.io.InputStream;
import java.io.IOException;

public class MathUtils {
    private static final String FACTORY_CONFIG = "factorial-config.properties";

    public MathUtils() {
        try (InputStream input = MathUtils.class.getClassLoader().getResourceAsStream(FACTORY_CONFIG)) {
            if (input == null) {
                throw new IllegalStateException("Config file not found: " + FACTORY_CONFIG);
            }
            Properties config = new Properties();
            config.load(input);
        } catch (IOException e) {
            throw new IllegalStateException("Failed to load config file", e);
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
        if (n > 20) {
            throw new IllegalArgumentException("Factorial exceeds maximum supported value (20)");
        }

        int result = 1;
        for (int i = 1; i <= n; i++) {
            result *= i;
        }
        return result;
    }
}