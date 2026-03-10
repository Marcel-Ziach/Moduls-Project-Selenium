package tests;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.MediaPage;
import pages.LoginPage;

public class MediaPageTest extends TestBase {

    private LoginPage loginPage;
    private MediaPage mediaPage;

    @BeforeMethod
    public void setUp() {
        super.setUp();
        loginPage = new LoginPage(driver);
        mediaPage = new MediaPage(driver);
    }

    @Test
    public void mediaTitleVerification() throws InterruptedException {

        loginPage.enterUsernameOrEmail();
        loginPage.enterPassword();
        loginPage.clickLoginButton();
        mediaPage.clickMediaButton();

        Assert.assertTrue(mediaPage.mediaTitleVerification(), "Page title is not correct");
    }

    @Test
    public void mediaUrlVerification() throws InterruptedException {

        loginPage.enterUsernameOrEmail();
        loginPage.enterPassword();
        loginPage.clickLoginButton();
        mediaPage.clickMediaButton();

        Assert.assertTrue(mediaPage.mediaUrlVerification(), "Page url is not correct");
    }

}
