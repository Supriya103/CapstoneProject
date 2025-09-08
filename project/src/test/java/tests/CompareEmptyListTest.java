package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import capstone_Project.ComparePage;

public class CompareEmptyListTest extends BaseTest {
	 @Test
	    public void testCompareProductsEmptyList() {
	        ComparePage comparePage = new ComparePage(driver);

	        comparePage.goToComparePage();
	        String msg = comparePage.getEmptyMessage();

	        Assert.assertTrue(msg.toLowerCase().contains("no items"), "Empty compare page not handled properly!");
	    }
}
