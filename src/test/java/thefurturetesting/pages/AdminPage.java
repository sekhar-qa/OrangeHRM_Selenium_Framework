package thefurturetesting.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class AdminPage {

    WebDriver driver;

    public AdminPage(WebDriver driver){

        this.driver = driver;
    }

    // Admin menu locator
    By adminMenu = By.xpath("//span[text()='Admin']");

    // Add button locator
    By addButton = By.xpath("//button[text()=' Add ']");

    // Open Admin module
    public void openAdminModule() {

        driver.findElement(adminMenu).click();
    }

    // Click Add button
    public void clickAddButton() {

        driver.findElement(addButton).click();
    }

}
