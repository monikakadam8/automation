package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import pages.LoginPage;
import utils.ConfigReader;

public class LoginTest extends BaseTest {

	@Test(priority = 1)
	public void testValidLogin() {

	    LoginPage loginPage = new LoginPage(driver);

	    loginPage.login(
	            ConfigReader.get("username"),
	            ConfigReader.get("password"));

	    // check if product list loads
	    boolean productsVisible =
	            driver.findElements(org.openqa.selenium.By.cssSelector(".shelf-item")).size() > 0;

	    Assert.assertTrue(productsVisible, "Login failed - products not loaded");
	}

    // TC_002: Invalid login
    @Test(priority = 2)
    public void testInvalidLogin() {

        LoginPage loginPage = new LoginPage(driver);

        loginPage.login("invalid_user", "wrong_password");

        String errorMsg = loginPage.getErrorMessage();

        Assert.assertTrue(errorMsg.contains("Invalid"),
                "Error message not displayed for invalid login");
    }

    // TC_003: Empty login
    @Test(priority = 3)
    public void testEmptyLogin() {

        LoginPage loginPage = new LoginPage(driver);

        loginPage.clickSignIn();
        loginPage.clickLogin();

        String errorMsg = loginPage.getErrorMessage();

        Assert.assertTrue(errorMsg.length() > 0,
                "Error message should appear for empty login");
    }
}