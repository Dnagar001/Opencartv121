package pageObjects;

import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HomePage extends BasePage{
	
	public HomePage(WebDriver driver)
	{
		super(driver);
	}
	
	@FindBy(xpath="//span[normalize-space()='My Account']")
	WebElement lnkMyaccount;
	
	@FindBy(xpath="//a[normalize-space()='Register']")
	WebElement lnkRegister;
	
	@FindBy(xpath = "//div[@class='dropdown']//a[normalize-space()='Login']")   // Login link added in step5
	WebElement linkLogin;
	
	public void clickMyAccount()
	{
		 WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		    // Wait until My Account is visible
		    wait.until(ExpectedConditions.visibilityOf(lnkMyaccount));

		    // Scroll the element into the centre of the screen
		    ((JavascriptExecutor) driver).executeScript(
		        "arguments[0].scrollIntoView({block:'center'});",
		        lnkMyaccount
		    );

		    // Wait until the element becomes clickable
		    wait.until(ExpectedConditions.elementToBeClickable(lnkMyaccount));

		    // Click My Account
		    lnkMyaccount.click();
	}
	
	public void clickRegister()
	{
		lnkRegister.click();
		
	}
	
	public void clickLogin()
	{
		 WebDriverWait wait =
			        new WebDriverWait(driver, Duration.ofSeconds(15));

			    wait.until(ExpectedConditions.visibilityOf(linkLogin));

			    wait.until(ExpectedConditions.elementToBeClickable(linkLogin));
		linkLogin.click();
	}

}
