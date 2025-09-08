package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import utils.WaitHelper;

public class LoginTest extends BaseTest {
	 @Test
	    public void validLoginTest() {
	        driver.findElement(By.linkText("Log in")).click();

	        driver.findElement(By.id("Email")).sendKeys("testuser@mail.com");
	        driver.findElement(By.id("Password")).sendKeys("Test@1234");
	        driver.findElement(By.cssSelector("button.login-button")).click();

	        WaitHelper wait = new WaitHelper(driver);
	        WebElement accountLink = wait.waitForElementVisible(By.linkText("My account"), 10);

	        Assert.assertTrue(accountLink.isDisplayed(), "Login failed!");
	    }
}
