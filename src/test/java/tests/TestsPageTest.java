package tests;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.TestsPage;

public class TestsPageTest extends TestBase {

    private LoginPage loginPage;
    private TestsPage testsPage;

    @BeforeMethod
    public void setUp() {
        super.setUp();
        loginPage = new LoginPage(driver);
        testsPage = new TestsPage(driver);
    }

    @Test
    public void testsTitleVerification() throws InterruptedException {

        loginPage.enterUsernameOrEmail();
        loginPage.enterPassword();
        loginPage.clickLoginButton();
        testsPage.clickTestsButton();

        Assert.assertTrue(testsPage.testsTitleVerification(), "Page title is not correct");
    }

    @Test
    public void servicesUrlVerification() throws InterruptedException {

        loginPage.enterUsernameOrEmail();
        loginPage.enterPassword();
        loginPage.clickLoginButton();
        testsPage.clickTestsButton();

        Assert.assertTrue(testsPage.testsUrlVerification(), "Page url is not correct");
    }

}