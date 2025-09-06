package com.example;

import java.nio.file.Files;
import java.nio.file.Path;

public class fileExistenceChecker {
    public static void assertFileExists(Path path) {
        if (!Files.exists(path)) {
            throw new RuntimeException("File does not exist: " + path.toAbsolutePath());
        }
    }
}
