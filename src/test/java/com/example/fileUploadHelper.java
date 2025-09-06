package com.example;

import java.nio.file.Path;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class fileUploadHelper {
    public static void performFileUploadTest(Path path) {
        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));

        try {
            fileExistenceChecker.assertFileExists(path);
            fileTypeValidator.assertSupportedFileType(path);
            fileUploader.uploadFile(path);

            System.out.println("[" + timestamp + "] ✅ fileUploadTest PASSED for file: " + path);
        } catch (RuntimeException e) {
            System.err.println("[" + timestamp + "] ❌ fileUploadTest FAILED for file: " + path + " - Reason: " + e.getMessage());
            throw e;
        }
    }
}
