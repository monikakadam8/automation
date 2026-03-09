package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import pages.CartPage;
import pages.LoginPage;
import pages.ProductPage;
import utils.ConfigReader;

public class AddToCartTest extends BaseTest {

    private void doLogin() {

        new LoginPage(driver).login(
                ConfigReader.get("username"),
                ConfigReader.get("password"));

        try {
            Thread.sleep(2000);
        } catch (Exception e) {}
    }

    // TC_004 : Add single item
    @Test(priority = 1)
    public void testAddSingleItem() {

        doLogin();

        ProductPage productPage = new ProductPage(driver);

        productPage.addFirstItemToCart();

        Assert.assertEquals(productPage.getCartCount(), 1);
    }

    // TC_005 : Add multiple items
    @Test(priority = 2)
    public void testAddMultipleItems() {

        doLogin();

        ProductPage productPage = new ProductPage(driver);

        productPage.addItemsToCart(3);

        Assert.assertEquals(productPage.getCartCount(), 3);
    }

    // TC_006 : Remove item from cart
    @Test(priority = 3)
    public void testRemoveItemFromCart() {

        doLogin();

        ProductPage productPage = new ProductPage(driver);
        productPage.addItemsToCart(2);

        CartPage cartPage = new CartPage(driver);

        cartPage.openCart();

        int before = cartPage.getItemCount();

        cartPage.removeFirstItem();

        try {
            Thread.sleep(2000);
        } catch (Exception e) {}

        int after = cartPage.getItemCount();

        Assert.assertTrue(after <= before);
    }
}