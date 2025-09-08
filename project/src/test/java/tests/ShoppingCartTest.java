package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import capstone_Project.ProductPage;
import capstone_Project.SearchPage;
import capstone_Project.ShoppingCartPage;

public class ShoppingCartTest extends BaseTest{
	 @Test
	    public void testOpenShoppingCartAndTickTerms() {
	        // Search for product and add to cart
	        SearchPage searchPage = new SearchPage(driver);
	        searchPage.enterSearchText("Apple MacBook");
	        searchPage.clickSearchButton();
	        searchPage.clickOnProductByName("Apple MacBook Pro");

	        ProductPage productPage = new ProductPage(driver);
	        productPage.addToCart();

	        // Navigate to shopping cart
	        driver.get("https://demo.nopcommerce.com/cart");
	        ShoppingCartPage cartPage = new ShoppingCartPage(driver);

	        // Verify we are on Shopping Cart page
	        Assert.assertTrue(cartPage.getPageTitle().contains("Shopping cart"), "Not on Shopping Cart page!");

	        // Tick the Terms of Service checkbox
	        cartPage.tickTermsOfService();

	        // Optional pause for visual confirmation
	        try {
	            Thread.sleep(1500);
	        } catch (InterruptedException e) {
	            Thread.currentThread().interrupt();
	        }
	    }
	}


