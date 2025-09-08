package capstone_Project;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public class SortingPage extends BasePage {
	 private By computersLink = By.linkText("Computers");
	    private By notebooksLink = By.linkText("Notebooks");
	    private By sortDropdown = By.id("products-orderby");
	    private By prices = By.cssSelector(".prices");

	    public SortingPage(WebDriver driver) {
	        super(driver);
	    }

	    public void navigateToNotebooks() {
	        click(computersLink);
	        click(notebooksLink);
	    }

	    public void sortBy(String option) {
	        Select sort = new Select(find(sortDropdown));
	        sort.selectByVisibleText(option);
	    }

	    public List<WebElement> getAllPrices() {
	        return driver.findElements(prices);
	    }
}
