package tests;

import org.testng.annotations.Test;

import capstone_Project.NewsPage;

public class NewsTest extends BaseTest{
	 @Test
	    public void testNewsComment() {
	        NewsPage newsPage = new NewsPage(driver);

	        // Scroll and click "View News Archive"
	        newsPage.clickViewNewsArchive();

	        // Open the first news details
	        newsPage.openFirstNewsDetails();

	        // Add a comment with title and text
	        newsPage.addComment("Automation Test Title", "This is an automated comment for testing.");
	    }
	}


