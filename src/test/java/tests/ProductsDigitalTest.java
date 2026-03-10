package tests;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.ProductsDigitalPage;

public class ProductsDigitalTest extends TestBase {

    private LoginPage loginPage;
    private ProductsDigitalPage productsDigitalPage;

    @BeforeMethod
    public void setUp() {
        super.setUp();
        loginPage = new LoginPage(driver);
        productsDigitalPage = new ProductsDigitalPage(driver);
    }

    @Test
    public void productsDigitalTitleVerification() throws InterruptedException {

        loginPage.enterUsernameOrEmail();
        loginPage.enterPassword();
        loginPage.clickLoginButton();
        productsDigitalPage.clickProductsDigitalButton();

        Assert.assertTrue(productsDigitalPage.productsDigitalTitleVerification(), "Page title is not correct");
    }

    @Test
    public void productsDigitalUrlVerification() throws InterruptedException {

        loginPage.enterUsernameOrEmail();
        loginPage.enterPassword();
        loginPage.clickLoginButton();
        productsDigitalPage.clickProductsDigitalButton();

        Assert.assertTrue(productsDigitalPage.productsDigitalUrlVerification(), "Page url is not correct");
    }
}
