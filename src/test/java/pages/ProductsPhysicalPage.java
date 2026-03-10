package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ProductsPhysicalPage {

    private WebDriver driver;

    public ProductsPhysicalPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver,this);
    }

    /*****Web-element Repository*****/

    @FindBy(xpath = "//li[contains(@class,'toplevel_page_publigo-physical-products')]")
    private WebElement productsPhysicalButton;

    /*****Operations on Web-elements*****/

    public void clickProductsPhysicalButton() { productsPhysicalButton.click(); }

    public boolean productsPhysicalTitleVerification() {

        boolean status = false;

        if(driver.getTitle().equals("Produkty fizyczne ‹ Platforma kursów online — WordPress")) {
            status = true;
        }
        return status;
    }

    public boolean productsPhysicalUrlVerification() {

        boolean status = false;

        if(driver.getCurrentUrl().equals("https://xczmepc414.wiedza.onl/wp-admin/admin.php?page=publigo-physical-products")) {
            status = true;
        }
        return  status;
    }

}
