package tests;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.SalesReportPage;

public class SalesReportPageTest extends TestBase {

    private LoginPage loginPage;
    private SalesReportPage salesReportPage;

    @BeforeMethod
    public void setUp() {
        super.setUp();
        loginPage = new LoginPage(driver);
        salesReportPage = new SalesReportPage(driver);
    }

    @Test
    public void salesReportTitleVerification() throws InterruptedException {

        loginPage.enterUsernameOrEmail();
        loginPage.enterPassword();
        loginPage.clickLoginButton();
        salesReportPage.clickSalesReportButton();

        Assert.assertTrue(salesReportPage.salesReportTitleVerification(), "Page title is not correct");
    }

    @Test
    public void salesReportUrlVerification() throws InterruptedException {

        loginPage.enterUsernameOrEmail();
        loginPage.enterPassword();
        loginPage.clickLoginButton();
        salesReportPage.clickSalesReportButton();

        Assert.assertTrue(salesReportPage.salesReportUrlVerification(), "Page url is not correct");
    }
}
