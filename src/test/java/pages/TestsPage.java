package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class TestsPage {

    private WebDriver driver;

    public TestsPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver,this);
    }

    /*****Web-element Repository*****/

    @FindBy(xpath = "//li[contains(@class,'toplevel_page_wp-idea-tests')]")
    private WebElement testsButton;

    /*****Operations on Web-elements*****/

    public void clickTestsButton() { testsButton.click(); }

    public boolean testsTitleVerification() {

        boolean status = false;

        if(driver.getTitle().equals("Zakończone testy ‹ Platforma kursów online — WordPress")) {
            status = true;
        }
        return status;
    }

    public boolean testsUrlVerification() {

        boolean status = false;

        if(driver.getCurrentUrl().equals("https://xczmepc414.wiedza.onl/wp-admin/admin.php?page=wp-idea-tests")) {
            status = true;
        }
        return  status;
    }

}
