package tests;

import org.testng.annotations.Test;

import capstone_Project.SocialMediaPage;

public class SocialMediaTest extends BaseTest {
	  @Test
	    public void testSocialMediaLinks() {
	        SocialMediaPage socialPage = new SocialMediaPage(driver);

	        // Check each social media link
	        socialPage.clickFacebook();
	        socialPage.clickTwitter();
//	        socialPage.clickRSS();
	        socialPage.clickYouTube();
	        socialPage.clickInstagram();

	        // Optional wait to finish
	        try { Thread.sleep(1000); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
	    }
	
}
