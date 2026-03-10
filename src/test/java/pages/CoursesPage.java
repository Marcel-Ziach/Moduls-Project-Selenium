package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CoursesPage {

    private WebDriver driver;

    public CoursesPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver,this);
    }

    /*****Web-element Repository*****/

    @FindBy(xpath = "//li[@id='toplevel_page_wp-idea-courses']")
    private WebElement coursesButton;

    /*****Operations on Web-elements*****/

    public void clickCoursesButton() { coursesButton.click(); }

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
}
