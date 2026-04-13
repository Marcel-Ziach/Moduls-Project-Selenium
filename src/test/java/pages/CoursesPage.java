package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CoursesPage {

    private WebDriver driver;

    public CoursesPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver,this);
    }

    private static final int DEFAULT_TIMEOUT = 5;

    private WebElement waitUntilClickable(WebElement element) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(DEFAULT_TIMEOUT));
        return wait.until(ExpectedConditions.elementToBeClickable(element));
    }

    private WebElement waitUntilDisplayed(WebElement element) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(DEFAULT_TIMEOUT));
        return wait.until(ExpectedConditions.visibilityOf(element));
    }

    /*****Web-element Repository*****/

    @FindBy(id = "toplevel_page_wp-idea-courses")
    private WebElement coursesButton;

    @FindBy(xpath = "//button[contains(@class,'create-course')]")
    private WebElement createCourseButton;

    @FindBy(xpath = "//input[@id = 'name']")
    private WebElement newCourseNameInput;

    @FindBy(xpath = "//input[@id = 'price']")
    private WebElement newCoursePriceInput;

    @FindBy(xpath = "//button[@id = 'save-courses_popup_editor']")
    private WebElement saveNewCourseButton;

    @FindBy(xpath = "//a[text()='newCourse']")
    private WebElement newCourseName;

    @FindBy(id = "structure")
    private WebElement structureButton;

    @FindBy(id = "table-view-container")
    private WebElement tableViewContainer;

    @FindBy(xpath = "//table[contains(@class,'dynamic-table')]")
    private WebElement dynamicTable;

    /*****Operations on Web-elements*****/

    public void clickCoursesButton() {
        waitUntilClickable(coursesButton).click();
    }

    public boolean coursesTitleVerification() {

        boolean status = false;

        if(driver.getTitle().equals("Kursy ‹ Platforma kursów online — WordPress")) {
            status = true;
        }
        return status;
    }

    public boolean coursesUrlVerification() {

        boolean status = false;

        if(driver.getCurrentUrl().equals("https://xczmepc414.wiedza.onl/wp-admin/admin.php?page=wp-idea-courses")) {
            status = true;
        }
        return  status;
    }

    public void clickCreateCourseButton() {
        waitUntilClickable(createCourseButton).click();
    }

    public void inputNewCourseName() {
        waitUntilClickable(newCourseNameInput).clear();
        newCourseNameInput.sendKeys("newCourse");
    }

    public void inputNewCoursePrice() {
        waitUntilClickable(newCoursePriceInput).clear();
        newCoursePriceInput.sendKeys("200");
    }

    public void clickSaveNewCourseButton() {
        waitUntilClickable(saveNewCourseButton).click();
    }

    public String getNewCourseExpectedName() {
        return "newCourse";
    }

    public String getNewCourseActualName() {
       waitUntilDisplayed(newCourseName);
        return newCourseName.getText();
    }

    public void waitForStructureButtonToBeClickable() {
        waitUntilClickable(structureButton);
    }

}
