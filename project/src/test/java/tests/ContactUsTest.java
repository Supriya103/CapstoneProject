package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import capstone_Project.ContactUsPage;

public class ContactUsTest extends BaseTest {
	 @Test
	    public void submitContactUsForm() {
	        ContactUsPage contact = new ContactUsPage(driver);
	        contact.openContactPage();
	        contact.submitEnquiry("Supriya", "supriya@mail.com", "This is a test enquiry");

	        Assert.assertTrue(contact.getSuccessMessage().contains("successfully"), "Contact Us form failed!");
	    }
}
