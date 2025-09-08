package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;


import utils.WaitHelper;

public class RegisterTest extends BaseTest{
	 @Test
	    public void validRegisterTest() {
	        driver.findElement(By.linkText("Register")).click();

	        driver.findElement(By.id("gender-female")).click();
	        driver.findElement(By.id("FirstName")).sendKeys("Supriya");
	        driver.findElement(By.id("LastName")).sendKeys("M");
	        driver.findElement(By.id("Email")).sendKeys("supriya" + System.currentTimeMillis() + "@mail.com");
	        driver.findElement(By.id("Password")).sendKeys("Test@1234");
	        driver.findElement(By.id("ConfirmPassword")).sendKeys("Test@1234");
	        driver.findElement(By.id("register-button")).click();

	        WaitHelper wait = new WaitHelper(driver);
	        WebElement successMsg = wait.waitForElementVisible(By.cssSelector(".result"), 10);

	        Assert.assertTrue(successMsg.getText().contains("completed"), "Registration failed!");
	    }
}
