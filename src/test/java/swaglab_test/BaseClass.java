package swaglab_test;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class BaseClass {
	
	WebDriver driver;

	@BeforeMethod(alwaysRun= true)
	public void Launch() {
		
		String BrowserName = System.getProperty("Browser");
		
		if(BrowserName.equalsIgnoreCase("firefox")) {
			driver = new FirefoxDriver();
		}else {
			driver = new ChromeDriver();
		}

		// 2. Launch the browser with swaglabs
		driver.get("https://www.saucedemo.com/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));

	}

	@AfterMethod (alwaysRun= true)
	public void TearDown() {

		// Close The Browser
		driver.quit();

	}

}
