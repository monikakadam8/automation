package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.CartPage;
import pages.CheckoutPage;
import pages.LoginPage;
import pages.ProductPage;
import utils.ConfigReader;
public class CheckoutTest extends BaseTest {
    private void loginAndAddItem() {
        new LoginPage(driver).login(
                ConfigReader.get("username"),
                ConfigReader.get("password"));
        ProductPage productPage = new ProductPage(driver);
        productPage.addFirstItemToCart();
        try {
            Thread.sleep(2000);
        } catch (Exception e) {}
    }
    // TC_007 Place order
    @Test(priority = 1)
    public void testPlaceOrder() {
        loginAndAddItem();
        CartPage cartPage = new CartPage(driver);
        cartPage.openCart();
        try {
            Thread.sleep(2000);
        } catch (Exception e) {}
        cartPage.clickCheckout();
        // wait for checkout page to load
        try {
            Thread.sleep(5000);
        } catch (Exception e) {}
        CheckoutPage checkoutPage = new CheckoutPage(driver);
        checkoutPage.fillShippingDetails(
                "John",
                "Doe",
                "123 Main St",
                "CA",
                "94016"
        );

        checkoutPage.submitOrder();

        try {
            Thread.sleep(3000);
        } catch (Exception e) {}

        String msg = checkoutPage.getConfirmationMessage();

        Assert.assertTrue(msg.length() > 0, "Order confirmation not visible");
    }
    // TC_008 Checkout without items
    @Test(priority = 2)
    public void testCheckoutWithoutItems() {

        new LoginPage(driver).login(
                ConfigReader.get("username"),
                ConfigReader.get("password"));

        CartPage cartPage = new CartPage(driver);

        cartPage.openCart();

        Assert.assertEquals(cartPage.getItemCount(), 0, "Cart should be empty");
    }
}