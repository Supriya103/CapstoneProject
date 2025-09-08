package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import capstone_Project.CheckOutPage;

public class CheckOutTest extends BaseTest {
	 @Test
	    public void testProceedToCheckout() {
	        CheckOutPage checkoutPage = new CheckOutPage(driver);

	        // Agree to terms and click checkout
	        checkoutPage.agreeToTerms();
	        checkoutPage.clickCheckoutButton();

	        String title = checkoutPage.getCheckoutPageTitle();
	        Assert.assertTrue(title.contains("Checkout"), "Checkout page not opened correctly! Got: " + title);
	    }
}
