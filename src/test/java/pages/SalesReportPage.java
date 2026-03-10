package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SalesReportPage {

    private WebDriver driver;

    public SalesReportPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver,this);
    }

    /*****Web-element Repository*****/

    @FindBy(xpath = "//li[contains(@class,'toplevel_page_publigo-sales-report')]")
    private WebElement salesReportButton;

    /*****Operations on Web-elements*****/

    public void clickSalesReportButton() { salesReportButton.click(); }

    public boolean salesReportTitleVerification() {

        boolean status = false;

        if(driver.getTitle().equals("Raporty ‹ Platforma kursów online — WordPress")) {
            status = true;
        }
        return status;
    }

    public boolean salesReportUrlVerification() {

        boolean status = false;

        if(driver.getCurrentUrl().equals("https://xczmepc414.wiedza.onl/wp-admin/admin.php?page=publigo-sales-report")) {
            status = true;
        }
        return  status;
    }

}
