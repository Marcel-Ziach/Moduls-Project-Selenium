package tests;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.CoursesPage;
import pages.LoginPage;

public class CoursesPageTest extends TestBase {

    private LoginPage loginPage;
    private CoursesPage coursesPage;

    @BeforeMethod
    public void setUp() {
        super.setUp();
        loginPage = new LoginPage(driver);
        coursesPage = new CoursesPage(driver);
    }

    @Test
    public void coursesTitleVerification() throws InterruptedException {

        loginPage.enterUsernameOrEmail();
        loginPage.enterPassword();
        loginPage.clickLoginButton();
        coursesPage.clickCoursesButton();

        Assert.assertTrue(coursesPage.coursesTitleVerification(), "Page title is not correct");
    }

    @Test
    public void coursesUrlVerification() throws InterruptedException {

        loginPage.enterUsernameOrEmail();
        loginPage.enterPassword();
        loginPage.clickLoginButton();
        coursesPage.clickCoursesButton();

        Assert.assertTrue(coursesPage.coursesUrlVerification(), "Page url is not correct");
    }

    @Test
    public void createNewCourse() throws InterruptedException {

        loginPage.enterUsernameOrEmail();
        loginPage.enterPassword();
        loginPage.clickLoginButton();
        coursesPage.clickCoursesButton();
        coursesPage.clickCreateCourseButton();
        coursesPage.inputNewCourseName();
        coursesPage.inputNewCoursePrice();
        coursesPage.clickSaveNewCourseButton();
        coursesPage.waitForStructureButtonToBeClickable();
        coursesPage.clickCoursesButton();

        String newCourseExpectedName = coursesPage.getNewCourseExpectedName();
        Assert.assertEquals(coursesPage.getNewCourseActualName(), newCourseExpectedName);
    }

}
