package tests;

import org.testng.annotations.Test;

import capstone_Project.RecentViewedProductsPage;

public class RecentViewedProductsTest extends BaseTest {
	 @Test
	    public void testRecentlyViewedProductsPage() {
	        RecentViewedProductsPage recentlyViewedPage = new RecentViewedProductsPage(driver);

	        // Click Recently viewed products link
	        recentlyViewedPage.clickRecentlyViewedLink();

	        // Wait and confirm page is loaded
	        recentlyViewedPage.waitForRecentlyViewedPage();

	        System.out.println("Recently viewed products page opened successfully.");
	    }
}
