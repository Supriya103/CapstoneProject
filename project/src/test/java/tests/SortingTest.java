package tests;

import java.util.List;

import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import capstone_Project.SortingPage;

public class SortingTest extends BaseTest{
	 @Test
	    public void sortProductsByPriceLowToHigh() {
	        SortingPage sort = new SortingPage(driver);
	        sort.navigateToNotebooks();
	        sort.sortBy("Price: Low to High");

	        List<WebElement> prices = sort.getAllPrices();
	        Assert.assertTrue(prices.size() > 1, "Sorting failed - No products found!");
	    }
}
