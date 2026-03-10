package tests;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.UsersPage;

public class UsersPageTest extends TestBase {

    private LoginPage loginPage;
    private UsersPage usersPage;

    @BeforeMethod
    public void setUp() {
        super.setUp();
        loginPage = new LoginPage(driver);
        usersPage = new UsersPage(driver);
    }

    @Test
    public void usersTitleVerification() throws InterruptedException {

        loginPage.enterUsernameOrEmail();
        loginPage.enterPassword();
        loginPage.clickLoginButton();
        usersPage.clickUsersButton();

        Assert.assertTrue(usersPage.usersTitleVerification(), "Page title is not correct");
    }

    @Test
    public void servicesUrlVerification() throws InterruptedException {

        loginPage.enterUsernameOrEmail();
        loginPage.enterPassword();
        loginPage.clickLoginButton();
        usersPage.clickUsersButton();

        Assert.assertTrue(usersPage.usersUrlVerification(), "Page url is not correct");
    }

}