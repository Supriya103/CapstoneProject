package tests;

import org.testng.annotations.Test;

import capstone_Project.CurrencyPage;

public class CurrencyTest extends BaseTest {
	  @Test
	    public void testSelectCurrency() {
	        CurrencyPage currencyPage = new CurrencyPage(driver);

	        // Scroll and select Euro
	        currencyPage.selectCurrency("Euro");

	        // Scroll and switch back to US Dollar
	        currencyPage.selectCurrency("US Dollar");
	    }
}
