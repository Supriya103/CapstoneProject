package capstone_Project;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LogoutPage extends BasePage{
	private By logoutLink = By.linkText("Log out");
    private By loginLink = By.linkText("Log in");

    public LogoutPage(WebDriver driver) {
        super(driver);
    }

    public void clickLogout() {
        click(logoutLink);
    }

    public boolean isLoginDisplayed() {
        return find(loginLink).isDisplayed();
    }
}
