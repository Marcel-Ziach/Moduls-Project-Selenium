package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ServicesPage {

    private WebDriver driver;

    public ServicesPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver,this);
    }

    /*****Web-element Repository*****/

    @FindBy(xpath = "//li[contains(@class,'toplevel_page_publigo-services')]")
    private WebElement servicesButton;

    /*****Operations on Web-elements*****/

    public void clickServicesButton() { servicesButton.click(); }

    public boolean servicesTitleVerification() {

        boolean status = false;

        if(driver.getTitle().equals("Usługi ‹ Platforma kursów online — WordPress")) {
            status = true;
        }
        return status;
    }

    public boolean servicesUrlVerification() {

        boolean status = false;

        if(driver.getCurrentUrl().equals("https://xczmepc414.wiedza.onl/wp-admin/admin.php?page=publigo-services")) {
            status = true;
        }
        return  status;
    }

}
