package capstone_Project;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class NewsletterPage extends BasePage{
	private By newsletterEmail = By.id("newsletter-email");
    private By subscribeButton = By.id("newsletter-subscribe-button");
    private By resultBlock = By.id("newsletter-result-block");

    public NewsletterPage(WebDriver driver) {
        super(driver);
    }

    public void subscribe(String email) {
        type(newsletterEmail, email);
        click(subscribeButton);
    }

    public String getResultMessage() {
        return getText(resultBlock);
    }
}
