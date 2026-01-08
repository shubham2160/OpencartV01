package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import PageObjects.HomePage;
import PageObjects.LoginPage;
import PageObjects.MyAccountPage;
import testBase.BaseClass;

public class TC002_LoginTest extends BaseClass {
	
	@Test(groups= {"Sanity", "Master"})
	public void verifyLogin() {
		logger.info("--------------Starting TC002 LoginTest---------------");
		try {
		//HomePage-- click login button
		HomePage hp = new HomePage(driver);
		hp.clicklogin();
		
		//LoginPage-- insert credentials and click login
		LoginPage lp = new LoginPage(driver);
		lp.setemail(p.getProperty("email"));
		lp.setpassword(p.getProperty("password"));
		lp.clicklogin();
		
		//Myaccount -- verify user lands on home page and title is displayed
		MyAccountPage mp = new MyAccountPage(driver);
		boolean target = mp.isLoginPageExists();
		
		Assert.assertEquals(target, true);
		}
		
		catch(Exception e) {
			Assert.fail();
		}
		
		logger.info("--------------Finished TC002 LoginTest--------------");
		
	}
}
