package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;


import utils.WaitHelper;

public class NewsletterTest extends BaseTest  {
	@Test
	public void subscribeNewsletterTest() {
        // Generate unique email
        String email = "supriya" + System.currentTimeMillis() + "@mail.com";
        driver.findElement(By.id("newsletter-email")).sendKeys(email);

        // Click Subscribe
        driver.findElement(By.id("newsletter-subscribe-button")).click();

        // Wait for result message
        WaitHelper wait = new WaitHelper(driver);
        WebElement resultMsg = wait.waitForElementVisible(By.cssSelector(".newsletter-result"), 10);

        Assert.assertTrue(resultMsg.getText().contains("successfully"), "Newsletter subscription failed!");
    }
}
