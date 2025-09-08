package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import capstone_Project.HomePage;
import capstone_Project.LoginPage;
import capstone_Project.LogoutPage;
import utils.ExcelUtil;
import utils.WaitHelper;

public class LogoutTest extends BaseTest  {
	 @Test
	 public void userLogoutTest() {
		 String dataPath = System.getProperty("user.dir") + "/testdata/NopData.xlsx";
	        String sheet = "Sheet1";  

	        String email;
	        String password;

	        try {
	            email = ExcelUtil.getCellData(dataPath, sheet, 1, 0);    // row 1, col 0
	            password = ExcelUtil.getCellData(dataPath, sheet, 1, 1); // row 1, col 1
	        } catch (RuntimeException ex) {
	            System.err.println("⚠ Falling back to defaults because Excel read failed: " + ex.getMessage());
	            email = "testuser@mail.com";
	            password = "Test@1234";
	        }

	        driver.findElement(By.linkText("Log in")).click();
	        driver.findElement(By.id("Email")).sendKeys(email);
	        driver.findElement(By.id("Password")).sendKeys(password);
	        driver.findElement(By.cssSelector("button.login-button")).click();

	        WaitHelper wait = new WaitHelper(driver);
	        Assert.assertTrue(wait.waitForElementVisible(By.linkText("My account"), 10).isDisplayed(), "Login failed!");

	        driver.findElement(By.linkText("Log out")).click();
	        Assert.assertTrue(wait.waitForElementVisible(By.linkText("Log in"), 10).isDisplayed(), "Logout failed!");
	    }
}
