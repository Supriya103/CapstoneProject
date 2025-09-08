package capstone_Project;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ContactUsPage extends BasePage {
	private By contactLink = By.linkText("Contact us");
    private By fullName = By.id("FullName");
    private By email = By.id("Email");
    private By enquiry = By.id("Enquiry");
    private By submitButton = By.name("send-email");
    private By successMessage = By.cssSelector(".result");

    public ContactUsPage(WebDriver driver) {
        super(driver);
    }

    public void openContactPage() {
        click(contactLink);
    }

    public void submitEnquiry(String name, String mail, String message) {
        type(fullName, name);
        type(email, mail);
        type(enquiry, message);
        click(submitButton);
    }

    public String getSuccessMessage() {
        return getText(successMessage);
    }
}
