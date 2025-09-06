package com.example;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.nio.file.Path;
import java.time.Duration;

public class fileUploader {
    public static void uploadFile(Path path) {
        driverManager.driver.get("https://the-internet.herokuapp.com/upload");

        driverManager.driver.findElement(By.id("file-upload")).sendKeys(path.toAbsolutePath().toString());
        driverManager.driver.findElement(By.id("file-submit")).click();

        WebDriverWait wait = new WebDriverWait(driverManager.driver, Duration.ofSeconds(5));
        wait.until(ExpectedConditions.textToBePresentInElementLocated(By.tagName("h3"), "File Uploaded!"));

        String uploadedFileName = driverManager.driver.findElement(By.id("uploaded-files")).getText();
        String expectedFileName = path.getFileName().toString();

        if (!uploadedFileName.equals(expectedFileName)) {
            throw new RuntimeException("Uploaded file name mismatch: expected '" + expectedFileName + "' but got '" + uploadedFileName + "'");
        }
    }
}
