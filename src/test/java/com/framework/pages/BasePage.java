package com.framework.pages;

import com.framework.drivers.DriverManager;
import com.framework.utils.StepLogger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class BasePage {

    protected WebDriver driver;
    protected WebDriverWait wait;
    protected Actions actions;

    public BasePage() {
        this.driver = DriverManager.getDriver();
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        this.actions = new Actions(driver);
    }

    protected void click(WebElement element) {
        StepLogger.info("Clicking on element: " + element.toString());
        wait.until(ExpectedConditions.elementToBeClickable(element)).click();
        StepLogger.pass("Clicked on element");
    }

    protected void type(WebElement element, String text) {
        StepLogger.info("Entering text: " + text + " into " + element.toString());
        wait.until(ExpectedConditions.visibilityOf(element)).clear();
        element.sendKeys(text);
        StepLogger.pass("Text entered: " + text);
    }

    protected String getText(WebElement element) {
        return wait.until(ExpectedConditions.visibilityOf(element)).getText();
    }

    protected void hover(WebElement element) {
        actions.moveToElement(wait.until(ExpectedConditions.visibilityOf(element))).perform();
    }
}
