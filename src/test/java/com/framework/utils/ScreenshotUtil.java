package com.framework.utils;

import com.framework.drivers.DriverManager;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

public class ScreenshotUtil {

    public static String takeScreenshot(String testName) {
        try {
            byte[] data = ((TakesScreenshot) DriverManager.getDriver()).getScreenshotAs(OutputType.BYTES);
            Files.createDirectories(Paths.get("screenshots"));
            String path = "screenshots/" + testName + "_" + System.currentTimeMillis() + ".png";
            Files.write(Paths.get(path), data);
            return path;
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }
}
