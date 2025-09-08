package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import capstone_Project.WishlistPage;
import utils.WaitHelper;

public class WishlistTest extends BaseTest{
	 @Test
	 public void addToWishlistTest() {
	        // Click product with XPath (safe locator)
	        driver.findElement(By.xpath("//h2[@class='product-title']/a[contains(text(),'MacBook')]")).click();

	        // Add to Wishlist
	        driver.findElement(By.id("add-to-wishlist-button-4")).click();

	        // Wait for success notification
	        WaitHelper wait = new WaitHelper(driver);
	        WebElement successBar = wait.waitForElementVisible(By.cssSelector(".bar-notification.success"), 10);

	        Assert.assertTrue(successBar.getText().contains("wishlist"), "Product not added to wishlist!");
	    }
}
