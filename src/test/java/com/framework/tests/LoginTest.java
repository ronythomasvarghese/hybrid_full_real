package com.framework.tests;

import com.framework.pages.DashboardPage;
import com.framework.pages.LoginPage;
import com.framework.utils.ConfigReader;
import com.framework.utils.RetryAnalyzer;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import io.qameta.allure.*;

@Epic("Login Module")
@Feature("Login Tests")
public class LoginTest extends BaseTest {

    @Test(retryAnalyzer = RetryAnalyzer.class, description = "Valid login test")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Verify user can login with valid credentials")
    public void validLoginTest() {
        DashboardPage dashboard = new LoginPage()
                .login(ConfigReader.get("username"), ConfigReader.get("password"));

        Assert.assertTrue(dashboard.isDashboardDisplayed(), "Dashboard not loaded!");

        // Navigate menu
        dashboard.goToPIM();
    }
}
