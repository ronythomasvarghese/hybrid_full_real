package com.framework.drivers;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class DriverManager {

    private static final ThreadLocal<WebDriver> tlDriver = new ThreadLocal<>();

    // Initialize driver for each test method
    public static void initDriver() {
        if (tlDriver.get() == null) {
            WebDriverManager.chromedriver().setup();
            WebDriver driver = new ChromeDriver();
            tlDriver.set(driver);
        }
    }

    // Return driver
    public static WebDriver getDriver() {
        return tlDriver.get();
    }

    // Quit driver (safe close)
    public static void quitDriver() {
        try {
            WebDriver driver = tlDriver.get();
            if (driver != null) {
                driver.quit();
                tlDriver.remove();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
