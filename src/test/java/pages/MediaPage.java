package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class MediaPage {

    private WebDriver driver;

    public MediaPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver,this);
    }

    /*****Web-element Repository*****/

    @FindBy(xpath = "//li[@id='menu-media']")
    private WebElement mediaButton;

    /*****Operations on Web-elements*****/

    public void clickMediaButton() { mediaButton.click(); }

    public boolean mediaTitleVerification() {

        boolean status = false;

        if(driver.getTitle().equals("Wideo ‹ Platforma kursów online — WordPress")) {
            status = true;
        }
        return status;
    }

    public boolean mediaUrlVerification() {

        boolean status = false;

        if(driver.getCurrentUrl().equals("https://xczmepc414.wiedza.onl/wp-admin/admin.php?page=wp-idea-videos")) {
            status = true;
        }
        return  status;
    }

}