package com.framework.pages;

import com.framework.drivers.DriverManager;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.pagefactory.AjaxElementLocatorFactory;

public class DashboardPage extends BasePage {

    public DashboardPage() {
        PageFactory.initElements(new AjaxElementLocatorFactory(
                DriverManager.getDriver(), 10), this);
    }

    @FindBy(xpath = "//h6[text()='Dashboard']")
    private WebElement dashboardHeader;

    // Menu options
    @FindBy(xpath = "//span[text()='Admin']")
    private WebElement adminMenu;

    @FindBy(xpath = "//span[text()='PIM']")
    private WebElement pimMenu;

    @FindBy(xpath = "//span[text()='Leave']")
    private WebElement leaveMenu;

    @FindBy(xpath = "//span[text()='Time']")
    private WebElement timeMenu;

    @FindBy(xpath = "//span[text()='My Info']")
    private WebElement myInfoMenu;

    public boolean isDashboardDisplayed() {
        return dashboardHeader.isDisplayed();
    }

    public AdminPage goToAdmin() {
        click(adminMenu);
        return new AdminPage();
    }

    public PIMPage goToPIM() {
        click(pimMenu);
        return new PIMPage();
    }

    public LeavePage goToLeave() {
        click(leaveMenu);
        return new LeavePage();
    }

    public TimePage goToTime() {
        click(timeMenu);
        return new TimePage();
    }

    public MyInfoPage goToMyInfo() {
        click(myInfoMenu);
        return new MyInfoPage();
    }
}
