package capstone_Project;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CartPage extends BasePage {
	private By productLink = By.linkText("Build your own computer");
    private By addToCartButton = By.id("add-to-cart-button-1");
    private By successMessage = By.cssSelector(".bar-notification.success");

    public CartPage(WebDriver driver) {
        super(driver);
    }

    public void addProductToCart() {
        click(productLink);
        click(addToCartButton);
    }

    public String getSuccessMessage() {
        return getText(successMessage);
    }
}
