package com.framework.reports;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentManager {

    private static ExtentReports extent;
    private static ThreadLocal<ExtentTest> tlTest = new ThreadLocal<>();

    static {
        ExtentSparkReporter spark = new ExtentSparkReporter("reports/extent-report.html");
        extent = new ExtentReports();
        extent.attachReporter(spark);
    }

    public static void createTest(String name) {
        ExtentTest t = extent.createTest(name);
        tlTest.set(t);
    }

    public static ExtentTest getTest() {
        return tlTest.get();
    }

    public static void flush() {
        extent.flush();
    }
}
