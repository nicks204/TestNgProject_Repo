package swaglab_test;

import org.testng.annotations.Test;

import swaglab_pages.LoginPage;
import swaglab_pages.ProductsPage;

public class ProductsTest extends BaseClass {

	@Test
	public void AddToCartTest() {

		// 1. Create a Page class for Products page
		// 2. Create a function in products page having product name as parameter
		// 3. Create the object of product page
		// 4. Call the add to cart method with product name as parameter
		// 5. Validate the same product is added to the cart
		// 6. Use the concept of page factory in Products page
		// 7. For doing the login use the existing login function

		String ProductName = "Sauce Labs Bolt T-Shirt";

		LoginPage lp = new LoginPage(driver);
		String uname = "standard_user";
		String pwd = "secret_sauce";
		lp.LoginFunction(uname, pwd);

		ProductsPage pp = new ProductsPage(driver);
		pp.AddToCart(ProductName);
		pp.GoToCart();
		pp.ValidateProductInCart(ProductName);

	}

}
