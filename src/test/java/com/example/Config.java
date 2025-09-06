package com.example;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class Config {

    private static Properties properties = new Properties();

    static {
        try {
            // Load properties from the config file
            FileInputStream input = new FileInputStream("config.properties"); // Path to your config file
            properties.load(input);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static String getValidExtensions() {
        // Get valid file extensions from the config file, defaulting to .jpeg, .jpg, .png, .txt if not set
        return properties.getProperty("validFileExtensions", ".jpeg,.jpg,.png,.txt");
    }

    public static String getLogFilePath() {
        // Get log file path from the config file, defaulting to upload_log.log if not set
        return properties.getProperty("logFilePath", "upload_log.log");
    }
}
