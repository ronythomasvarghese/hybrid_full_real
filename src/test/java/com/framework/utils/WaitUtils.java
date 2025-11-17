package com.framework.utils;

import com.framework.drivers.DriverManager;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class WaitUtils {

    private static WebDriverWait getWait(int seconds) {
        return new WebDriverWait(DriverManager.getDriver(), Duration.ofSeconds(seconds));
    }

    public static WebElement waitForVisible(WebElement element) {
        return getWait(10).until(ExpectedConditions.visibilityOf(element));
    }

    public static WebElement waitForClickable(WebElement element) {
        return getWait(10).until(ExpectedConditions.elementToBeClickable(element));
    }

    public static void waitForUrlContains(String partialUrl) {
        getWait(10).until(ExpectedConditions.urlContains(partialUrl));
    }
}
