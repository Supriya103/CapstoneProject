package tests;

import org.testng.annotations.Test;

import capstone_Project.CommentsPage;

public class CommentsTest extends BaseTest {
	 @Test
	    public void testAddCommentAndScroll() {
	        CommentsPage commentsPage = new CommentsPage(driver);

	        // Fill the comment fields
	        commentsPage.fillComment("Automated Test Comment", "This is a test comment added by automation.");

	        // Click submit comment
	        commentsPage.submitComment();

	        // Scroll to comments section
	        commentsPage.scrollToComments();

	        // Scroll further down to footer
	        commentsPage.scrollToFooter();
	 }
}
