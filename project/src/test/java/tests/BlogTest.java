package tests;

import org.testng.annotations.Test;

import capstone_Project.BlogPage;

public class BlogTest extends BaseTest {
	 @Test
	    public void testBlogPage() {
	        BlogPage blogPage = new BlogPage(driver);

	        // Click Blog link
	        blogPage.clickBlogLink();

	        // Wait and simulate reading
	        blogPage.waitForBlogPage();

	        System.out.println("Blog page opened and read successfully.");
	    }
}
