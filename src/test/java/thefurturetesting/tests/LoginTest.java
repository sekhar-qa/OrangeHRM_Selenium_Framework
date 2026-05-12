package thefurturetesting.tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import thefurturetesting.pages.DashboardPage;
import thefurturetesting.pages.LoginPage;
import thefurturetesting.utils.BaseTest;
import thefurturetesting.utils.TestData;

public class LoginTest extends BaseTest {

    @Test
    public void VerifyValidLogin(){

//        Create LoginPage Object
        LoginPage loginPage = new LoginPage(driver);

//        Create DashBoardPage Object
        DashboardPage dashboardPage = new DashboardPage(driver);

//        Perform Login
        loginPage.login(TestData.username,TestData.password);

//        Verify Dashboard
//        Assert.assertEquals(dashboardPage.isDashboardDisplayed());
        Assert.assertTrue(dashboardPage.isDashboardDisplayed());
    }
}
