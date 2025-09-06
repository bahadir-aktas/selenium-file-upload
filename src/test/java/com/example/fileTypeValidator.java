package com.example;

import java.nio.file.Path;

public class fileTypeValidator {
    public static void assertSupportedFileType(Path path) {
        String fileName = path.getFileName().toString().toLowerCase();
        if (!(fileName.endsWith(".zip") || fileName.endsWith(".jpeg") || fileName.endsWith(".png"))) {
            throw new RuntimeException("Unsupported file type: " + path);
        }
    }
}
