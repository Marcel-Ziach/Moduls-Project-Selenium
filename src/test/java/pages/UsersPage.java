package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class UsersPage {

    private WebDriver driver;

    public UsersPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver,this);
    }

    /*****Web-element Repository*****/

    @FindBy(xpath = "//li[@id='toplevel_page_wp-idea-users']")
    private WebElement usersButton;

    /*****Operations on Web-elements*****/

    public void clickUsersButton() { usersButton.click(); }

    public boolean usersTitleVerification() {

        boolean status = false;

        if(driver.getTitle().equals("Użytkownicy ‹ Platforma kursów online — WordPress")) {
            status = true;
        }
        return status;
    }

    public boolean usersUrlVerification() {

        boolean status = false;

        if(driver.getCurrentUrl().equals("https://xczmepc414.wiedza.onl/wp-admin/admin.php?page=wp-idea-users")) {
            status = true;
        }
        return  status;
    }

}