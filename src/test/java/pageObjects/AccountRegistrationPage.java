package pageObjects;

import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AccountRegistrationPage extends BasePage{
	
	public AccountRegistrationPage(WebDriver driver)
	{
		super(driver);
	}

@FindBy(xpath="//input[@id='input-firstname']")
WebElement txtFirstName;

@FindBy(xpath="//input[@id='input-lastname']")
WebElement txtLastName;

@FindBy(xpath="//input[@type='email']")
WebElement txtEmail;

@FindBy(xpath="//input[@id='input-password']")
WebElement txtPassword;

@FindBy(xpath = "//input[@name='agree']")
WebElement chkPrivacyPolicy;

@FindBy(xpath="//button[@class='btn btn-primary']")
WebElement btnContinue;

@FindBy(xpath="//h1[normalize-space()='Your Account Has Been Created!']")
WebElement msgConfirmation;

public void setFirstName(String fname)
{
	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

    wait.until(ExpectedConditions.visibilityOf(txtFirstName));
  txtFirstName.sendKeys(fname);	
}


public void setLastName(String lname)
{
  txtLastName.sendKeys(lname);	
}

public void setEmail(String email)
{
  txtEmail.sendKeys(email);	
}


public void setPassword(String pwd)
{
  txtPassword.sendKeys(pwd);	
}


/*public void setPrivacyPolicy()
{
  chkPrivacyPolicy.click();	
}*/

public void setPrivacyPolicy()
{
    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

    wait.until(ExpectedConditions.visibilityOf(chkPrivacyPolicy));

    if (!chkPrivacyPolicy.isSelected())
    {
        ((JavascriptExecutor) driver)
            .executeScript("arguments[0].click();", chkPrivacyPolicy);
    }
}



public void clickContinue()
{
    WebDriverWait wait =
        new WebDriverWait(driver, Duration.ofSeconds(10));

    wait.until(ExpectedConditions.visibilityOf(btnContinue));

    ((JavascriptExecutor) driver).executeScript(
        "arguments[0].scrollIntoView({block:'center'});",
        btnContinue);

    wait.until(ExpectedConditions.elementToBeClickable(btnContinue));

    btnContinue.click();
}

public String getConfirmationMsg()
{
	try {
          return(msgConfirmation.getText());	
	}catch(Exception e)
	{
		return(e.getMessage());	
	}
}


}
