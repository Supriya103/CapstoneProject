package tests;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import capstone_Project.HomePage;
import capstone_Project.SearchPage;
import utils.WaitHelper;

public class SearchTest extends BaseTest {

	 @Test
	    public void searchProductTest() {
	        driver.findElement(By.id("small-searchterms")).sendKeys("Laptop");
	        driver.findElement(By.cssSelector("button.search-box-button")).click();

	        WaitHelper wait = new WaitHelper(driver);
	        List<WebElement> results = driver.findElements(By.cssSelector(".product-title"));

	        Assert.assertTrue(results.size() > 0, "No search results found!");
	    }
}
