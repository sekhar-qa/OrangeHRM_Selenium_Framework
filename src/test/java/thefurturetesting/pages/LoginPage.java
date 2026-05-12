package thefurturetesting.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {

//    Create webdriver reference
    WebDriver driver;

//    Constructor
    public LoginPage(WebDriver driver){

//        Store driver in current class
        this.driver = driver;
    }

    // Locator for username textbox
    By usernameInput = By.name("username");

    // Locator for password textbox
    By passwordInput = By.name("password");

    // Locator for login button
    By loginButton = By.xpath("//button[@type='submit']");

//    This is Actions
    // Enter username
    public void enterUsername(String username) {

        driver.findElement(usernameInput).sendKeys(username);
    }

    // Enter password
    public void enterPassword(String password) {

        driver.findElement(passwordInput).sendKeys(password);
    }

    // Click login button
    public void clickLoginButton() {

        driver.findElement(loginButton).click();
    }

    // Complete reusable login method
    public void login(String username, String password) {

        enterUsername(username);

        enterPassword(password);

        clickLoginButton();
    }
}

