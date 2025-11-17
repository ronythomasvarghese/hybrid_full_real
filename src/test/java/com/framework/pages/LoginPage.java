package com.framework.pages;

import com.framework.drivers.DriverManager;
import com.framework.utils.StepLogger;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.pagefactory.AjaxElementLocatorFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class LoginPage extends BasePage {

    public LoginPage() {

        // Initialize elements with smart waits (AjaxElementLocatorFactory)
        PageFactory.initElements(
                new AjaxElementLocatorFactory(DriverManager.getDriver(), 10), this
        );
    }

    @FindBy(name = "username")
    private WebElement usernameField;

    @FindBy(name = "password")
    private WebElement passwordField;

    @FindBy(xpath = "//button[@type='submit']")
    private WebElement loginButton;

    /**
     * Login to application & return DashboardPage
     */
    public DashboardPage login(String user, String pass) {

        StepLogger.info("Starting login to OrangeHRM");

        StepLogger.info("Waiting for Username field to be visible");
        wait.until(ExpectedConditions.visibilityOf(usernameField));
        type(usernameField, user);
        StepLogger.pass("Username entered");

        StepLogger.info("Waiting for Password field");
        wait.until(ExpectedConditions.visibilityOf(passwordField));
        type(passwordField, pass);
        StepLogger.pass("Password entered");

        StepLogger.info("Clicking Login button");
        click(loginButton);

        StepLogger.pass("Login successful → Navigating to Dashboard");

        return new DashboardPage();
    }
}
