package capstone_Project;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import utils.WaitHelper;

public class ComparePage {
	private WebDriver driver;
    private WaitHelper wait;

    // Locators
    private By emptyMessage = By.cssSelector(".no-data");

    public ComparePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WaitHelper(driver);
    }

    public void goToComparePage() {
        driver.findElement(By.linkText("Compare products list")).click();
    }

    public String getEmptyMessage() {
        WebElement message = wait.waitForElementVisible(emptyMessage, 10);
        return message.getText();
    }
}
