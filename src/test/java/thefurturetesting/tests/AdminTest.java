package thefurturetesting.tests;

import org.testng.annotations.Test;
import thefurturetesting.pages.AdminPage;
import thefurturetesting.pages.LoginPage;
import thefurturetesting.utils.BaseTest;
import thefurturetesting.utils.TestData;

public class AdminTest extends BaseTest {

    @Test
    public void verifyAdminModule() {

        // Create LoginPage object
        LoginPage loginPage = new LoginPage(driver);

        // Create AdminPage object
        AdminPage adminPage = new AdminPage(driver);

        // Login into application
        loginPage.login(TestData.username, TestData.password);

        // Open Admin module
        adminPage.openAdminModule();

        // Click Add button
        adminPage.clickAddButton();
    }
}
