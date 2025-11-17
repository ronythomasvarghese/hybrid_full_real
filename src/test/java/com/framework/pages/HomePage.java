package com.framework.pages;

import com.framework.drivers.DriverManager;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {

    public HomePage() {

        PageFactory.initElements(DriverManager.getDriver(), this);
    }

    @FindBy(id = "dashboard")
    private WebElement dashboardHeader;

    public boolean isDashboardLoaded() {
        try {
            return dashboardHeader.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}
