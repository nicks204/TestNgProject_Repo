package swaglab_pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

public class ProductsPage {
	
	WebDriver driver;
	// add the constructor 
	
	//==================== Locator =================================
	
	@FindBy(className="shopping_cart_link")
	WebElement Cart;
	
	@FindBy(className="inventory_item_name")
	WebElement CartItem;
	
	
	//==================== Functions =================================
	
	
	
	public ProductsPage(WebDriver p1) {
		
		driver = p1;
		PageFactory.initElements(driver, this);
		
	}
	
	public void AddToCart(String ProductName) {
		
		// Dynamic Xpath
		
		String Locator = "//div[text()='placeholder']/following::button[1]";
		Locator = Locator.replace("placeholder", ProductName);
		
		WebElement Button = driver.findElement(By.xpath(Locator));
		Button.click();
	}
	
	
	public void GoToCart() {
		Cart.click();
	}
	
	public void ValidateProductInCart(String ProductName) {
		Assert.assertEquals(CartItem.getText(), ProductName);
	}

}
