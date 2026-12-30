package testCases;

import org.openqa.selenium.JavascriptExecutor;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;
import testBase.BaseClass;
import utilities.DataProviders;


/*Data is valid  - login success - test pass  - logout
Data is valid -- login failed - test fail

Data is invalid - login success - test fail  - logout
Data is invalid -- login failed - test pass
*/

public class TC003_LoginDDT extends BaseClass
{
	@BeforeMethod
	public void resetBrowser() {

	    // Clear previous login session
	    driver.manage().deleteAllCookies();

	    // Open application again
	    driver.get(p.getProperty("appURL"));

	    // Reset browser scroll position
	    ((JavascriptExecutor) driver).executeScript(
	        "window.scrollTo(0, 0);"
	    );

	    logger.info("Browser reset completed for next test data.");
	}

	@Test(dataProvider="LoginData",dataProviderClass=DataProviders.class, groups = "Datadriven")
	public void verify_loginDDT(String email, String password, String exp) throws InterruptedException
	{
		logger.info("**** Starting TC003_LoginDDT *****");
		
		try {

		//Home page
			
			driver.get(p.getProperty("appURL"));

			((JavascriptExecutor) driver).executeScript("window.scrollTo(0, 0);");
			
			HomePage hp=new HomePage(driver);
			hp.clickMyAccount();
			hp.clickLogin(); //Login link under MyAccount
				
			//Login page
			LoginPage lp=new LoginPage(driver);
			lp.setEmail(email);
			lp.setPassword(password);
			lp.clickLogin(); //Login button
				
			//My Account Page
			MyAccountPage macc=new MyAccountPage(driver);
			boolean targetPage=macc.isMyAccountPageExists();
			
			if(exp.equalsIgnoreCase("Valid"))
			{
				if(targetPage==true)
				{
					macc.clickLogout();
					Assert.assertTrue(true);
				}
				else
				{
					Assert.assertTrue(false);
				}
			}
			
			if(exp.equalsIgnoreCase("Invalid"))
			{
				if(targetPage==true)
				{
					macc.clickLogout();
					Assert.assertTrue(false);
				}
				else
				{
					Assert.assertTrue(true);
				}
			}
		}
			
		catch (Exception e) {
		    logger.error("Login test failed due to an exception: ", e);
		    Assert.fail("Login test failed: " + e.getMessage(), e);
		}
			//Thread.sleep(3000);
			logger.info("**** Finished TC003_LoginDDT *****");
	}
	
}
			
			
			