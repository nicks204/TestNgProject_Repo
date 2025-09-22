package testng;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;

public class BaseClass {

	@BeforeMethod
	public void method1() {
		System.out.println("Inside Before");
	}

	@AfterMethod
	public void method2() {
		System.out.println("Inside After");
	}

	@BeforeTest
	public void method3() {
		System.out.println("Before All Testcase");
	}

	@AfterTest
	public void method4() {
		System.out.println("After All Testcase");
	}

}
