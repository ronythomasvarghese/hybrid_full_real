package com.framework.pages;

import com.framework.drivers.DriverManager;
import org.openqa.selenium.support.PageFactory;

public class AdminPage extends BasePage {

    public AdminPage() {
        PageFactory.initElements(DriverManager.getDriver(), this);
    }
}
