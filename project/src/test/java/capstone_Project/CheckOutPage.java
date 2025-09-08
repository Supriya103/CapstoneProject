package capstone_Project;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CheckOutPage {
	 private WebDriver driver;
	    private WebDriverWait wait;

	    private By checkoutHeader = By.cssSelector("div.page-title h1");
	    private By termsOfServiceCheckbox = By.id("termsofservice");
	    private By checkoutButton = By.id("checkout");

	    public CheckOutPage(WebDriver driver) {
	        this.driver = driver;
	        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
	    }

	    public String getCheckoutPageTitle() {
	        return wait.until(ExpectedConditions.visibilityOfElementLocated(checkoutHeader)).getText();
	    }

	    public void agreeToTerms() {
	        WebElement checkbox = wait.until(ExpectedConditions.elementToBeClickable(termsOfServiceCheckbox));
	        if (!checkbox.isSelected()) {
	            checkbox.click();
	        }
	    }

	    public void clickCheckoutButton() {
	        WebElement checkoutBtn = wait.until(ExpectedConditions.elementToBeClickable(checkoutButton));
	        checkoutBtn.click();
	    }
	}


