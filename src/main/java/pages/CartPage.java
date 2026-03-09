package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import utils.WaitUtils;
import java.util.List;

public class CartPage {

    private WebDriver driver;
    private WaitUtils wait;

    private By cartIcon = By.cssSelector(".bag");
    private By cartItems = By.cssSelector(".bag-item");
    private By removeButtons = By.cssSelector(".bag-item__remove");
    private By checkoutBtn = By.cssSelector(".bag__checkout-btn");

    public CartPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WaitUtils(driver);
    }

    // Open cart panel
    public void openCart() {

        wait.waitForClickable(cartIcon).click();

        try {
            Thread.sleep(2000); // wait for cart panel animation
        } catch (Exception e) {}
    }
    // Get number of items in cart
    public int getItemCount() {

        List<WebElement> items = driver.findElements(cartItems);

        return items.size();
    }

    // Remove first item from cart
    public void removeFirstItem() {

        List<WebElement> removeBtns = driver.findElements(removeButtons);

        if (!removeBtns.isEmpty()) {

            removeBtns.get(0).click();

            try {
                Thread.sleep(2000);
            } catch (Exception e) {}
        }
    }

    // Click checkout button
    public void clickCheckout() {

        // wait until checkout button is clickable
        WebElement checkout = wait.waitForClickable(checkoutBtn);

        try {
            Thread.sleep(1000); // small buffer for cart animation
        } catch (Exception e) {}

        checkout.click();
    }
}