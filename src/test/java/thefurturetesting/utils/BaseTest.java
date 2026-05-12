package thefurturetesting.utils;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class BaseTest {

//    Create Webdriver reference
    public WebDriver driver;

//    This is methods runs before every test
    @BeforeMethod
    public void setup(){
//        Automatically setup chrome driver
        WebDriverManager.chromedriver().setup();

//        Launch Chrome Browser
        driver = new ChromeDriver();

//        Maximum browser window
        driver.manage().window().maximize();
//        Open OrangeHRM Applications URL
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
    }

    @AfterMethod
    public void tearDown(){
//        Close the Browser
        driver.quit();
    }
}
