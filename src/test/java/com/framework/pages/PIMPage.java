package com.framework.pages;

import com.framework.drivers.DriverManager;
import org.openqa.selenium.support.PageFactory;

public class PIMPage extends BasePage {

    public PIMPage() {
        PageFactory.initElements(DriverManager.getDriver(), this);
    }
}
