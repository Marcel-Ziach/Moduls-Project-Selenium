package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ProductsDigitalPage {

    private WebDriver driver;

    public ProductsDigitalPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver,this);
    }

    /*****Web-element Repository*****/

    @FindBy(xpath = "//li[contains(@class,'toplevel_page_publigo-digital-products')]")
    private WebElement productsDigitalButton;

    /*****Operations on Web-elements*****/

    public void clickProductsDigitalButton() { productsDigitalButton.click(); }

    public boolean productsDigitalTitleVerification() {

        boolean status = false;

        if(driver.getTitle().equals("Produkty cyfrowe ‹ Platforma kursów online — WordPress")) {
            status = true;
        }
        return status;
    }

    public boolean productsDigitalUrlVerification() {

        boolean status = false;

        if(driver.getCurrentUrl().equals("https://xczmepc414.wiedza.onl/wp-admin/admin.php?page=publigo-digital-products")) {
            status = true;
        }
        return  status;
    }

}
