package capstone_Project;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class SearchPage extends BasePage {
	

//	private By productTitle = By.cssSelector(".product-title");
//
//    public SearchPage(WebDriver driver) {
//        super(driver);
//    }
//
//    public boolean isProductDisplayed() {
//        return find(productTitle).isDisplayed();
//    }
//}
	private By searchBox = By.id("small-searchterms");
    private By searchButton = By.xpath("//button[@type='submit' and @class='button-1 search-box-button']");
    private By noResultMessage = By.className("no-result");
    private By searchResultItems = By.cssSelector(".product-item h2.product-title a");
    private By productTitle = By.cssSelector(".product-title");
    //constructor
	public SearchPage(WebDriver driver) {
   super(driver);
	}
    public void enterSearchText(String text) {
        driver.findElement(searchBox).clear();
        driver.findElement(searchBox).sendKeys(text);
    }

    public void clickSearchButton() {
        driver.findElement(searchButton).click();
    }

    public boolean isNoResultDisplayed() {
        return driver.findElements(noResultMessage).size() > 0;
    }

    public boolean isSearchResultDisplayed() {
        return driver.findElements(searchResultItems).size() > 0;
        
    }
    public boolean isProductDisplayed() {
      return find(productTitle).isDisplayed();
    }

    // Click on the first product from search results
    public void clickOnFirstProduct() {
        List<WebElement> results = driver.findElements(searchResultItems);
        if (!results.isEmpty()) {
            results.get(0).click();
        } else {
            throw new RuntimeException("No products found to click");
        }
    }

    // Click on a product by name (supports partial match)
    public void clickOnProductByName(String productName) {
        List<WebElement> results = driver.findElements(searchResultItems);
        for (WebElement product : results) {
            String productText = product.getText().trim();
            if (productText.equalsIgnoreCase(productName) || productText.toLowerCase().contains(productName.toLowerCase())) {
                product.click();
                return;
            }
        }
        throw new RuntimeException("Product with name " + productName + " not found in search results");
    
}
}