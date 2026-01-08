package PageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class MyAccountPage extends BasePage {
	public MyAccountPage(WebDriver driver) {
		super(driver);
	}
	
	@FindBy(xpath="//h2[@class='topic-html-content-header']") WebElement title;
	@FindBy(xpath="//a[@class='ico-logout']") WebElement logout;
	
	public boolean isLoginPageExists() {
		try {
			return(title.isDisplayed());
		}
		catch(Exception E) {
			return false;
		}
	}
	
	public void clickLogout() {
		logout.click();
	}
}
