package com.framework.pages;

import com.framework.drivers.DriverManager;
import org.openqa.selenium.support.PageFactory;

public class MyInfoPage extends BasePage {

    public MyInfoPage() {
        PageFactory.initElements(DriverManager.getDriver(), this);
    }
}