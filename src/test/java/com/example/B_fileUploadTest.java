package com.example;

import org.junit.*;

import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;

import java.nio.file.Paths;
import java.util.Arrays;
import java.util.Collection;

@RunWith(Parameterized.class)
public class B_fileUploadTest {

    private String filePath;

    public B_fileUploadTest(String filePath) {
        this.filePath = filePath;
    }

    @Parameterized.Parameters
    public static Collection<Object[]> filePaths() {
        return Arrays.asList(new Object[][] {
                { "src/test/resources/asd upload demo test.jpeg" },
                { "src/test/resources/ASD.png" },
                { "src/test/resources/test.zip" },
                { "src/test/resources/abc.txt" },
                { "src/test/resources/noexists.zip" }
        });
    }

    @Before
    public void setUp() {
        Assume.assumeTrue("Skipping fileUploadTest because preCheckTest is failed.", testStatus.preCheckPassed);
        System.setProperty("webdriver.chrome.driver", "/usr/local/bin/chromedriver");
    }

    @Test
    public void fileUpload() {
        fileUploadHelper.performFileUploadTest(Paths.get(filePath));
    }

    @AfterClass
    public static void tearDownAll() {
        if (driverManager.driver != null) {
            driverManager.driver.quit();
        }
    }
}
