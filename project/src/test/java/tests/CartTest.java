package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;


import utils.WaitHelper;

public class CartTest extends BaseTest {
	  @Test
	    public void addToCartTest() {
		  // Click product using partial text (more reliable)
	        driver.findElement(By.partialLinkText("MacBook Pro")).click();

	        // Click Add to Cart
	        driver.findElement(By.id("add-to-cart-button-4")).click();

	        // Wait for success bar
	        WaitHelper wait = new WaitHelper(driver);
	        WebElement successBar = wait.waitForElementVisible(By.cssSelector(".bar-notification.success"), 10);

	        Assert.assertTrue(successBar.getText().contains("shopping cart"), "Product not added to cart!");
	    }
}
