package com.framework.pages;

import com.framework.drivers.DriverManager;
import org.openqa.selenium.support.PageFactory;

public class LeavePage extends BasePage {

    public LeavePage() {
        PageFactory.initElements(DriverManager.getDriver(), this);
    }
}