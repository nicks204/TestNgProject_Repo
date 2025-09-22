package swaglab_test;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import swaglab_pages.LoginPage;

public class LoginTest extends BaseClass {

	@Test(groups= {"smoke"})
	public void LoginSuccessTest() {

		LoginPage lp = new LoginPage(driver);
		String uname = "standard_user";
		String pwd = "secret_sauce";
		lp.LoginFunction(uname, pwd);

		WebElement Title = driver.findElement(By.cssSelector(".title"));
		Assert.assertTrue(Title.isDisplayed());
		Assert.assertEquals(Title.getText(), "Products");
	}

	@Test
	public void LoginFailiureTest() {

		LoginPage lp = new LoginPage(driver);
		String uname = "standard_user";
		String pwd = "invalid";
		lp.LoginFunction(uname, pwd);
		lp.ValidateErrorMessage("Epic sadface: Username and password do not match any user in this service");
		
	}

	@Test
	public void LockedOutUserTeset() {

		LoginPage lp = new LoginPage(driver);
		String uname = "locked_out_user";
		String pwd = "secret_sauce";
		lp.LoginFunction(uname, pwd);
		lp.ValidateErrorMessage("Epic sadface: Sorry, this user has been locked out.");
	}

}
