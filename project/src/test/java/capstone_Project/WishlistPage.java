package capstone_Project;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class WishlistPage extends BasePage {
	private By productLink = By.linkText("Apple MacBook Pro 13-inch");
    private By addToWishlistButton = By.id("add-to-wishlist-button-4");
    private By successMessage = By.cssSelector(".bar-notification.success");

    public WishlistPage(WebDriver driver) {
        super(driver);
    }

    public void addToWishlist() {
        click(productLink);
        click(addToWishlistButton);
    }

    public String getSuccessMessage() {
        return getText(successMessage);
    }
}
