package tests;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.ProductsPhysicalPage;

public class ProductsPhysicalTest extends TestBase {

    private LoginPage loginPage;
    private ProductsPhysicalPage productsPhysicalPage;

    @BeforeMethod
    public void setUp() {
        super.setUp();
        loginPage = new LoginPage(driver);
        productsPhysicalPage = new ProductsPhysicalPage(driver);
    }

    @Test
    public void productsPhysicalTitleVerification() throws InterruptedException {

        loginPage.enterUsernameOrEmail();
        loginPage.enterPassword();
        loginPage.clickLoginButton();
        productsPhysicalPage.clickProductsPhysicalButton();

        Assert.assertTrue(productsPhysicalPage.productsPhysicalTitleVerification(), "Page title is not correct");
    }

    @Test
    public void productsPhysicalUrlVerification() throws InterruptedException {

        loginPage.enterUsernameOrEmail();
        loginPage.enterPassword();
        loginPage.clickLoginButton();
        productsPhysicalPage.clickProductsPhysicalButton();

        Assert.assertTrue(productsPhysicalPage.productsPhysicalUrlVerification(), "Page url is not correct");
    }
}
