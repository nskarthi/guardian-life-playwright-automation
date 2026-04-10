package core;

import org.testng.annotations.AfterMethod;

public class BaseTest {
	
	@AfterMethod()
	public void tearDown() {
		//BasePage.quitBrowser();
		System.out.println("After method in BaseTest");
	}
}
