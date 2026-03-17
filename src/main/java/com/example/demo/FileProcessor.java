package com.example.demo;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class FileProcessor {

public void readFile(String fileName)

try (BufferedReader reader = new BufferedReader(new FileReader(fileName)))

        try {

            reader = new BufferedReader(new FileReader(fileName));

            String line;

            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }

        } catch (IOException e) {
} catch (IOException e)
        }
    }
}
