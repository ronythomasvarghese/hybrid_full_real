package com.framework.utils;

import com.aventstack.extentreports.Status;
import com.framework.reports.ExtentManager;
import io.qameta.allure.Allure;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class StepLogger {

    private static final Logger logger = LogManager.getLogger(StepLogger.class);

    public static void info(String message) {
        // Console + Log file
        logger.info(message);

        // Extent Report
        ExtentManager.getTest().log(Status.INFO, message);

        // Allure
        Allure.step(message);
    }

    public static void pass(String message) {
        logger.info("PASS: " + message);
        ExtentManager.getTest().log(Status.PASS, message);
        Allure.step("PASS: " + message);
    }

    public static void fail(String message) {
        logger.error("FAIL: " + message);
        ExtentManager.getTest().log(Status.FAIL, message);
        Allure.step("FAIL: " + message);
    }
}
