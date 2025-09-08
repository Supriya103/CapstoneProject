package capstone_Project;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage{
	 private By email = By.id("Email");
	    private By password = By.id("Password");
	    private By loginButton = By.cssSelector("button.login-button");
	    private By logoutLink = By.linkText("Log out");

	    public LoginPage(WebDriver driver) {
	        super(driver);
	    }

	    public void login(String mail, String pwd) {
	        type(email, mail);
	        type(password, pwd);
	        click(loginButton);
	    }

	    public boolean isLogoutDisplayed() {
	        return find(logoutLink).isDisplayed();
	    }
}
