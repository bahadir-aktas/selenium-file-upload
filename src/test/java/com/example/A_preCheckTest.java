package com.example;

import org.junit.Before;
import org.junit.Test;
import org.junit.After;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import org.junit.Assert;

public class A_preCheckTest {

    @Before
    public void setUp()
    {
        System.setProperty("webdriver.chrome.driver", "/usr/local/bin/chromedriver");

        ChromeOptions options = new ChromeOptions();
        options.addArguments("--disable-dev-shm-usage");
        options.addArguments("--no-sandbox");
        options.addArguments("--headless");

        // the options part is important. without them the Test will be failed.

        driverManager.driver = new ChromeDriver(options);
    }

    @Test
    public void isOpened()
    {
        driverManager.driver.get("https://the-internet.herokuapp.com/upload");
        String expectedTitle = "The Internet";
        String title = driverManager.driver.getTitle();

        try {
            Assert.assertEquals(expectedTitle,title);
            System.out.println("preCheckTest passed");
            testStatus.preCheckPassed = true;

        } catch(AssertionError e){
            System.out.println("preCheckTest failed");
            Assert.fail("The website could not be accessed.");
        }
    }

    @After
    public void tearDown()
    {}
}
