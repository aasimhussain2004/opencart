package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObject.AccountRegestrationPage;
import pageObject.HomePage;
import testBase.BaseClass;

public class TC001_AccountRegistrationTest extends BaseClass{
	
	
	
	
    
	@Test(groups= {"Regression","Master"})
    public void verify_account_registration() 
	{
		logger.info("Starting TC_AccountRegistrationTest_001");
		
		try {
    	HomePage hp= new HomePage(driver);
    	
    	hp.clickMyAccount();
    	logger.info("Clicked on My Account link");
    	
    	hp.clickRegister();
    	logger.info("Clicked on Register link");
    	
    	
    	AccountRegestrationPage regpage= new AccountRegestrationPage(driver);
    	logger.info("Providing customer data");
    	regpage.setFirstName(randomstring().toUpperCase());
    	regpage.setLastName(randomstring().toUpperCase());
    	regpage.setEmail(randomstring()+"@gmail.com");
    	regpage.setTelephone(randomnumbers());
    	
    	String pwd = randomAlphaNumeric();
    	regpage.setPassword(pwd);
    	regpage.setConfirmPassword(pwd);
    	regpage.checkPrivacyPolicy();
    	regpage.clickContinue();
    	
    	logger.info("validating expected message");
    	String confmsg =regpage.getConfirmationMessage();
    	if(confmsg.equals("Your Account Has Been Created!")) {
			Assert.assertTrue(true);
		}
		else {
			logger.error("Test case failed");
			logger.debug("Debug logs");
			Assert.assertTrue(false);
			
		}
    	Assert.assertEquals(confmsg, "Your Account Has Been Created!");
    	
		}
		catch(Exception e) {
			Assert.fail();
		}
		
		logger.info("Finished TC_AccountRegistrationTest_001");	
    	
    	
		
	}
	
	
	



}
