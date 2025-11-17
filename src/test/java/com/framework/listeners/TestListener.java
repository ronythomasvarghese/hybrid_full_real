package com.framework.listeners;

import com.framework.reports.ExtentManager;
import com.framework.utils.ScreenshotUtil;
import io.qameta.allure.Allure;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import java.io.FileInputStream;

public class TestListener implements ITestListener {

    @Override
    public void onStart(ITestContext context) { }

    @Override
    public void onTestStart(ITestResult result) {
        ExtentManager.createTest(result.getMethod().getMethodName());
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        ExtentManager.getTest().pass("Test passed");
    }

    @Override
    public void onTestFailure(ITestResult result) {
        String path = ScreenshotUtil.takeScreenshot(result.getMethod().getMethodName());
        // attach to Allure
        try (FileInputStream fis = new FileInputStream(path)) {
            Allure.addAttachment("Screenshot - " + result.getMethod().getMethodName(), fis);
        } catch (Exception e) {
            // ignore
        }
        // attach to Extent
        ExtentManager.getTest().fail(result.getThrowable()).addScreenCaptureFromPath(path);
    }

    @Override public void onTestSkipped(ITestResult result) {
        ExtentManager.getTest().skip("Test skipped");
    }

    @Override public void onFinish(ITestContext context) {
        ExtentManager.flush();
    }
}
