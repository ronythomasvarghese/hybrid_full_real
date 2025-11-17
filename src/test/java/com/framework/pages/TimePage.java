package com.framework.pages;

import com.framework.drivers.DriverManager;
import org.openqa.selenium.support.PageFactory;

public class TimePage extends BasePage {

    public TimePage() {
        PageFactory.initElements(DriverManager.getDriver(), this);
    }
}