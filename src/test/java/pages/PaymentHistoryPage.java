package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class PaymentHistoryPage {

    private WebDriver driver;

    public PaymentHistoryPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver,this);
    }

    /*****Web-element Repository*****/

    @FindBy(xpath = "//li[@id='toplevel_page_wp-idea-payment-history']")
    private WebElement paymentHistoryButton;

    /*****Operations on Web-elements*****/

    public void clickPaymentHistoryButton() { paymentHistoryButton.click(); }

    public boolean paymentHistoryTitleVerification() {

        boolean status = false;

        if(driver.getTitle().equals("Zamówienia ‹ Platforma kursów online — WordPress")) {
            status = true;
        }
        return status;
    }

    public boolean paymentHistoryUrlVerification() {

        boolean status = false;

        if(driver.getCurrentUrl().equals("https://xczmepc414.wiedza.onl/wp-admin/admin.php?page=wp-idea-payment-history")) {
            status = true;
        }
        return  status;
    }

}
