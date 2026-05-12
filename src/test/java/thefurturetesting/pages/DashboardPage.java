package thefurturetesting.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class DashboardPage {

//    Webdriver reference
    WebDriver driver;

    public DashboardPage(WebDriver driver){
        this.driver = driver;
    }
    // Dashboard heading locator
    By dashboardHeading = By.xpath("//h6[text()='Dashboard']");

    // Verify dashboard displayed
    public boolean isDashboardDisplayed() {

        return driver.findElement(dashboardHeading).isDisplayed();
    }
}
