package tests;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.ServicesPage;

public class ServicesPageTest extends TestBase {

    private LoginPage loginPage;
    private ServicesPage servicesPage;

    @BeforeMethod
    public void setUp() {
        super.setUp();
        loginPage = new LoginPage(driver);
        servicesPage = new ServicesPage(driver);
    }

    @Test
    public void servicesTitleVerification() throws InterruptedException {

        loginPage.enterUsernameOrEmail();
        loginPage.enterPassword();
        loginPage.clickLoginButton();
        servicesPage.clickServicesButton();

        Assert.assertTrue(servicesPage.servicesTitleVerification(), "Page title is not correct");
    }

    @Test
    public void servicesUrlVerification() throws InterruptedException {

        loginPage.enterUsernameOrEmail();
        loginPage.enterPassword();
        loginPage.clickLoginButton();
        servicesPage.clickServicesButton();

        Assert.assertTrue(servicesPage.servicesUrlVerification(), "Page url is not correct");
    }

}