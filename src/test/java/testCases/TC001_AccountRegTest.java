package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import PageObjects.AccountRegPage;
import PageObjects.HomePage;
import testBase.BaseClass;

public class TC001_AccountRegTest extends BaseClass {
	@Test(groups= {"Regression", "Master"})
	public void verify_account_reg() throws InterruptedException {
		logger.info("*****starting TC001*****");
		try{
			HomePage hp = new HomePage(driver);
	//		hp.ClickMyAccount();
			hp.clickRegister();
			logger.info("clicked on account reg");
			
			AccountRegPage ap = new AccountRegPage(driver);
	//		ap.setFirstName(randomeString().toUpperCase());
	//		ap.setLastName(randomeString().toUpperCase());
	//		ap.setEmail(randomeString()+"@gmail.com");
	//		ap.setTelephone(randomeNumber());
	//		
	//		String password = randomAlphaNum();
	//		ap.setPassword(password);
	//		ap.setConfirmPassword(password);
	//		
	//		ap.setPrivacyPolicy();
	//		ap.clickContinue();
	//		
	//		String confirmmsg = ap.getConfirmationMsg();
			
			ap.setGender("m");
			ap.setfirstname(randomeString().toUpperCase());
			ap.setlastname(randomeString().toUpperCase());
			ap.setemail(randomeString()+"@gmail.com");
			
			String password = randomAlphaNum();
			ap.setpwd(password);
			ap.setconfirmpwd(password);
			
			ap.clickreg();
			
			Thread.sleep(5000);
			
			String confirmmsg = ap.getconfirmation();
			
			ap.contpage();
			logger.info("account generation done validating");
			
			Thread.sleep(5000);
			
			Assert.assertEquals(confirmmsg, "Your registration completed");
		}
	catch(Exception e){
		logger.error("Test failed");
		logger.debug("Debug logs");
		Assert.fail();
	}
	
}
}
