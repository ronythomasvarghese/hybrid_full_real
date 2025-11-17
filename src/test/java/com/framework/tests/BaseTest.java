package com.framework.tests;

import com.framework.drivers.DriverManager;
import com.framework.utils.ConfigReader;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterSuite;

import java.time.Duration;

public class BaseTest {

    protected WebDriver driver;
    protected Logger log = LogManager.getLogger(this.getClass());

    @BeforeMethod(alwaysRun = true)
    public void setUp() {
        ConfigReader.load();

        DriverManager.initDriver();
        driver = DriverManager.getDriver();

        log.info("Navigating to baseUrl: " + ConfigReader.get("url"));

        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get(ConfigReader.get("url"));
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        log.info("Quitting driver after test method...");
        DriverManager.quitDriver();
    }

    @AfterSuite(alwaysRun = true)
    public void cleanUpSuite() {
        // extra safety: ensures no browser stays open
        try {
            DriverManager.quitDriver();
            log.info("Force-closed any remaining drivers after suite.");
        } catch (Exception ignored) {}
    }
}
