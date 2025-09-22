package testng;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class AnnotationsExample extends BaseClass{
	
	
	@Test
	public void testcase1() {

		System.out.println("inside testcase1");
	}
	
	@Test
	public void testcase2() {

		System.out.println("inside testcase2");
	}

}
