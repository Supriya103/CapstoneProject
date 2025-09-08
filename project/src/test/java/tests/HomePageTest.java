package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import capstone_Project.HomePage;

public class HomePageTest extends BaseTest  {

	 @Test
	    public void verifyHomePageTitle() {
	        String title = driver.getTitle();
	        Assert.assertTrue(title.contains("nopCommerce"), "Home page title is incorrect!");
	    }
}
