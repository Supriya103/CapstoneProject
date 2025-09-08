package capstone_Project;

import org.testng.annotations.Test;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage extends BasePage {
	private By searchBox = By.id("small-searchterms");
    private By searchButton = By.cssSelector("button[type='submit']");
    private By registerLink = By.linkText("Register");
    private By loginLink = By.linkText("Log in");

    public HomePage(WebDriver driver) {
        super(driver);
    }

    public void searchProduct(String product) {
        type(searchBox, product);
        click(searchButton);
    }

    public void clickRegister() {
        click(registerLink);
    }

    public void clickLogin() {
        click(loginLink);
    }

    public String getTitle() {
        return driver.getTitle();
    }
}
