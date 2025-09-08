package capstone_Project;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class RegisterPage extends BasePage {
	 private By firstName = By.id("FirstName");
	    private By lastName = By.id("LastName");
	    private By email = By.id("Email");
	    private By password = By.id("Password");
	    private By confirmPassword = By.id("ConfirmPassword");
	    private By registerButton = By.id("register-button");
	    private By resultText = By.className("result");

	    public RegisterPage(WebDriver driver) {
	        super(driver);
	    }

	    public void registerUser(String fName, String lName, String mail, String pwd) {
	        type(firstName, fName);
	        type(lastName, lName);
	        type(email, mail);
	        type(password, pwd);
	        type(confirmPassword, pwd);
	        click(registerButton);
	    }

	    public String getResultMessage() {
	        return getText(resultText);
	    }
	}
