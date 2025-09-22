package swaglab_pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

public class LoginPage {

	WebDriver driver;
	
	//======================= locators ================================
	
	@FindBy(id="user-name")
	WebElement UserName;
	
	@FindBy(name="password")
	WebElement Password;
	
	@FindBy(id="login-button")
	WebElement LoginBtn;
	
	@FindBy(tagName="h3")
	WebElement errorMsg;
	
	
	
	// ======================= functions =============================

	public LoginPage(WebDriver p1) {
		
		driver = p1;
		PageFactory.initElements(driver, this);  // @FindBy will only work when we call this method
	}

	public void LoginFunction(String uname, String pwd) {

		// Enter User Name
		UserName.sendKeys(uname);
		// Enter Password
		Password.sendKeys(pwd);
		// Click on Login Btn
		LoginBtn.click();

	}

	public void ValidateErrorMessage(String ErrorMessage) {
		
		Assert.assertEquals(errorMsg.getText(),ErrorMessage); // validates if it is																				// visible
		Assert.assertTrue(errorMsg.isDisplayed()); // another way of doing validation

	}

}
