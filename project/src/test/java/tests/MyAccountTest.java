package tests;

import org.testng.annotations.Test;

import capstone_Project.MyAccountPage;

public class MyAccountTest extends BaseTest{
	 @Test
	    public void testMyAccountSaveAndGoHome() {
	        MyAccountPage accountPage = new MyAccountPage(driver);

	        // Click My Account
	        accountPage.clickMyAccount();

	        // Click Save
	        accountPage.clickSave();

	        // Click site logo to go to homepage
	        accountPage.clickLogo();
}
}