package PageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class AccountRegPage extends BasePage {
	
	//Invoke driver 
	public AccountRegPage(WebDriver driver) {
		super(driver);
	}
	
	//WebElements
//	@FindBy(xpath="//input[@id='input-firstname']") WebElement txtFirstname;
//	
//	@FindBy(xpath="//input[@id='input-lastname']") WebElement txtLasttname;
//
//	@FindBy(xpath="//input[@id='input-email']") WebElement txtEmail;
//
//	@FindBy(xpath="//input[@id='input-telephone']") WebElement txtTelephone;
//
//	@FindBy(xpath="//input[@id='input password']") WebElement txtPassword;
//
//	@FindBy(xpath="//input[@id='input-confirm']") WebElement txtConfirmPassword;
//
//	@FindBy(xpath="//input[@name='agree']") WebElement chkdPolicy;
//
//	@FindBy(xpath="//input[@value='Continue']") WebElement btnContinue;
//
//	@FindBy(xpath="//h1[normalize-space()='Your Account Has Been Created!']") WebElement msgConfirmation;
//	
//	// action methods
//	
//	public void setFirstName (String fname) { 
//		txtFirstname.sendKeys(fname);
//	}
//
//
//	public void setLastName (String lname) { 
//		txtLasttname.sendKeys(lname);
//	}
//
//
//	public void setEmail(String email) { 
//		txtEmail.sendKeys(email);
//	}
//
//	public void setTelephone(String tel) { 
//		txtTelephone.sendKeys(tel);
//	}
//
//
//	public void setPassword(String pwd) { 
//		txtPassword.sendKeys(pwd);
//	}
//	
//	public void setConfirmPassword(String pwd) {
//		txtConfirmPassword.sendKeys(pwd);
//	}
//	
//	public void setPrivacyPolicy() {
//		chkdPolicy.click();
//	}
//	
//	public void clickContinue() {
//		btnContinue.click();
//	}
//	
//	public String getConfirmationMsg() {
//		try {
//			return(msgConfirmation.getText());
//		}
//		catch(Exception e){
//			return(e.getMessage());
//		}
//	}
	
	//WebElements
	@FindBy(xpath="//input[@id='gender-male']") WebElement gendermale;
	@FindBy(xpath="//input[@id='gender-female']") WebElement genderfemale;
	
	@FindBy(xpath="//input[@id='FirstName']") WebElement firstname;
	@FindBy(xpath="//input[@id='LastName']") WebElement lastname;
	@FindBy(xpath="//input[@id='Email']") WebElement email;
	@FindBy(xpath="//input[@id='Password']") WebElement pwd;
	@FindBy(xpath="//input[@id='ConfirmPassword']") WebElement confirmpwd;
	
	@FindBy(xpath="//input[@id='register-button']") WebElement regbtn;
	
	@FindBy(xpath="//div[@class='result']") WebElement confirmmsg;
	
	@FindBy(xpath="//input[@value='Continue']") WebElement contbtn;
	
	public void setGender(String gender) {
		if(gender.equalsIgnoreCase("m")) {
			gendermale.click();
		}
		else {
			genderfemale.click();
		}
	}
	
	public void setfirstname(String fname) {
		firstname.sendKeys(fname);
	}
	
	public void setlastname(String lname) {
		lastname.sendKeys(lname);
	}
	
	public void setemail(String myemail) {
		email.sendKeys(myemail);
	}
	
	public void setpwd(String mypwd) {
		pwd.sendKeys(mypwd);
	}
	
	public void setconfirmpwd(String mypwd) {
		confirmpwd.sendKeys(mypwd);
	}
	
	public void clickreg() {
		regbtn.click();
//		email.sendKeys("ohno1@gmail.com");
//		regbtn.click();
		
	}
	
	public void contpage() {
		contbtn.click();
	}
	
	public String getconfirmation() {
		try {
			return(confirmmsg.getText());
		}
		catch(Exception e) {
			return(e.getMessage());
		}
	}
}
