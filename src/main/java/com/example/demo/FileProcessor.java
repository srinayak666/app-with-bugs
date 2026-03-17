package com.example.demo;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.Properties;

public class FileProcessor {

    private static final String FILE_CONFIG_PATH = "file.config";

    public void readFile(String fileName) {
        Properties config = new Properties();
        try (BufferedReader configReader = new BufferedReader(
                new FileReader(FILE_CONFIG_PATH, StandardCharsets.UTF_8))) {
            config.load(configReader);
        } catch (IOException e) {
            System.err.println("Failed to load config: " + e.getMessage());
            return;
        }

        String filePath = config.getProperty("file.path", fileName);

        try (BufferedReader reader = new BufferedReader(
                new FileReader(filePath, StandardCharsets.UTF_8))) {
            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }
        } catch (IOException e) {
            System.err.println("Failed to read file: " + e.getMessage());
        }
    }
}