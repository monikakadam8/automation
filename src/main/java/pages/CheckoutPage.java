package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import utils.WaitUtils;

public class CheckoutPage {

    private WebDriver driver;
    private WaitUtils wait;

    // Form fields
    private By firstName = By.id("firstNameInput");
    private By lastName = By.id("lastNameInput");
    private By address = By.id("addressLine1Input");
    private By state = By.id("provinceInput");
    private By postalCode = By.id("postCodeInput");

    // Buttons
    private By submitOrder = By.id("checkout-shipping-continue");

    // Confirmation message (fixed locator)
    private By confirmationMessage = By.tagName("h1");

    public CheckoutPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WaitUtils(driver);
    }

    // Fill shipping details
    public void fillShippingDetails(String fn, String ln, String addr, String st, String zip) {

        wait.waitForVisible(firstName).sendKeys(fn);
        driver.findElement(lastName).sendKeys(ln);
        driver.findElement(address).sendKeys(addr);
        driver.findElement(state).sendKeys(st);
        driver.findElement(postalCode).sendKeys(zip);
    }

    // Submit order
    public void submitOrder() {
        wait.waitForClickable(submitOrder).click();
    }

    // Get confirmation message
    public String getConfirmationMessage() {

        WebElement msg = wait.waitForVisible(confirmationMessage);

        return msg.getText();
    }
}