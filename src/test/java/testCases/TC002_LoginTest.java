package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObject.HomePage;
import pageObject.LoginPage;
import pageObject.MyAccountPage;
import testBase.BaseClass;

public class TC002_LoginTest extends BaseClass {

	@Test(groups={"Sanity","Master"}) // Groups are optional but good practice
	public void verify_login() {
		
		logger.info("**** Starting TC_002_LoginTest  ****");
		
		try {
			// 1. Home Page actions
			HomePage hp = new HomePage(driver);
			hp.clickMyAccount();
			hp.clickLogin(); 
			
			// 2. Login Page actions
			LoginPage lp = new LoginPage(driver);
			
			// reading email/password from config.properties file (using 'p' from BaseClass)
			lp.setEmail(p.getProperty("email")); 
			lp.setPassword(p.getProperty("password"));
			lp.clickLogin();
			
			// 3. Validation (My Account Page)
			MyAccountPage macc = new MyAccountPage(driver);
			boolean targetPage = macc.isMyAccountPageExists();
			
			Assert.assertEquals(targetPage, true, "Login failed");
			
		} catch (Exception e) {
			Assert.fail();
		}
		
		logger.info("**** Finished TC_002_LoginTest  ****");
	}
}