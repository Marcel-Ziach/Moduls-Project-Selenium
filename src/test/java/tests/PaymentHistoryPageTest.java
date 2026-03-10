package tests;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.PaymentHistoryPage;

public class PaymentHistoryPageTest extends TestBase {

    private LoginPage loginPage;
    private PaymentHistoryPage paymentHistoryPage;

    @BeforeMethod
    public void setUp() {
        super.setUp();
        loginPage = new LoginPage(driver);
        paymentHistoryPage = new PaymentHistoryPage(driver);
    }

    @Test
    public void paymentHistoryTitleVerification() throws InterruptedException {

        loginPage.enterUsernameOrEmail();
        loginPage.enterPassword();
        loginPage.clickLoginButton();
        paymentHistoryPage.clickPaymentHistoryButton();

        Assert.assertTrue(paymentHistoryPage.paymentHistoryTitleVerification(), "Page title is not correct");
    }

    @Test
    public void servicesUrlVerification() throws InterruptedException {

        loginPage.enterUsernameOrEmail();
        loginPage.enterPassword();
        loginPage.clickLoginButton();
        paymentHistoryPage.clickPaymentHistoryButton();

        Assert.assertTrue(paymentHistoryPage.paymentHistoryUrlVerification(), "Page url is not correct");
    }

}