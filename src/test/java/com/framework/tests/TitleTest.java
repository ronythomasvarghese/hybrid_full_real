package com.framework.tests;
import com.framework.drivers.DriverManager;
import com.framework.utils.ConfigReader;
import org.testng.Assert;
import org.testng.annotations.Test;

public class TitleTest extends BaseTest {

    @Test(description = "Verify page title contains OrangeHRM")
    public void verifyTitle() {
        String title = DriverManager.getDriver().getTitle();
        log.info("Title name: " + title);
       // System.out.println(title);
        Assert.assertTrue(title.contains("OrangeHRM"), "Title did not contain expected text. Actual: " + title);
    }
}
