package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import utils.WaitUtils;
import java.util.List;

public class ProductPage {

    private WebDriver driver;
    private WaitUtils wait;

    // locators
    private By addToCartBtns = By.cssSelector(".shelf-item__buy-btn");
    private By cartCount = By.cssSelector(".bag__quantity");

    public ProductPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WaitUtils(driver);
    }

    // add first item
    public void addFirstItemToCart() {

        List<WebElement> buttons = wait.waitForAllVisible(addToCartBtns);

        if (!buttons.isEmpty()) {

            buttons.get(0).click();

            // wait until cart count appears
            wait.waitForVisible(cartCount);
        }
    }

    // add multiple items
    public void addItemsToCart(int count) {

        List<WebElement> buttons = wait.waitForAllVisible(addToCartBtns);

        for (int i = 0; i < count && i < buttons.size(); i++) {

            buttons.get(i).click();

            wait.waitForVisible(cartCount);
        }
    }

    // get cart count
    public int getCartCount() {

        String count = wait.waitForVisible(cartCount).getText();

        return Integer.parseInt(count.trim());
    }
}