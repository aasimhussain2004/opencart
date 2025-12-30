package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObject.HomePage;
import pageObject.LoginPage;
import pageObject.MyAccountPage;
import testBase.BaseClass;
import utilites.DataProviders; // Ensure package name is correct (utilities vs utilites)

public class TC003_DDT extends BaseClass {

	@Test(dataProvider = "LoginData", dataProviderClass = DataProviders.class, groups="Datadriven")
	public void verify_login_ddt(String email, String password, String exp) {
		
		logger.info("**** Starting TC_003_LoginDDT *****");

		try {
			// --- 1. Home Page ---
			HomePage hp = new HomePage(driver);
			hp.clickMyAccount();
			hp.clickLogin(); 

			// --- 2. Login Page ---
			LoginPage lp = new LoginPage(driver);
			
			// FIX: Updated to match your new LoginPage.java
			lp.setEmail(email);      // Changed from setEmailAddress
			lp.setPassword(password);
			lp.clickLogin();         // Changed from clickLoginButton

			// --- 3. My Account Page ---
			MyAccountPage map = new MyAccountPage(driver);
			boolean targetPage = map.isMyAccountPageExists(); 

			// --- 4. Validation Logic ---
			if (exp.equalsIgnoreCase("Valid")) {
				if (targetPage == true) {
					logger.info("Login Test Passed (Valid Data)");
					map.clickLogout();
					Assert.assertTrue(true);
				} else {
					logger.error("Login Test Failed (Valid Data)");
					Assert.fail();
				}
			}

			if (exp.equalsIgnoreCase("Invalid")) {
				if (targetPage == true) {
					logger.error("Login Test Failed (Invalid Data logged in!)");
					map.clickLogout();
					Assert.fail();
				} else {
					logger.info("Login Test Passed (Invalid Data correctly blocked)");
					Assert.assertTrue(true);
				}
			}

		} catch (Exception e) {
			logger.error("Test Case Failed due to exception: " + e.getMessage());
			Assert.fail();
		}
		
		logger.info("**** Finished TC_003_LoginDDT *****");
	}
}