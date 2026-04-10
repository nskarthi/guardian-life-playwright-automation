package tests.guardianlife;

import java.awt.Dimension;
import java.awt.Toolkit;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

import core.BaseTest;
import pages.guardianlife.HomePage;

public class HomePageTests extends BaseTest {

	String url = "https://www.guardianlife.com/";
	Playwright playwright;
	Browser browser;
	BrowserContext browserContext;
	Page page;

	@BeforeMethod
	public void setUp() {
		Dimension dimension = Toolkit.getDefaultToolkit().getScreenSize();
		int width = (int) dimension.getWidth();
		int height = (int) dimension.getHeight();

		playwright = Playwright.create();
		browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
		browserContext = browser.newContext(new Browser.NewContextOptions().setViewportSize(width, height));
		page = browserContext.newPage();
	}

	@Test(description = "Validate that Life quote can be submitted")
	public void canSubmitLifeQuote() throws InterruptedException {
		HomePage homePage = new HomePage(page);

		homePage.navigateTo(url);
		homePage.openLifeQuoteTab();
		homePage.getLifeTab().submitLifeQuote("male", "no", "40", "100000");
		Thread.sleep(4000);
	}

}
