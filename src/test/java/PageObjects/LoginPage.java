package PageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends BasePage {
	
	public LoginPage(WebDriver driver) {
		super(driver);
	}
	
	@FindBy(xpath="//input[@id='Email']") WebElement email;
	@FindBy(xpath="//input[@id='Password']") WebElement password;
	@FindBy(xpath="//input[@value='Log in']") WebElement login;
	
	public void setemail(String myemail) {
		email.sendKeys(myemail);
	}
	
	public void setpassword(String mypassword) {
		password.sendKeys(mypassword);
	}
	
	public void clicklogin() {
		login.click();
	}
}
